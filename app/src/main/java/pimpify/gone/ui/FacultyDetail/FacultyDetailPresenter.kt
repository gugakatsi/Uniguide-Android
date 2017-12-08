package pimpify.gone.ui.FacultyDetail

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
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

    fun setupFacultyView(facultyId: String) = view?.displayFacultyInfo(getFaculty(facultyId))

    fun setupSubjectsView(facultyId: String) {
        view?.displaySubjectsInfo(getFacultySubjects(facultyId), getFacultyKeys(getFacultySubjects(facultyId)))
    }

    fun onCompareScoreClicked(facultyId: String) = view?.startComparePointsActivity(facultyId)

    fun onUniProfileClicked(facultyId: String) = view?.startUniversityProfileActivity(facultyId.substring(0, 3))

    fun addOrRemoveFromFavorites(facultyId: String) = when (databaseInteractor.isFavorite(facultyId)) {
        true  -> databaseInteractor.removeFromFavorite(facultyId)
        false -> databaseInteractor.addToFavorite(facultyId)
    }

    fun checkFavoriteButton(facultyID: String) = when (databaseInteractor.isFavorite(facultyID)) {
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

    private fun getFaculty(facultyId: String) = databaseInteractor.findFaculty(facultyId)

    private fun getFacultySubjects(facultyId: String)
            = databaseInteractor.getAvailableSubjects(databaseInteractor.findFaculty(facultyId))

    private fun getFacultyKeys(items: Map<String, Subject>) = items.map { it.key }

}