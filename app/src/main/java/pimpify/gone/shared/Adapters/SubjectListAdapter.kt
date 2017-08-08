package pimpify.gone.shared.Adapters

import android.app.Activity
import android.content.Context
import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import pimpify.gone.R
import pimpify.gone.data.Models.Faculty.Subject
import pimpify.gone.shared.utils.fontFactory


/**
 * Created by el on 5/9/17.
 */
class SubjectListAdapter(val context: Context,
                         val subjects: Map<String,Subject>,
                         val keys: ArrayList<String>) : BaseAdapter() {


    override fun getView(position: Int, p1: View?, p2: ViewGroup?): View {
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val rowView = inflater.inflate(R.layout.item_list_subject,null)

        val currentSubjectName = keys[position]
        val currentSubject = subjects[keys[position]]

        val textSubject = rowView.findViewById(R.id.text_subject) as TextView
        val textKoeficienti = rowView.findViewById(R.id.text_subject_koeficienti) as TextView
        val textQvota = rowView.findViewById(R.id.text_subject_qvota) as TextView
        val textZgvari = rowView.findViewById(R.id.text_subject_zgvari) as TextView
        val textShezgudva = rowView.findViewById(R.id.text_subject_shezgudva) as TextView

        textSubject.setText(currentSubjectName)
        textKoeficienti.text = "კოეფიციენტი ${currentSubject?.Koeficienti}"
        textQvota.text = "ქვოტა ${currentSubject?.Qvota}"
        textZgvari.text = "ზღვარი ${currentSubject?.Zgvari}"
        textShezgudva.text = "შეზღუდვა ${currentSubject?.Shezgudva}"


        return rowView
    }

    override fun getItem(p0: Int) = null

    override fun getItemId(p0: Int): Long = 0

    override fun getCount() = subjects.size

}