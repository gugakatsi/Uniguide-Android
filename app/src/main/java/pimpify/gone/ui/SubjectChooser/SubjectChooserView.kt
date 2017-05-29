package pimpify.gone.ui.SubjectChooser

/**
 * Created by el on 5/7/17.
 */
interface SubjectChooserView {
    fun showError(message: String)
    fun getSubject(): String
    fun getSubjectAdditional(): String
    fun getForeignSubject(): String
    fun isSpinnerVisible(): Boolean
    fun showSpinner()
    fun dismissSpinner()
    fun startResultActivity(subject: String,additionalSubject: String)
}