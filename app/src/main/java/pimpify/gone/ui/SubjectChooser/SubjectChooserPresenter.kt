package pimpify.gone.ui.SubjectChooser

import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by el on 5/7/17.
 */
class SubjectChooserPresenter : BasePresenter<SubjectChooserView> {
    private var view: SubjectChooserView ? = null

    override fun bind(view: SubjectChooserView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun addSubject(isSpinnerVisible: Boolean) {
        if(isSpinnerVisible) {
            view?.dismissSpinner()
        } else {
            view?.showSpinner()
        }
    }

    private fun validateSubjects(): Boolean {
        if(view?.getSubject() == "აირჩიე საგანი") {
            view?.showError("აირჩიე მეოთხე საგანი")
            return false
        } else if(view?.getSubjectAdditional() == "აირჩიე საგანი" && view!!.isSpinnerVisible()) {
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
            // validate additional subject first and than pass data
            val additionalSubject = when(view?.getSubjectAdditional()) {
                null -> view!!.getSubject()
                "აირჩიე საგანი" -> view!!.getSubject()
                else -> view!!.getSubject()
            }

            view?.startResultActivity(view!!.getSubject(), additionalSubject)
        }
    }
}