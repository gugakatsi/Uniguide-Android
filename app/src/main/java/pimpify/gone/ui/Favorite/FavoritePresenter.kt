package pimpify.gone.ui.Favorite

import pimpify.gone.data.Interactors.DatabaseInteractor
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by el on 5/7/17.
 */
class FavoritePresenter(val databaseInteractor: DatabaseInteractor) : BasePresenter<FavoriteView> {
    var view: FavoriteView ? = null

    override fun bind(view: FavoriteView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun getFavoriteFaculties() = databaseInteractor.findFavoriteFaculties()

    fun share(sizeOfBookmarks: Int) {
        if(sizeOfBookmarks != 0) view?.startShareIntent(view?.takeSnapShot()!!)
    }
}