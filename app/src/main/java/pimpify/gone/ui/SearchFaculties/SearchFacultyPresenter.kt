package pimpify.gone.ui.SearchFaculties

import pimpify.gone.data.Interactors.DatabaseInteractor
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by el on 5/7/17.
 */
class SearchFacultyPresenter : BasePresenter<SearchFacultyView> {

    var view: SearchFacultyView? = null

    override fun bind(view: SearchFacultyView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun findFaculty(facultyId: String) = when(facultyId.length) {
        7 -> view?.setFragment(facultyId)
        else -> view?.showError("პროგრამის ნომერი უნდა იყოს 7 ნიშნა")
    }
}