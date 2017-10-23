package pimpify.gone.ui.FacultyDetail

import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface FacultyDetailView : BaseView {

    fun displayFacultyInfo()

    fun getBundleData()

    fun setupGridView()

    fun addToFavorites()

    fun setRemoveButton()

    fun setAddButton()

    fun showToolbar()

    fun dismissToolbar()

}