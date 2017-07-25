package pimpify.gone.ui.FacultyDetail

import pimpify.gone.data.Interactors.DatabaseInteractor
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by el on 5/7/17.
 */
class FacultyDetailPresenter(val databaseInteractor: DatabaseInteractor) : BasePresenter<FacultyDetailView> {
    var view: FacultyDetailView ? = null

    override fun bind(view: FacultyDetailView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun getFacultyDetails(facultyId: String) = databaseInteractor.findFaculty(facultyId)

    fun getFacultyScores(facultyId: String) { /* TODO fetch data from Firebase */}

    fun addOrRemoveFromFavorites(facultyId: String) = when (databaseInteractor.isFavorite(facultyId)) {
        true  -> databaseInteractor.removeFromFavorite(facultyId)
        false -> databaseInteractor.addToFavorite(facultyId)
    }

    fun checkFavoriteButton(facultyID: String) = when(databaseInteractor.isFavorite(facultyID)) {
        true  -> view?.setRemoveButton()
        false -> view?.setAddButton()
    }
}