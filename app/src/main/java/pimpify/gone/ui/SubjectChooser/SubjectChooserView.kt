package pimpify.gone.ui.SubjectChooser

/**
 * Created by el on 5/7/17.
 */
interface SubjectChooserView {
    fun showError()
    fun getSubject(): String
    fun getSubjectAdditional(): String
    fun showSpinner()
    fun dismissSpinner()
    fun submit()
}