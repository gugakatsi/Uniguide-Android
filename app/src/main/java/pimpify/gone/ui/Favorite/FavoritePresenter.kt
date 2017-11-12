package pimpify.gone.ui.Favorite

import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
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

    fun getFavoriteFaculties() = databaseInteractor.findFavoriteFaculties()

    /* TODO nested if-s in action */
    fun share(sizeOfBookmarks: Int): Boolean {
        if (sizeOfBookmarks == 0) {
            // Show SnackBar
            return false
        }

        if (view?.isUriPermission() == false) {
            if (view?.shouldShowExplanation()!! == false) {
                view?.requestUriPermission()
                share(sizeOfBookmarks)
            }
            return false
        }

        view?.startShareIntent(view?.takeSnapShot()!!)
        return true
    }
}