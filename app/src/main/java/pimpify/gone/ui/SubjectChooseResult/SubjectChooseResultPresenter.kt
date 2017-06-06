package pimpify.gone.ui.SubjectChooseResult

import pimpify.gone.data.Interactors.DatabaseInteractor
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by el on 5/7/17.
 */
class SubjectChooseResultPresenter(databaseInteractor: DatabaseInteractor) : BasePresenter<SubjectChooseResultView> {
    private var view : SubjectChooseResultView ? = null
    private val databaseInteractor = databaseInteractor

    override fun bind(view: SubjectChooseResultView) {
        this.view = view
    }

    override  fun unbind() {
        view = null
    }

    fun getFaculties(subject: String,additionalSubject: String) = databaseInteractor.findFacultiesBySubjects(subject,additionalSubject)
}