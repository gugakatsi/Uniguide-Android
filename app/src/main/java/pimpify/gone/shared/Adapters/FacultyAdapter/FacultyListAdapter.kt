package pimpify.gone.shared.Adapters.FacultyAdapter

import android.app.Activity
import android.support.design.widget.FloatingActionButton
import android.support.v7.widget.CardView
import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import io.realm.RealmRecyclerViewAdapter
import io.realm.RealmResults
import pimpify.gone.R
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.mappers.Mapper
import pimpify.gone.shared.utils.fontFactory
import pimpify.gone.ui.FacultyDetail.FacultyDetail
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetailFragment
import kotlinx.android.synthetic.main.item_faculty.view.*


/**
 * Created by el on 5/9/17.
 */
class FacultyListAdapter(private val activity: Activity,
                         val isTwoPane: Boolean,
                         val presenter: FacultyAdapterPresenter)
    : RecyclerView.Adapter<FacultyListAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(LayoutInflater.from(activity).inflate(R.layout.item_faculty, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        presenter.bind(holder)
        presenter.onBindViewHolder(position)

        holder.facultyCard.setOnClickListener {
           presenter.onFacultyCardClick(isTwoPane)
        }

        holder.buttonFavorite.setOnClickListener {
            presenter.onFavoriteButtonClick()
        }
    }

    override fun getItemCount(): Int = presenter.getFacultiesRowCount()

    /* Filtering data with various filters , see FacultyAdapterPresenter.kt */
    fun filterData() {
        presenter.filterResults()
        notifyDataSetChanged()
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView),FacultyAdapterView {

        /* TODO this is shit again i know */
        val buttonFavorite = itemView.button_add_to_favorite
        val facultyCard = itemView.card_view

        /* implemeting view members*/

        override fun setFacultyName(facultyName: String) = itemView.text_faculty.setText(facultyName)

        override fun setUniversityName(universityName: String) = itemView.text_university.setText(universityName)

        override fun setUniversityImage(universityImage: Int) = itemView.image_university.setImageResource(universityImage)

        override fun setUniversityLogo(universityLogo: Int) = itemView.image_university_logo.setImageResource(universityLogo)


        override fun addFacultyFragment(facultyId: String) {
            activity.fragmentManager.beginTransaction()
                    .replace(R.id.item_detail_container,FacultyDetailFragment.newInstance(facultyId))
                    .commit()
        }

        override fun launchFacultyDetailActivity(facultyId: String) = activity.startActivity(FacultyDetail.getStartIntent(activity,facultyId))

        override fun notifyDataUpdate() = notifyDataSetChanged()

        init {
            itemView.text_university.typeface = fontFactory.dejavuBold(activity)
            itemView.text_faculty.typeface = fontFactory.capsHeader(activity)
        }
    }
}