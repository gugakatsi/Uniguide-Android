package pimpify.gone.ui.SubjectChooseResult

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Models.FilterForm
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by el on 5/7/17.
 */
class SubjectChooseResultPresenter(private val databaseInteractor: FacultyDbInteractor) : BasePresenter<SubjectChooseResultView> {
    private var view : SubjectChooseResultView ? = null

    override fun bind(view: SubjectChooseResultView) {
        this.view = view
    }

    override  fun unbind() {
        view = null
    }

    fun onFilterButtonClicked() {
        view?.dismissFilterButton()
        view?.showBottomSheet()
    }

    fun onBottomSheetDismissed() {
        view?.showFilterButton()
    }

    fun onRecycleViewScroll(dx: Int, dy: Int) {
        if (dy > 0) {
            view?.dismissFilterButton()
        } else if (dy < 0) {
            view?.showFilterButton()
        }
    }

    fun onScrollStateChanged() {
        if(view?.isFilterButtonVisible()!! == false) {
            view?.showFilterButton()
        }
    }

    fun getFaculties(subject: String, additionalSubject: String) = databaseInteractor.findFacultiesBySubjects(subject, additionalSubject)

    /* TODO this method is untestable AF */
    fun filterData() {
        /* TODO maybe move this logic to filterForm model */
        val maxPrice = if(view?.getMaxPrice() != "") Integer.parseInt(view?.getMaxPrice()) else 0
        val minSpace = if(view?.getMinSpace() != "") Integer.parseInt(view?.getMinSpace()) else 0
        val teachingLang = if(view?.getTeachingLang() != "სასწ. ენა") view?.getTeachingLang() else ""
        val location = if(view?.getLocation() != "ქალაქი") view?.getLocation() else ""

        /* checking if user filled any filter fields , I KNOW THIS IS LAME TOO */
        val isFilteringRequired = maxPrice != 0 || minSpace != 0 || teachingLang != "" || location != ""  || view?.getUniversity() != ""

        if(isFilteringRequired) {
            /* TODO change with actual values from spinner */
            val filterForm = FilterForm(teachingLang!!,
                                        location!!,
                                        view?.getUniversity()!!,
                                        maxPrice,
                                        minSpace)

            view?.resetRecyclerViewData()
            view?.filterRecyclerViewData(filterForm)
        }
    }
}