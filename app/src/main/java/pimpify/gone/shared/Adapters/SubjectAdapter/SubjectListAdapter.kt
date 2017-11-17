package pimpify.gone.shared.Adapters.SubjectAdapter

import android.content.Context
import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import pimpify.gone.R
import pimpify.gone.data.Models.Faculty.Subject
import kotlinx.android.synthetic.main.item_list_subject.view.*



/**
 * Created by el on 5/9/17.
 */
class SubjectListAdapter(private val context: Context,
                         private val presenter: SubjectAdapterPresenter) : RecyclerView.Adapter<SubjectListAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup?, viewType: Int): ViewHolder
            = ViewHolder(LayoutInflater.from(context).inflate(R.layout.item_list_subject, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = presenter.onBindViewHolder(holder, position)

    override fun getItemCount(): Int  = presenter.getItemCount()

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView), SubjectAdapterHolderView {

        override fun setSubjectName(subject: String) {
            itemView.text_subject.text = subject
        }

        override fun setKoeficienti(koeficienti: Int?) {
            itemView.text_subject_koeficienti.text = "კოეფიციენტი $koeficienti"
        }

        override fun setQvota(qvota: Int?) {
            itemView.text_subject_qvota.text = "ქვოტა $qvota"
        }

        override fun setZgvari(zgvari: Int?) {
            itemView.text_subject_zgvari.text = "ზღვარი $zgvari"
        }

        override fun setShezgudva(shezgudva: String?) {
            itemView.text_subject_shezgudva.text = "შეზღუდვა $shezgudva"
        }
    }

}