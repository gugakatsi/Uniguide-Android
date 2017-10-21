package pimpify.gone.shared.Adapters.ScoreAdapter

/**
 * Created by zoolander on 10/1/17.
 */
interface ScoreListViewHolderView {

    fun showFacultyTextView()

    fun setFakulteti(fakulteti: String)

    fun setQartuli(score: Int)

    fun setUnarebi(score: Int)

    fun setUcxoEna(score: Int)

    fun setArchevitiSagani(subject: String)

    fun setSakonkursoQula(score: Int)

}