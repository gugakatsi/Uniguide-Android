package pimpify.gone.shared.Adapters.ScoreAdapter

import pimpify.gone.data.Models.Score.Score

/**
 * Created by zoolander on 10/1/17.
 */
class ScoreAdapterPresenter(private val scores: ArrayList<Score>) {

    fun onBindViewHolder(position: Int, view: ScoreListViewHolderView) {
        val currentScore = scores[position]

        /* if its first card displayed, it should display faculty name too , otherways not*/
        if(position == 0) {
            //view.showFacultyTextView()
            //view.setFakulteti(currentScore.Fakulteti)
        }

        view.setQartuli(currentScore.Qartuli)
        view.setUnarebi(currentScore.Unarebi)
        view.setUcxoEna(currentScore.UcxoEna)
        view.setArchevitiSagani("${currentScore.ArchevitiSagani} ${currentScore.Archeviti}")
        view.setSakonkursoQula(currentScore.SakonkursoQula)
    }

    fun getScoresRowsCount() = scores.size

}