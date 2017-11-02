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

    fun checkToolbarVisibility() {}

    fun getUniversityInfo() {}

    fun getUniversityFaculties() {}

}