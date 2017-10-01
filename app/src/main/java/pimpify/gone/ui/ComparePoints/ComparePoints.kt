package pimpify.gone.ui.ComparePoints


import android.app.Fragment
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.v7.widget.LinearLayoutManager
import android.util.Log
import kotlinx.android.synthetic.main.activity_compare_points.*

import pimpify.gone.R
import pimpify.gone.data.Interactors.FirebaseInteractorImpl
import pimpify.gone.data.Models.Score.Score
import pimpify.gone.shared.Adapters.ScoreAdapter.ScoreAdapterPresenter
import pimpify.gone.shared.Adapters.ScoreAdapter.ScoreListAdapter
import pimpify.gone.ui.Base.BaseActivity


/**
 * A simple [Fragment] subclass.
 */
class ComparePoints : BaseActivity(R.id.container),ComparePointsView {

    private lateinit var presenter: ComparePointsPresenter

    companion object {
        private const val EXTRA_ID = "id"

        fun getStartIntent(context: Context,id: String): Intent
                = Intent(context,ComparePoints::class.java).putExtra(EXTRA_ID,id)

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_compare_points)

        setupPresenter()
        presenter.fetchScores(intent.getStringExtra(EXTRA_ID))
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = ComparePointsPresenter(FirebaseInteractorImpl())
        presenter.bind(this)
    }

    override fun setupRecyclerView(scores: ArrayList<Score>) {
        val listAdapter = ScoreListAdapter(this, ScoreAdapterPresenter(scores))

        recyclerview_scores.apply {
            adapter = listAdapter
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
        }

        runOnUiThread {
            listAdapter.notifyDataSetChanged()
        }

    }

    override fun showError(error: String) { Log.d("Error during fetching",error) }

    override fun showEmptyError()  = TODO()

}
