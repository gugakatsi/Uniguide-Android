package pimpify.gone.ui.FacultyDetail

import pimpify.gone.data.Interactors.DatabaseInteractor
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by el on 5/7/17.
 */
class FacultyDetailPresenter(databaseInteractor: DatabaseInteractor) : BasePresenter<FacultyDetailView> {
    var view: FacultyDetailView ? = null
    val databaseInteractor = databaseInteractor

    override fun bind(view: FacultyDetailView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun getFacultyDetails(id: String) = databaseInteractor.findFaculty(id)

    fun getFacultyScores(id: String) {

    }

    fun addOrRemoveFromFavorites(id: String) {
        if (databaseInteractor.isFavorite(id)) {

        } else {

        }
    }
}