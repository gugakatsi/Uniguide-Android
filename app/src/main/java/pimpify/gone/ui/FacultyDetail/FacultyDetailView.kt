package pimpify.gone.ui.FacultyDetail

import android.view.View
import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface FacultyDetailView : BaseView {

    fun displayFacultyInfo(view: View)

    fun getBundleData()

    fun setupRecyclerView(view: View)

    fun addToFavorites()

    fun setRemoveButton()

    fun setAddButton()

}