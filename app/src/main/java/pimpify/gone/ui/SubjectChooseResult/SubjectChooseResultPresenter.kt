package pimpify.gone.ui.SubjectChooseResult

import pimpify.gone.data.Interactors.DatabaseInteractorImpl

/**
 * Created by el on 5/7/17.
 */
class SubjectChooseResultPresenter(databaseInteractorImpl: DatabaseInteractorImpl) {
    private var view : SubjectChooseResultView ? = null
    private val databaseInteractor = databaseInteractorImpl

    fun bind(subjectChooseResultView: SubjectChooseResultView) {
        view = subjectChooseResultView
    }

    fun unbind() {
        view = null
    }

    fun getFaculties(subject: String,additionalSubject: String) = databaseInteractor.findFacultiesBySubjects(subject,additionalSubject)
}