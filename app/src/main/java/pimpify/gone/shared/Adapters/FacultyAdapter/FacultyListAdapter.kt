package pimpify.gone.shared.Adapters.FacultyAdapter

import android.support.v7.app.AppCompatActivity
import android.support.v7.widget.CardView
import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import com.bumptech.glide.RequestManager
import com.like.LikeButton
import kotlinx.android.synthetic.main.item_faculty.view.*
import pimpify.gone.R
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.FilterForm
import pimpify.gone.shared.utils.SocialUtils
import pimpify.gone.shared.utils.fontFactory
import pimpify.gone.ui.FacultyDetail.FacultyDetailActivity
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetailFragment
import com.like.OnLikeListener




/**
 * Created by el on 5/9/17.
 */
class FacultyListAdapter(private val activity: AppCompatActivity,
                         private val isTwoPane: Boolean,
                         private val presenter: FacultyAdapterPresenter,
                         private val requestManager: RequestManager,
                         private val isButtonEnabled: Boolean = true)
    : RecyclerView.Adapter<FacultyListAdapter.ViewHolder>() ,FacultyAdapterView {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int)
            = ViewHolder(LayoutInflater.from(activity).inflate(R.layout.item_faculty, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        presenter.bind(holder)
        presenter.onBindViewHolder(holder.adapterPosition)

        holder.facultyCard.setOnClickListener {
           presenter.onFacultyCardClick(holder.adapterPosition, isTwoPane)
        }

        holder.favoriteButton.setOnLikeListener(object : OnLikeListener {
            override fun liked(likeButton: LikeButton) = presenter.onFavoriteButtonClicked(holder.adapterPosition)
            override fun unLiked(likeButton: LikeButton) = presenter.onFavoriteButtonClicked(holder.adapterPosition)
        })

        holder.shareButton.setOnClickListener {
            presenter.onShareButtonClicked(holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = presenter.getFacultiesRowCount()

    /* returns current data in recyclerview ( e.x after fitlering it ) */
    override fun getCurrentData() = presenter.getCurrentData()

    /* Filtering data with various filters , see FacultyAdapterPresenter.kt */
    override fun filterData(filterForm: FilterForm) = presenter.filterResults(filterForm)

    /* resets data to original , first queried one */
    override fun resetData(data: ArrayList<Faculty>) = presenter.resetData(data)

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView), FacultyAdapterHolderView {

        val facultyCard: CardView = itemView.card_view
        val favoriteButton: LikeButton = itemView.button_favorite_faculty
        val shareButton: ImageButton = itemView.button_share_faculty

        /* implemeting view members */
        override fun setFacultyName(facultyName: String) {
            itemView.text_faculty.text = facultyName
        }

        override fun setUniversityName(universityName: String) {
            itemView.text_university.text = universityName
        }

        override fun setUniversityImage(universityImage: Int) {
            requestManager
                    .load(universityImage)
                    .into(itemView.image_university)
        }

        override fun setUniversityLogo(universityLogo: Int) {
            requestManager
                    .load(universityLogo)
                    .into(itemView.image_university_logo)
        }

        override fun setFavoriteIcon() {
            favoriteButton.isLiked = true
        }

        override fun setRemoveFavoriteIcon() {
            favoriteButton.isLiked = false
        }

        override fun shareFacultyId(facultyId: String)
                = SocialUtils.shareOnSocialMedia(activity, facultyId)

        override fun addFacultyFragment(facultyId: String) {
            activity.supportFragmentManager.beginTransaction()
                                    .replace(R.id.item_detail_container,
                                            FacultyDetailFragment.newInstance(facultyId,false,
                                                    isButtonEnabled))
                                    .commit()
        }

        override fun launchFacultyDetailActivity(facultyId: String)
                = activity.startActivity(FacultyDetailActivity.getStartIntent(activity, facultyId, isButtonEnabled))

        override fun notifyDataUpdate() = notifyDataSetChanged()

        override fun notifyItemDeletion(position: Int, size: Int) {
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, size)
        }

        init {
            itemView.text_university.typeface = fontFactory.asGramatika(activity)
            itemView.text_faculty.typeface = fontFactory.asGramatika(activity)
        }
    }
}