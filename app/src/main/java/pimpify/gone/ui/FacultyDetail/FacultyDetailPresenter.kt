package pimpify.gone.ui.FacultyDetail

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.Faculty.Subject
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by el on 5/7/17.
 */
class FacultyDetailPresenter(private val databaseInteractor: FacultyDbInteractor) : BasePresenter<FacultyDetailView> {
    private var view: FacultyDetailView ? = null

    override fun bind(view: FacultyDetailView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun setupFacultyView(faculty: Faculty) = view?.displayFacultyInfo(faculty)

    fun setupSubjectsView(faculty: Faculty) {
        val subjects = getFacultySubjects(faculty.Programa)
        view?.displaySubjectsInfo(subjects, getFacultyKeys(subjects))
    }

    fun onCompareScoreClicked(faculty: Faculty) = view?.startComparePointsActivity(faculty.Programa)

    fun onUniProfileClicked(faculty: Faculty) = view?.startUniversityProfileActivity(faculty.id())

    // TODO u suck
    fun addOrRemoveFromFavorites(faculty: Faculty) = when (databaseInteractor.isFavorite(faculty.Programa)) {
        true  -> {
            databaseInteractor.removeFromFavorite(faculty.Programa)
            view?.setAddButton()
        }
        false -> {
            databaseInteractor.addToFavorite(faculty.Programa)
            view?.setRemoveButton()
        }
    }

    fun checkFavoriteButton(faculty: Faculty) = when (faculty.isFavorite) {
        true  -> view?.setRemoveButton()
        false -> view?.setAddButton()
    }

    fun checkToolbarVisibility(launchedFrom: Boolean) = when (launchedFrom) {
        true -> view?.showToolbar()
        false -> view?.dismissToolbar()
    }

    fun checkUniversityButtonVisibility(isButtonEnabled: Boolean) = when (isButtonEnabled) {
        true -> view?.showUniversityButton()
        false -> view?.dismissUniversityButton()
    }

    private fun getFacultySubjects(id: String)
            = databaseInteractor.getAvailableSubjects(databaseInteractor.findFaculty(id))

    private fun getFacultyKeys(items: Map<String, Subject>) = items.map { it.key }

}