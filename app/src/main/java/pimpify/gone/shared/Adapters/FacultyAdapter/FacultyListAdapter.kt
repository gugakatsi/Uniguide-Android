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
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetail_Fragment


/**
 * Created by el on 5/9/17.
 */
class FacultyListAdapter(val activity: Activity, items: RealmResults<Faculty>,val mTwoPane: Boolean)
    : RealmRecyclerViewAdapter<Faculty, FacultyListAdapter.ViewHolder>(activity, items, true) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_faculty, parent, false)
        val viewHolder = ViewHolder(view)
        return viewHolder
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentFaculty = data!![position]
        holder.text_faculty.text = currentFaculty.Fakulteti
        holder.text_university.text = currentFaculty.Universiteti
        //holder.image_university_logo.setImageResource(Mapper.LogoMapper.get("001")!!)
        holder.image_university.setImageResource(Mapper.BackgroundImageMapper.get(currentFaculty.id())!!)

        holder.card.setOnClickListener {
            if (mTwoPane) {
                activity.fragmentManager.beginTransaction()
                        .replace(R.id.item_detail_container,FacultyDetail_Fragment.newInstance(currentFaculty.Programa))
                        .commit()
            } else {
                activity.startActivity(FacultyDetail.getStartIntent(activity,currentFaculty.Programa))
            }
        }

        holder.button_favorite.setOnClickListener {
            // shared logic xD
        }
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var card: CardView
        var button_favorite: FloatingActionButton
        var image_university: ImageView
        var text_university: TextView
        var image_university_logo: ImageView
        var text_faculty: TextView

        init {
            card = itemView.findViewById(R.id.card_view) as CardView
            button_favorite = itemView.findViewById(R.id.button_add_to_favorite) as FloatingActionButton

            image_university = itemView.findViewById(R.id.image_university) as ImageView
            text_university = itemView.findViewById(R.id.text_university) as TextView
            image_university_logo = itemView.findViewById(R.id.image_university_logo) as ImageView
            text_faculty = itemView.findViewById(R.id.text_faculty) as TextView

            text_university.typeface = fontFactory.dejavuBold(context)
            text_faculty.typeface = fontFactory.capsHeader(context)
        }
    }
}