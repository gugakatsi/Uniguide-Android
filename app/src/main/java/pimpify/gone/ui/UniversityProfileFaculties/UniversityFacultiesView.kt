package pimpify.gone.ui.UniversityProfileFaculties

import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.ui.Base.BaseView

/**
 * Created by desire-rawr on 12/4/17.
 */
interface UniversityFacultiesView : BaseView {

    fun setupRecyclerView(faculties: ArrayList<Faculty>)

}