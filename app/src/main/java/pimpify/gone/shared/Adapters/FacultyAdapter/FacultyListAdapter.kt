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
class FacultyListAdapter(private val activity: Activity, items: RealmResults<Faculty>,private val isTwoPane: Boolean)
    : RealmRecyclerViewAdapter<Faculty, FacultyListAdapter.ViewHolder>(activity, items, true) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(LayoutInflater.from(context).inflate(R.layout.item_faculty, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentFaculty = data!![position]
        holder.text_faculty.text = currentFaculty.Fakulteti
        holder.text_university.text = currentFaculty.Universiteti
        //holder.image_university_logo.setImageResource(Mapper.LogoMapper.get("001")!!)
        holder.image_university.setImageResource(Mapper.getBackgroundImage(currentFaculty.id()))

        holder.card.setOnClickListener {
            if (isTwoPane) {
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
        val card = itemView.findViewById(R.id.card_view) as CardView
        val button_favorite = itemView.findViewById(R.id.button_add_to_favorite) as FloatingActionButton

        val image_university = itemView.findViewById(R.id.image_university) as ImageView
        val text_university = itemView.findViewById(R.id.text_university) as TextView
        val image_university_logo = itemView.findViewById(R.id.image_university_logo) as ImageView
        val text_faculty = itemView.findViewById(R.id.text_faculty) as TextView

        init {
            text_university.typeface = fontFactory.dejavuBold(context)
            text_faculty.typeface = fontFactory.capsHeader(context)
        }
    }
}