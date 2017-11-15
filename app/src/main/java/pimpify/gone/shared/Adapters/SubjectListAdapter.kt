package pimpify.gone.shared.Adapters

import android.content.Context
import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import pimpify.gone.R
import pimpify.gone.data.Models.Faculty.Subject
import kotlinx.android.synthetic.main.item_list_subject.view.*



/**
 * Created by el on 5/9/17.
 */
class SubjectListAdapter(private val context: Context,
                         private val subjects: Map<String,Subject>,
                         private val keys: List<String>) : RecyclerView.Adapter<SubjectListAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup?, viewType: Int): ViewHolder
            = ViewHolder(LayoutInflater.from(context).inflate(R.layout.item_list_subject, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentSubjectName = keys[position]
        val currentSubject = subjects[keys[position]]

        holder.textSubject.text = currentSubjectName
        holder.textKoeficienti.text = "კოეფიციენტი ${currentSubject?.Koeficienti}"
        holder.textQvota.text = "ქვოტა ${currentSubject?.Qvota}"
        holder.textZgvari.text = "ზღვარი ${currentSubject?.Zgvari}"
        holder.textShezgudva.text = "შეზღუდვა ${currentSubject?.Shezgudva}"
    }

    override fun getItemCount(): Int  = subjects.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textSubject = itemView.text_subject
        val textKoeficienti = itemView.text_subject_koeficienti
        val textQvota = itemView.text_subject_qvota
        val textZgvari = itemView.text_subject_zgvari
        val textShezgudva = itemView.text_subject_shezgudva
    }

}