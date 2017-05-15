package pimpify.gone.ui.SubjectChooser

import pimpify.gone.data.Interactors.DatabaseInteractor

/**
 * Created by el on 5/7/17.
 */
class SubjectChooserPresenter(databaseInteractor: DatabaseInteractor) {
    private var view: SubjectChooserView ? = null
    private val dbInteractor = databaseInteractor

    fun bind(view: SubjectChooserView) {
        this.view = view
    }

    fun unbind() {
        view = null
    }

    fun validateSubjects(subject: String,additionalSubject: String) {
        if(subject != "") {
            view?.showError()
            return
        } else if(additionalSubject != null && additionalSubject != "") {
            view?.showError()
            return
        }
    }

    fun addSubject(isVisible: Boolean) {
        if(isVisible) {
            view?.showSpinner()
        } else {
            view?.dismissSpinner()
        }
    }

    fun onSubmit(subject: String,additionalSubject: String) {

    }
}