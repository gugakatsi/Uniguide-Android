package pimpify.gone.shared.Adapters.FacultyAdapter

import io.realm.RealmResults
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.FilterForm
import pimpify.gone.shared.mappers.Mapper
import java.util.logging.Filter

/**
 * Created by zoolander on 10/10/17.
 */
class FacultyAdapterPresenter(private val faculties: ArrayList<Faculty>) {
    /* TODO this is fucked up :D */
    private lateinit var view: FacultyAdapterHolderView
    private lateinit var currentFaculty: Faculty

    fun bind(view: FacultyAdapterHolderView) {
        this.view = view
    }

    fun onBindViewHolder(position: Int) {
        currentFaculty = faculties[position]
        view.setFacultyName(currentFaculty.Fakulteti)
        view.setUniversityName(currentFaculty.Universiteti)
        view.setUniversityImage(Mapper.getBackgroundImage(currentFaculty.id()))
        //view.setUniversityLogo(Mapper.getLogo())
    }

    fun getFacultiesRowCount() = faculties.size

    fun getCurrentData() = faculties

    fun resetData(data: RealmResults<Faculty>) {
        faculties.clear()
        faculties.addAll(data.filter { it.Akreditebuli })
        view.notifyDataUpdate()
    }


    fun filterResults(filterForm: FilterForm) {
        /*
            Sometimes wish i never been at all , ღმერთმაც მაპატიოს
         */
        val filteredData = faculties.filter {
            if(filterForm.teachingLang == "")
                true
            else
                it.Swavlebis_ena == filterForm.teachingLang
        }.filter {
            if(filterForm.location == "")
                true
            else
                true
        }.filter {
            if(filterForm.university == "")
                true
            else
                it.Universiteti.contains(filterForm.university)
        }.filter {
            if(filterForm.maxPrice == 0)
                true
            else
                it.Gadasaxadi < filterForm.maxPrice
        }.filter {
            it.Adgilebi > filterForm.minSpace
        }

        faculties.clear()
        faculties.addAll(filteredData)
        view.notifyDataUpdate()
    }

    fun onFacultyCardClick(isTwoPane: Boolean) = when(isTwoPane) {
        true -> view.addFacultyFragment(currentFaculty.Programa)
        false -> view.launchFacultyDetailActivity(currentFaculty.Programa)
    }

    fun onFavoriteButtonClick() {

    }
}