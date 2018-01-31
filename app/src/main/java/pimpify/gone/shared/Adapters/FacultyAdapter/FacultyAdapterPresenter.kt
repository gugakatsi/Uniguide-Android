package pimpify.gone.shared.Adapters.FacultyAdapter

import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.FilterForm
import pimpify.gone.shared.mappers.Mapper

/**
 * Created by zoolander on 10/10/17.
 */
class FacultyAdapterPresenter(private val faculties: ArrayList<Faculty>, private val isFavoriteFragment: Boolean = false) {

    private lateinit var view: FacultyAdapterHolderView
    private lateinit var currentFaculty: Faculty

    fun bind(view: FacultyAdapterHolderView) {
        this.view = view
    }

    fun onBindViewHolder(position: Int) {
        currentFaculty = faculties[position]
        view.setFacultyName(currentFaculty.Fakulteti)
        view.setUniversityName(currentFaculty.Universiteti)
        view.setUniversityLogo(Mapper.getLogo(currentFaculty.id()))

        /* Because of favorite sharing feature , we can't use glide in top 10 favorites :) */
        if (isFavoriteFragment) {
            if (position <= 10) {
                view.setUniversityImageWithoutGlide(Mapper.getBackgroundImage(currentFaculty.id()))
            }
            view.hideActionLayout()
        } else {
            view.setUniversityImage(Mapper.getBackgroundImage(currentFaculty.id()))
        }
    }

    fun getFacultiesRowCount() = faculties.size

    fun getCurrentData() = faculties

    fun resetData(data: ArrayList<Faculty>) {
        faculties.clear()
        faculties.addAll(data)
        view.notifyDataUpdate()
    }

    /*
       Sometimes wish i never been at all , ღმერთმაც მაპატიოს
    */
    fun filterResults(filterForm: FilterForm) {
        val filteredData = faculties.filter {
            if(filterForm.teachingLang == "")
                true
            else
                it.Swavlebis_ena == filterForm.teachingLang
        }.filter {
            if(filterForm.location == "")
                true
            else
                it.Adgilmdebareoba == filterForm.location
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

    fun onFacultyCardClick(position: Int, isTwoPane: Boolean) = when(isTwoPane) {
        true -> view.addFacultyFragment(faculties[position].Programa)
        false -> view.launchFacultyDetailActivity(faculties[position].Programa)
    }

}