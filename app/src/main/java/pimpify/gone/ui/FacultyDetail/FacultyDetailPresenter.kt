package pimpify.gone.ui.FacultyDetail

import pimpify.gone.data.Interactors.DatabaseInteractor
import pimpify.gone.data.Models.Faculty.Subject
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

    fun getFaculty(facultyId: String) = databaseInteractor.findFaculty(facultyId)

    /* TODO  */
    fun getFacultySubjects(facultyId: String) = databaseInteractor.getAvailableSubjects(databaseInteractor.findFaculty(facultyId))

    /* TODO */
    fun getFacultyKeys(items: Map<String, Subject>): ArrayList<String> {
        val keys = ArrayList<String>()
        for((key,value) in items) { keys.add(key) }
        return keys
    }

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