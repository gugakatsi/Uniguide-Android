package pimpify.gone.ui.SearchFaculties

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by el on 5/7/17.
 */
class SearchFacultyPresenter(private val databaseInteractor: FacultyDbInteractor) : BasePresenter<SearchFacultyView> {

    var view: SearchFacultyView? = null

    override fun bind(view: SearchFacultyView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun findFaculty(facultyId: String) = when (facultyId.length) {
        7 -> {
            if (databaseInteractor.isFacultyInDb(facultyId)) {
                view?.setFacultyFragment(facultyId)
            } else {
                view?.setNotFoundFragment()
                view?.showError("მსგავსი ნომრით ფაკულტეტი ვერ მოიძებნა")
            }
        }
        else -> view?.showError("პროგრამის ნომერი უნდა იყოს 7 ნიშნა")
    }
}