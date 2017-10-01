package pimpify.gone.ui.ComparePoints

import pimpify.gone.data.Models.Score.Score
import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface ComparePointsView : BaseView {

    fun showError(error: String)

    fun showEmptyError()

    fun setupRecyclerView(scores: ArrayList<Score>)

}