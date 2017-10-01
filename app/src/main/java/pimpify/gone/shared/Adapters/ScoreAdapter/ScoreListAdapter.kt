package pimpify.gone.shared.Adapters.ScoreAdapter

import android.content.Context
import android.support.v7.widget.RecyclerView
import android.view.View
import android.view.ViewGroup
import pimpify.gone.data.Models.Score.Score
import android.view.LayoutInflater
import pimpify.gone.R
import kotlinx.android.synthetic.main.item_score.view.*


/**
 * Created by zoolander on 10/1/17.
 */
class ScoreListAdapter(private val context: Context,private val presenter: ScoreAdapterPresenter)
    : RecyclerView.Adapter<ScoreListAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup?, viewType: Int) = ViewHolder(LayoutInflater.from(context).inflate(R.layout.item_score, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int)  = presenter.onBindViewHolder(position,holder)

    override fun getItemCount() = presenter.getScoresRowsCount()

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView),ScoreListViewHolderView {

        override fun setUniversiteti(universiteti: String) = itemView.textview_fakulteti.setText(universiteti)

        override fun setFakulteti(fakulteti: String) = itemView.textview_fakulteti.setText(fakulteti)

    }
}