package pimpify.gone.ui.Favorite

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.ui.Base.BasePresenter
import java.util.*

/**
 * Created by el on 5/7/17.
 */
class FavoritePresenter(val databaseInteractor: FacultyDbInteractor) : BasePresenter<FavoriteView> {
    var view: FavoriteView ? = null

    override fun bind(view: FavoriteView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    /* TODO should be boolean */
    fun getFavoriteFaculties() {
        val favoriteFaculties = getFavoriteFacultiesList()

        if (favoriteFaculties.isEmpty()) {
          view?.setNotFoundFragment()
        }

        view?.setupRecyclerView(favoriteFaculties)
    }

    fun share(sizeOfBookmarks: Int, hasPermission: Boolean): Boolean {
        if (sizeOfBookmarks == 0) {
            view?.showError("ფავორიტები ცარიელია")
            return false
        }

        if (hasPermission == false) {
            view?.requestUriPermission()
            return false
        }

        view?.startShareIntent(convertFacultiesToShareableList(view!!.getCurrentFavoritesFromAdapter()))
        return true
    }

    private fun convertFacultiesToShareableList(faculties: ArrayList<Faculty>): String {
        val list = faculties.map { "${it.Fakulteti} - ${it.Universiteti} - ${it.Programa}" }
        return list.joinToString("\n \n")
    }

    private fun getFavoriteFacultiesList()
            = databaseInteractor.findFavoriteFaculties().filter { true } as ArrayList<Faculty>
}