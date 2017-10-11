package pimpify.gone.shared.Adapters.FacultyAdapter

import pimpify.gone.data.Models.Faculty.Faculty

/**
 * Created by zoolander on 10/12/17.
 */
interface FacultyAdapterView {

    fun filterData()

    fun getCurrentData(): ArrayList<Faculty>

}