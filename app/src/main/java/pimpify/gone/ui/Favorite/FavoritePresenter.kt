package pimpify.gone.ui.Favorite

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.ui.Base.BasePresenter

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
        val favoriteFaculties = databaseInteractor.findFavoriteFaculties()
                                                  .filter { it.Akreditebuli } as ArrayList<Faculty>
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
            if (view?.shouldShowExplanation()!! == false) {
                view?.requestUriPermission()
                println("REQUESTING PERMISSION")
            }
            return false
        }

        view?.startShareIntent(view?.takeSnapShot()!!)
        return true
    }
}