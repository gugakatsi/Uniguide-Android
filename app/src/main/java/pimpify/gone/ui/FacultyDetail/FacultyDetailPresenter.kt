package pimpify.gone.ui.FacultyDetail

import pimpify.gone.data.Interactors.DatabaseInteractor

/**
 * Created by el on 5/7/17.
 */
class FacultyDetailPresenter(databaseInteractor: DatabaseInteractor) {
    var view: FacultyDetailView ? = null
    val databaseInteractor = databaseInteractor

    fun bind(facultyDetailView: FacultyDetailView) {
        view = facultyDetailView
    }

    fun unbind() {
        view = null
    }

    fun getFacultyDetails(id: String) {

    }

    fun getFacultyScores(id: String) {

    }

    fun addOrRemoveFromFavorites(id: String) {

    }
}