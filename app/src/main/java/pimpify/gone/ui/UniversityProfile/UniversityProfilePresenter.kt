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

    companion object {
        // determing whether image should be visible or not
        private const val IMAGE_VISIBILITY_LIMIT = 70
    }

    override fun bind(view: UniversityProfileView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun onFacultiesButtonClicked(universityId: String)
            = view?.startUniversityFacultiesActivity(universityDbInteractor.getUniversityInfo(universityId).Saxeli)

    fun setupUniversityProfile(universityName: String)
            = view?.setupUniversityProfileView(getUniversityInfo(universityName))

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

    private fun getUniversityInfo(universityName: String)
            = universityDbInteractor.getUniversityInfo(universityName)

}