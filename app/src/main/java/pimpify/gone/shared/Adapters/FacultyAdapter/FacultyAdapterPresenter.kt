package pimpify.gone.shared.Adapters.FacultyAdapter

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.FilterForm
import pimpify.gone.shared.mappers.Mapper

/**
 * Created by zoolander on 10/10/17.
 */
class FacultyAdapterPresenter(private val faculties: ArrayList<Faculty>, private val isFavoriteFragment: Boolean = false) {

    private lateinit var view: FacultyAdapterHolderView
    private lateinit var currentFaculty: Faculty

    //TODO SINS
    private val databaseInteractor: FacultyDbInteractorImpl by lazy {
        FacultyDbInteractorImpl()
    }

    fun bind(view: FacultyAdapterHolderView) {
        this.view = view
    }

    fun onBindViewHolder(position: Int) {
        currentFaculty = faculties[position]

        configureLikeButton(position)

        view.setFacultyName(currentFaculty.Fakulteti)
        view.setUniversityName(currentFaculty.Universiteti)
        view.setUniversityLogo(Mapper.getLogo(currentFaculty.id()))
        view.setUniversityImage(Mapper.getBackgroundImage(currentFaculty.id()))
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
        true -> view.addFacultyFragment(faculties[position])
        false -> view.launchFacultyDetailActivity(faculties[position])
    }

    fun onScoreButtonClicked(position: Int) {
        view.launchScoreActivity(faculties[position].Programa)
    }

    fun onFavoriteButtonClicked(position: Int) {
        val currentFacultyId = faculties[position].Programa
        when(databaseInteractor.isFavorite(currentFacultyId)) {
            true -> {
                databaseInteractor.removeFromFavorite(currentFacultyId)
                if (isFavoriteFragment) {
                    faculties.removeAt(position)
                    view.notifyItemDeletion(position, faculties.size)
                }
            }
            false -> databaseInteractor.addToFavorite(currentFacultyId)
        }
    }

    // TODO cache probably
    private fun configureLikeButton(position: Int) {
        val currentFacultyId = faculties[position].Programa
        if (databaseInteractor.isFavorite(currentFacultyId)) {
            view.setFavoriteIcon()
        } else {
            view.setRemoveFavoriteIcon()
        }
    }

    fun onShareButtonClicked(position: Int) = view.shareFacultyId(faculties[position].Programa)

}