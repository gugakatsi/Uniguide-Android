package pimpify.gone.ui.SubjectChooser

import pimpify.gone.ui.BasePresenter
import pimpify.gone.ui.BaseView

/**
 * Created by el on 5/7/17.
 */
class SubjectChooserPresenter  {
    private var view: SubjectChooserView ? = null

    fun bind(view: SubjectChooserView) {
        this.view = view
    }

    fun unbind() {
        view = null
    }

    fun addSubject() {
        if(view!!.isSpinnerVisible()) {
            view?.dismissSpinner()
        } else {
            view?.showSpinner()
        }
    }

    fun validateSubjects(): Boolean {
        if(view?.getSubject() == "აირჩიე საგანი") {
            view?.showError("აირჩიე მეოთხე საგანი")
            return false
        } else if(view?.getSubjectAdditional() == "აირჩიე საგანი") {
            view?.showError("აირჩიე მეხუთე საგანი")
            return false
        } else if(view?.getForeignSubject() == "აირჩიე უცხო ენა") {
            view?.showError("აირჩიე უცხო ენა")
            return false
        } else {
            return true
        }
    }

    fun onSubmit() {
        if(validateSubjects()) {
            view?.startResultActivity(view!!.getSubject(),view!!.getSubjectAdditional())
        }
    }
}