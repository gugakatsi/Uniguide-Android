package pimpify.gone.ui.SubjectChooseResult

import io.realm.RealmResults
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Models.Faculty.Faculty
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

    fun onClearButtonClicked() {
        view?.resetFilterFields()
        view?.resetRecyclerViewData()
    }

    fun onBottomSheetDismissed() {
        view?.showFilterButton()
    }

    fun onRecycleViewScroll(dx: Int, dy: Int, isFilterButtonVisible: Boolean, isBottomSheetVisible: Boolean) {
        if (dy > 0 && isFilterButtonVisible) {
            view?.dismissFilterButton()
        } else if (dy < 0 && isBottomSheetVisible == false && isFilterButtonVisible == false) {
            view?.showFilterButton()
        }
    }

    fun onScrollStateChanged(isFilterButtonVisible: Boolean, isBottomSheetVisible: Boolean) {
        if (isFilterButtonVisible == false && isBottomSheetVisible == false) {
            view?.showFilterButton()
        }
    }

    fun getFaculties(subject: String, additionalSubject: String, foreignSubject: String): RealmResults<Faculty> {
        if (foreignSubject != "აირჩიე უცხო ენა") {
            return databaseInteractor.findFacultiesBySubjects(subject, additionalSubject, foreignSubject)
        }

        return databaseInteractor.findFacultiesBySubjects(subject, additionalSubject)
    }

    /* TODO this method is untestable AF */
    fun filterData() {
        /* TODO maybe move this logic to filterForm model */
        val maxPrice = if (view?.getMaxPrice() != "") Integer.parseInt(view?.getMaxPrice()) else 0
        val minSpace = if (view?.getMinSpace() != "") Integer.parseInt(view?.getMinSpace()) else 0
        val teachingLang = if (view?.getTeachingLang() != "სასწ. ენა") view?.getTeachingLang() else ""
        val location = if (view?.getLocation() != "ქალაქი") view?.getLocation() else ""

        /* checking if user filled any filter fields , I KNOW THIS IS LAME TOO */
        val isFilteringRequired = maxPrice != 0 || minSpace != 0 || teachingLang != "" || location != ""  || view?.getUniversity() != ""

        if (isFilteringRequired) {
            val filterForm = FilterForm(teachingLang!!,
                                        location!!,
                                        view?.getUniversity()!!,
                                        maxPrice,
                                        minSpace)

            view?.resetRecyclerViewData()
            view?.animateRecyclerview()
            view?.filterRecyclerViewData(filterForm)
        }
    }
}