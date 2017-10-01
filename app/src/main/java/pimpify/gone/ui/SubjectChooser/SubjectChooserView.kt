package pimpify.gone.ui.SubjectChooser

import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface SubjectChooserView : BaseView {

    fun showError(message: String)

    fun setupSpinners()

    fun changeButton(title: Int,icon: Int)

    fun getSubject(): String

    fun getSubjectAdditional(): String

    fun getForeignSubject(): String

    fun isSpinnerVisible(): Boolean

    fun showSpinner()

    fun dismissSpinner()

    fun startResultActivity(subject: String,additionalSubject: String)

}