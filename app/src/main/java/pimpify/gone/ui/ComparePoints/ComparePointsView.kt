package pimpify.gone.ui.ComparePoints

import pimpify.gone.data.Models.Score.Score
import pimpify.gone.shared.utils.Network
import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface ComparePointsView : BaseView {

    fun isNetwork(): Boolean

    fun showError(error: String)

    fun showEmptyError()

    fun showProgressDialog(title: String)

    fun dismissProgressDialog()

    fun setupRecyclerView(scores: ArrayList<Score>)

}