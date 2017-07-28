package pimpify.gone.ui.SearchFaculties

import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface SearchFacultyView : BaseView {

    fun setFragment(facultyId: String)

    fun showError(message: String)

}