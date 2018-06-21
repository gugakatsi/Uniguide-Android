package pimpify.gone.ui.ComparePoints


import android.app.Fragment
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.v7.widget.LinearLayoutManager
import android.view.MenuItem
import kotlinx.android.synthetic.main.activity_compare_points.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.remote.FirebaseInteractorImpl
import pimpify.gone.data.Models.Score.Score
import pimpify.gone.shared.Adapters.ScoreAdapter.ScoreAdapterPresenter
import pimpify.gone.shared.Adapters.ScoreAdapter.ScoreListAdapter
import pimpify.gone.shared.utils.Network
import pimpify.gone.shared.utils.dialogFactory
import pimpify.gone.ui.Base.BaseActivity


/**
 * A simple [Fragment] subclass.
 */
class ComparePointsActivity : BaseActivity(R.id.container),ComparePointsView {

    private lateinit var presenter: ComparePointsPresenter

    private lateinit var progressDialog: ProgressDialog

    private val facultyId: String by lazy {
        intent.extras.getString(EXTRA_ID)
    }

    companion object {
        private const val EXTRA_ID = "id"

        fun getStartIntent(context: Context, id: String): Intent
                = Intent(context, ComparePointsActivity::class.java)
                        .putExtra(EXTRA_ID, id)

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_compare_points)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        setupPresenter()

        presenter.fetchScores(facultyId, isNetwork())
    }

    override fun onOptionsItemSelected(item: MenuItem?): Boolean {
        if(item?.itemId == android.R.id.home) finish()
        return super.onOptionsItemSelected(item)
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

    override fun isNetwork() = Network.isNetworkConnection(this)

    /* TODO */
    override fun showError(error: String) {
        dialogFactory.confirmationDialog(this,error)
                .positiveText("კიდევ სცადეთ")
                .negativeText("გამოსვლა")
                .onPositive { _,_ -> presenter.fetchScores(facultyId, isNetwork())  }
                .onNegative { _,_ -> finish()  }
                .show()
    }

    override fun showEmptyError() {
        dialogFactory.errorDialog(this,"ქულები ამ ფაკულტეტისთვის არ არის ბაზაში")
                     .onAny{_,_-> finish() }
                     .show()
    }

    override fun showProgressDialog(title: String) {
        progressDialog = ProgressDialog(this)
        progressDialog.setMessage(title)
        progressDialog.show()
    }

    override fun dismissProgressDialog() = progressDialog.dismiss()

}
