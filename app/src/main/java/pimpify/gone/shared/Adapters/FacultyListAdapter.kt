package pimpify.gone.shared.Adapters

import android.support.v7.widget.CardView
import pimpify.gone.R.id.card_view
import android.widget.TextView
import android.support.v7.widget.RecyclerView
import android.support.v4.content.ContextCompat.startActivity
import android.content.Intent
import android.os.Bundle
import android.text.Html
import android.view.LayoutInflater
import android.view.ViewGroup
import io.realm.RealmResults
import android.app.Activity
import android.view.View
import android.widget.ImageView
import io.realm.RealmRecyclerViewAdapter
import pimpify.gone.R
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.mappers.Mapper
import pimpify.gone.shared.utils.fontFactory


/**
 * Created by el on 5/9/17.
 */
class FacultyListAdapter(internal var activity: Activity, items: RealmResults<Faculty>, internal var mTwoPane: Boolean) : RealmRecyclerViewAdapter<Faculty, FacultyListAdapter.ViewHolder>(activity, items, true) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_faculty, parent, false)
        val viewHolder = ViewHolder(view)
        return viewHolder
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentFaculty = data!![position]
        holder.text_faculty.text = currentFaculty.Fakulteti
        holder.text_university.text = currentFaculty.Universiteti
        //holder.image_university_logo.setImageResource(Mapper.LogoMapper!!.get("001")!!)
        holder.image_university.setImageResource(Mapper.BackgroundImageMapper.get(currentFaculty.id())!!)

        holder.card.setOnClickListener { view ->
            if (mTwoPane) {
//                val arguments = Bundle()
//                arguments.putString(Detail_Fragment.PROGRAMA_ID, currentFaculty.getPrograma())
//
//                val fragment = Detail_Fragment()
//                fragment.setArguments(arguments)
//
//                activity.fragmentManager.beginTransaction()
//                        .replace(R.id.item_detail_container, fragment)
//                        .commit()
            } else {
//                val intent = Intent(activity, Detailed::class.java)
//                        .putExtra("programaID", currentFaculty.getPrograma())
//                        .putExtra("logoID", currentFaculty.getLogoIndex())
//                activity.startActivity(intent)
            }
        }
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var card: CardView
        var image_university: ImageView
        var text_university: TextView
        var image_university_logo: ImageView
        var text_faculty: TextView

        init {
            card = itemView.findViewById(R.id.card_view) as CardView
            image_university = itemView.findViewById(R.id.image_university) as ImageView
            text_university = itemView.findViewById(R.id.text_university) as TextView
            image_university_logo = itemView.findViewById(R.id.image_university_logo) as ImageView
            text_faculty = itemView.findViewById(R.id.text_faculty) as TextView

            text_university.typeface = fontFactory.dejavuBold(context)
            text_faculty.typeface = fontFactory.capsHeader(context)
        }
    }
}