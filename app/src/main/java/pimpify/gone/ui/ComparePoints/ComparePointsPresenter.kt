package pimpify.gone.ui.ComparePoints

import pimpify.gone.data.Interactors.FirebaseInteractor
import pimpify.gone.ui.Base.BasePresenter

/**
 * Created by el on 5/7/17.
 */
class ComparePointsPresenter(val firebaseInteractor: FirebaseInteractor) : BasePresenter<ComparePointsView> {

    private var view: ComparePointsView? = null

    override fun bind(view: ComparePointsView) {
        this.view = view
    }

    override fun unbind() {
        view = null
    }

    fun fetchScores(id: String) {
        val data = firebaseInteractor.fetchScoresById(id)
        if(data != null) {
            view?.setupRecyclerView()
        } else {
            view?.showError()
        }
    }

}