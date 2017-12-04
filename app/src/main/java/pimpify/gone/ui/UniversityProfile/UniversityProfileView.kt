package pimpify.gone.ui.UniversityProfile

import pimpify.gone.data.Models.University
import pimpify.gone.ui.Base.BaseView

/**
 * Created by desire-rawr on 11/2/17.
 */

interface UniversityProfileView : BaseView {

    fun startUniversityFacultiesActivity(university: String)

    fun makeToolbarColorfull()

    fun makeToolbarTransparent()

    fun showToolbar()

    fun dismissToolbar()

    fun showLogo()

    fun dismissLogo()

    fun isLogoVisible(): Boolean

    fun animateLogoInvisibility()

    fun animateLogoVisibility()

    fun setupUniversityProfileView(universityInfo: University)

}
