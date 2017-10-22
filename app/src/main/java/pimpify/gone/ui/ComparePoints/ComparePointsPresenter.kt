package pimpify.gone.ui.ComparePoints

import pimpify.gone.data.Interactors.remote.FirebaseInteractor
import pimpify.gone.data.Models.Score.Score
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

    fun checkNetworkConnection(): Boolean {
        if(view?.isNetwork()!!) return true
        view?.showError("ინტერნეტთან კავშირი არ არის")
        return false
    }

    fun fetchScores(id: String) {
        view?.showProgressDialog("იტვირთება ქულები...")
        firebaseInteractor.fetchScoresById(
                id,
                { data ->
                    view?.dismissProgressDialog()
                    val scores = data.children.map { it.getValue<Score>(Score::class.java) }
                    if(scores.isEmpty()) view?.showEmptyError()
                    view?.setupRecyclerView(scores as ArrayList<Score>)
                },
                { error ->
                    view?.dismissProgressDialog()
                    view?.showError(error.message)
                }
        )
    }

}