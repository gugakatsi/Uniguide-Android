package pimpify.gone.ui.SubjectChooseResult

import pimpify.gone.data.Interactors.DatabaseInteractor

/**
 * Created by el on 5/7/17.
 */
class SubjectChooseResultPresenter(databaseInteractor: DatabaseInteractor) {
    private var view : SubjectChooseResultView ? = null
    private val databaseInteractor = databaseInteractor

    fun bind(subjectChooseResultView: SubjectChooseResultView) {
        view = subjectChooseResultView
    }

    fun unbind() {
        view = null
    }

    fun getFaculties(subject: String,additionalSubject: String) = databaseInteractor.findFacultiesBySubjects(subject,additionalSubject)
}