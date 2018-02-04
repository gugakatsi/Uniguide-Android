package pimpify.gone.ui.SearchFaculties

import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface SearchFacultyView : BaseView {

    fun saveSearchQuery(query: String)

    fun setFacultyFragment(faculty: Faculty)

    fun setNotFoundFragment()

    fun showError(message: String)

}