package pimpify.gone.shared.Adapters.FacultyAdapter

import io.realm.RealmResults
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.FilterForm

/**
 * Created by zoolander on 10/12/17.
 */
interface FacultyAdapterView {

    fun filterData(filterForm: FilterForm)

    fun getCurrentData(): ArrayList<Faculty>

    fun resetData(data: RealmResults<Faculty>)

}