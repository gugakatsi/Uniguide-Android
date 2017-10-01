package pimpify.gone.ui.ComparePoints

import pimpify.gone.data.Interactors.FirebaseInteractor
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

    fun fetchScores(id: String) {
        firebaseInteractor.fetchScoresById(
                id,
                { data ->
                    val scores = data.children.map { data.getValue<Score>(Score::class.java) }
                    if(scores.isEmpty()) view?.showEmptyError()
                    view?.setupRecyclerView(scores as ArrayList<Score>)
                },
                { error ->
                    view?.showError(error.message)
                }
        )
    }

}