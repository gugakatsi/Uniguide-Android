package pimpify.gone.ui.FacultyDetail

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.view.MenuItem
import pimpify.gone.R
import pimpify.gone.data.Interactors.DatabaseInteractorImpl

class FacultyDetail : AppCompatActivity(),FacultyDetailView {

    private lateinit var presenter: FacultyDetailPresenter

    private val EXTRA_ID = "ID"

    fun getStartIntent(context: Context,id: String): Intent {
        return Intent(context,this::class.java)
                .putExtra(EXTRA_ID,id)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_faculty_detail)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupPresenter()
        setupExpandableListView()
        setupRecyclerView()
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
        val databaseInteractor = DatabaseInteractorImpl()
        presenter = FacultyDetailPresenter(databaseInteractor)
        presenter.bind(this)
    }

    override fun setupExpandableListView() {

    }

    override fun setupRecyclerView() {

    }

    override fun addToFavorites() {

    }

    override fun checkFavoriteButton() {

    }
}
