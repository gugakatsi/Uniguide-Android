package pimpify.gone.ui.UniveristyProfile

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Interactors.local.UniversityDbInteractor.UniversityDbInteractor
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by desire-rawr on 11/2/17.
 */
class UniversityProfilePresenter(private val facultiesDbInteractor: FacultyDbInteractor,
                                 private val universityDbInteractor: UniversityDbInteractor) : BasePresenter<UniversityProfileView> {

    private var view: UniversityProfileView ? = null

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

    fun checkLogoVisibility(maxScrollSize: Int,verticalOffSet: Int) {
        if (maxScrollSize != 0) {
            val currentScrollPercentage = (Math.abs(verticalOffSet)) * 100 / maxScrollSize

            if (currentScrollPercentage >= 70) {
                if (view!!.isLogoVisible()) {
                    view?.dismissLogo()
                }
            }
            if (currentScrollPercentage < 70) {
                if (view!!.isLogoVisible() == false) {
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