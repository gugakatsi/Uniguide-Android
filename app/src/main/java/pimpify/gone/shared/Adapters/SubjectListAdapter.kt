package pimpify.gone.shared.Adapters

import android.app.Activity
import android.support.design.widget.FloatingActionButton
import android.support.v7.widget.CardView
import android.support.v7.widget.RecyclerView
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import io.realm.RealmRecyclerViewAdapter
import io.realm.RealmResults
import org.w3c.dom.Text
import pimpify.gone.R
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.Faculty.Subject
import pimpify.gone.shared.mappers.Mapper
import pimpify.gone.shared.utils.fontFactory
import pimpify.gone.ui.FacultyDetail.FacultyDetail
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetail_Fragment


/**
 * Created by el on 5/9/17.
 */
class SubjectListAdapter(val activity: Activity,val items: Map<String,Subject>,val keys: ArrayList<String>)
    : RecyclerView.Adapter<SubjectListAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(activity).inflate(R.layout.item_list_subject, parent, false)
        val viewHolder = ViewHolder(view)
        return viewHolder
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val subject_name = keys[position]
        val subject = items.get(subject_name)

        holder.text_subject.text = subject_name
        holder.text_subject_koeficienti.text = "კოეფიციენტი ${subject?.Qvota.toString()}"
        holder.text_subject_qvota.text = "ქვოტა ${subject?.Qvota.toString()}"
        holder.text_subject_zgvari.text = "ზღვარი ${subject?.Zgvari.toString()}"
        holder.text_subject_shezgudva.text = "შეზღუდვა ${subject?.Shezgudva}"
    }

    override fun getItemCount() = items.size

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val text_subject: TextView
        val text_subject_koeficienti: TextView
        val text_subject_qvota: TextView
        val text_subject_zgvari: TextView
        val text_subject_shezgudva: TextView

        init {
            text_subject = itemView.findViewById(R.id.text_subject) as TextView
            text_subject_koeficienti = itemView.findViewById(R.id.text_subject_koeficienti) as TextView
            text_subject_qvota = itemView.findViewById(R.id.text_subject_qvota) as TextView
            text_subject_zgvari = itemView.findViewById(R.id.text_subject_zgvari) as TextView
            text_subject_shezgudva = itemView.findViewById(R.id.text_subject_shezgudva) as TextView

            /* TODO replace with caligraphy */
            text_subject.typeface = fontFactory.capsHeader(activity)
            text_subject_koeficienti.typeface = fontFactory.dejavuBold(activity)
            text_subject_qvota.typeface = fontFactory.dejavuBold(activity)
            text_subject_zgvari.typeface = fontFactory.dejavuBold(activity)
            text_subject_shezgudva.typeface = fontFactory.dejavuBold(activity)
        }
    }
}