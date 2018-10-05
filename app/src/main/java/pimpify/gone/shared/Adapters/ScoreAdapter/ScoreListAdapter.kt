package pimpify.gone.shared.Adapters.ScoreAdapter

import android.content.Context
import android.support.v7.widget.RecyclerView
import android.text.Html
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.item_score.view.*
import pimpify.gone.R


/**
 * Created by zoolander on 10/1/17.
 */
class ScoreListAdapter(private val context: Context,private val presenter: ScoreAdapterPresenter)
    : RecyclerView.Adapter<ScoreListAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
            = ViewHolder(LayoutInflater.from(context).inflate(R.layout.item_score, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int)  = presenter.onBindViewHolder(position,holder)

    override fun getItemCount() = presenter.getScoresRowsCount()

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView),ScoreListViewHolderView {

        override fun showFacultyTextView() {
            itemView.textview_fakulteti.visibility = View.VISIBLE
        }

        override fun setQartuli(score: String) {
            itemView.textview_georgian_native.text = Html.fromHtml("<b>ქართული</b> $score")
        }

        override fun setUnarebi(score: String) {
            itemView.textview_unarebi.text = Html.fromHtml("<b>უნარები</b> $score")
        }

        override fun setUcxoEna(score: String) {
            itemView.textview_foreign.text = Html.fromHtml("<b>უცხოენა</b> $score")
        }

        override fun setArchevitiSagani(subject: String) {
            itemView.textview_chosen_subject.text = Html.fromHtml("<b>არჩევითი საგანი/ქულა</b> $subject")
        }

        override fun setSakonkursoQula(score: String) {
            itemView.textview_concurrency_score.text = Html.fromHtml("<b>საკონკურსო ქულა</b> $score")
        }

        override fun setFakulteti(fakulteti: String) {
            itemView.textview_fakulteti.text = Html.fromHtml("<b>ფაკულტეტი</b> : $fakulteti")
        }

    }
}