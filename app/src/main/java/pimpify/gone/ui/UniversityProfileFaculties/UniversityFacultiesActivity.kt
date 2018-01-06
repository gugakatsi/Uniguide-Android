package pimpify.gone.ui.UniversityProfileFaculties

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.support.v7.widget.LinearLayoutManager
import android.view.MenuItem
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_university_faculties.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyAdapterPresenter
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyListAdapter
import pimpify.gone.ui.Base.BaseActivity

/**
 * Created by desire-rawr on 12/4/17.
 */
class UniversityFacultiesActivity : BaseActivity(), UniversityFacultiesView {

    private lateinit var presenter: UniversityFacultiesPresenter

    private val universityName: String by lazy {
        intent.extras.getString(EXTRA_UNIVERSITY_NAME)
    }

    companion object {
        private const val EXTRA_UNIVERSITY_NAME = "UNIVERSITY_ID"

        fun getStartIntent(activity: Activity, university: String): Intent
                = Intent(activity, UniversityFacultiesActivity::class.java)
                        .putExtra(EXTRA_UNIVERSITY_NAME, university)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_university_faculties)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        setupPresenter()

        presenter.getUniversityFaculties(universityName)
    }

    override fun onOptionsItemSelected(item: MenuItem?): Boolean {
        if(item?.itemId == android.R.id.home) finish()
        return super.onOptionsItemSelected(item)
    }

    override fun setupPresenter() {
        presenter = UniversityFacultiesPresenter(FacultyDbInteractorImpl())
        presenter.bind(this)
    }

    override fun setupRecyclerView(faculties: ArrayList<Faculty>) {
        recyclerview_faculties.apply {
            adapter = FacultyListAdapter(this@UniversityFacultiesActivity, false,
                     FacultyAdapterPresenter(faculties), Glide.with(this),
                    false)
            layoutManager = LinearLayoutManager(context)
        }
    }
}