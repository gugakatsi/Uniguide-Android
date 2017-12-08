package pimpify.gone.ui.FacultyDetail

import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.Faculty.Subject
import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface FacultyDetailView : BaseView {

    fun displayFacultyInfo(currentFaculty: Faculty)

    fun displaySubjectsInfo(subjects: Map<String, Subject>, keys: List<String>)

    fun startUniversityProfileActivity(id: String)

    fun startComparePointsActivity(facultyId: String)

    fun addToFavorites()

    fun setRemoveButton()

    fun setAddButton()

    fun showToolbar()

    fun dismissToolbar()

    fun showUniversityButton()

    fun dismissUniversityButton()

}