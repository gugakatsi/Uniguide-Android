package pimpify.gone.ui.FacultyDetail

import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface FacultyDetailView : BaseView {

    fun setupExpandableListView()

    fun setupRecyclerView()

    fun addToFavorites()

    fun checkFavoriteButton()
}