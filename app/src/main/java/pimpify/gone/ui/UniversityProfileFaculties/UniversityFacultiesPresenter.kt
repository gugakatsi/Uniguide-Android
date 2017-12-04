package pimpify.gone.ui.UniversityProfileFaculties

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by desire-rawr on 12/4/17.
 */
class UniversityFacultiesPresenter(private val facultiesDbInteractor: FacultyDbInteractor) : BasePresenter<UniversityFacultiesView> {

    private var view: UniversityFacultiesView ? = null

    override fun bind(view: UniversityFacultiesView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun getUniversityFaculties(university: String) {
        view?.setupRecyclerView(facultiesDbInteractor.findFacultiesByUni(university)
                .filter { it.Akreditebuli } as ArrayList<Faculty>)
    }
}