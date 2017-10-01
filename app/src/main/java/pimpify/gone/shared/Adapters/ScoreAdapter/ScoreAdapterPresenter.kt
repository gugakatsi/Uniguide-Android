package pimpify.gone.shared.Adapters.ScoreAdapter

import pimpify.gone.data.Models.Score.Score

/**
 * Created by zoolander on 10/1/17.
 */
class ScoreAdapterPresenter(private val scores: ArrayList<Score>) {

    fun onBindViewHolder(position: Int,view: ScoreListViewHolderView) {
        val currentScore = scores[position]
        view.setUniversiteti(currentScore.Universiteti)
        view.setFakulteti(currentScore.Fakulteti)
    }

    fun getScoresRowsCount() = scores.size

}