package pimpify.gone.ui.SubjectChooseResult

import pimpify.gone.data.Models.FilterForm
import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface SubjectChooseResultView : BaseView {

    fun getSubjects()

    fun filterRecyclerViewData(filterForm: FilterForm)

    fun resetRecyclerViewData()

    fun animateRecyclerview()

    fun showFilterButton()

    fun dismissFilterButton()

    fun dismissBottomSheet()

    fun isFilterButtonVisible(): Boolean

    fun isBottomSheetVisible(): Boolean

    fun showBottomSheet()

    fun resetFilterFields()

    fun getTeachingLang(): String

    fun getLocation(): String

    fun getUniversity(): String

    fun getMaxPrice(): String

    fun getMinSpace(): String

}