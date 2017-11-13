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

    private fun validateSubjects(subject: String,
                                 additionalSubject: String,
                                 foreignSubject: String,
                                 isSpinnerVisible: Boolean): Boolean {
        if(subject == "აირჩიე საგანი") {
            view?.showError("აირჩიე მეოთხე საგანი")
            return false
        } else if(additionalSubject == "აირჩიე საგანი" && isSpinnerVisible) {
            view?.showError("აირჩიე მეხუთე საგანი")
            return false
        } else if(foreignSubject == "აირჩიე უცხო ენა") {
            view?.showError("აირჩიე უცხო ენა")
            return false
        } else {
            return true
        }
    }

    fun onSubmit(subject: String,
                 additionalSubject: String,
                 foreignSubject: String,
                 isSpinnerVisible: Boolean) {
        if(validateSubjects(subject,
                            additionalSubject,
                            foreignSubject,
                            isSpinnerVisible)) {
            val extraSubject = when(additionalSubject) {
                null -> subject
                "აირჩიე საგანი" -> subject
                else -> additionalSubject
            }

            view?.startResultActivity(view!!.getSubject(), extraSubject)
        }
    }
}