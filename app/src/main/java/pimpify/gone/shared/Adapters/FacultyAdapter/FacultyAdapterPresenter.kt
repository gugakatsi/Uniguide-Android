package pimpify.gone.shared.Adapters.FacultyAdapter

import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.mappers.Mapper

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

    fun filterResults() {
        val filteredData = faculties.filter { it.Adgilebi < 20 }
        faculties.clear()
        faculties.addAll(filteredData)
        view.notifyDataUpdate()
    }

    fun getFacultiesRowCount() = faculties.size

    fun getCurrentData() = faculties

    fun onFacultyCardClick(isTwoPane: Boolean) = when(isTwoPane) {
        true -> view.addFacultyFragment(currentFaculty.Programa)
        false -> view.launchFacultyDetailActivity(currentFaculty.Programa)
    }

    fun onFavoriteButtonClick() {

    }
}