package pimpify.gone.ui.UniversityProfile

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Interactors.local.UniversityDbInteractor.UniversityDbInteractor
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by desire-rawr on 11/2/17.
 */
class UniversityProfilePresenter(private val facultiesDbInteractor: FacultyDbInteractor,
                                 private val universityDbInteractor: UniversityDbInteractor) : BasePresenter<UniversityProfileView> {

    private var view: UniversityProfileView ? = null

    private val IMAGE_VISIBILITY_LIMIT = 70 // determing whether logo should be visible or not

    override fun bind(view: UniversityProfileView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun checkToolbarVisibility(launchedFromActivity: Boolean) = when(launchedFromActivity) {
        true -> view?.showToolbar()
        false -> view?.dismissToolbar()
    }

    fun checkLogoVisibility(maxScrollSize: Int, verticalOffSet: Int) {
        if (maxScrollSize != 0) {
            val currentScrollPercentage = (Math.abs(verticalOffSet)) * 100 / maxScrollSize

            if (currentScrollPercentage >= IMAGE_VISIBILITY_LIMIT) {
                if (view!!.isLogoVisible()) {
                    view?.animateLogoInvisibility()
                    view?.dismissLogo()
                    view?.makeToolbarColorfull()
                }
            }
            if (currentScrollPercentage < IMAGE_VISIBILITY_LIMIT) {
                if (view!!.isLogoVisible() == false) {
                    view?.makeToolbarTransparent()
                    view?.animateLogoVisibility()
                    view?.showLogo()
                }
            }
        }
    }

    fun setupUniversityProfile(universityName: String)
            = view?.setupUniversityProfileView(getUniversityInfo(universityName))


    private fun getUniversityInfo(universityName: String)
            = universityDbInteractor.getUniversityInfo(universityName)

    fun getUniversityFaculties(universityName: String) {}

}