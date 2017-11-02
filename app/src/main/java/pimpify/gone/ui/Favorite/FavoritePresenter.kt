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


    /* nested if-s in action */
    fun share(sizeOfBookmarks: Int) {
        if(sizeOfBookmarks != 0) {
            if(view?.isUriPermission()!!) {
                view?.startShareIntent(view?.takeSnapShot()!!)
            } else {
                if(view?.shouldShowExplanation()!!) {
                    System.out.println("EXPLAIN IT")
                } else {
                    view?.requestUriPermission()
                }
            }
        }
    }
}