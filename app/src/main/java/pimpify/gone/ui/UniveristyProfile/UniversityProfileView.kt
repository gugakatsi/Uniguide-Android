package pimpify.gone.ui.UniveristyProfile

import pimpify.gone.data.Models.University
import pimpify.gone.ui.Base.BaseView

/**
 * Created by desire-rawr on 11/2/17.
 */

interface UniversityProfileView : BaseView {

    fun showToolbar()

    fun dismissToolbar()

    fun setupUniversityProfileView(universityInfo: University)

}
