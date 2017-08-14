package pimpify.gone.ui.SearchFaculties

import android.app.Fragment
import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface SearchFacultyView : BaseView {

    fun setFacultyFragment(id: String)

    fun showError(message: String)

}