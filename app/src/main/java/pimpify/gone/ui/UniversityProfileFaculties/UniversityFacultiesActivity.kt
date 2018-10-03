package pimpify.gone.ui.UniversityProfileFaculties

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.support.v7.widget.LinearLayoutManager
import android.support.v7.widget.Toolbar
import android.view.MenuItem
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_university_faculties.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyAdapterPresenter
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyListAdapter
import pimpify.gone.shared.mappers.Mapper
import pimpify.gone.shared.utils.ViewUtils
import pimpify.gone.ui.Base.BaseActivity

/**
 * Created by desire-rawr on 12/4/17.
 */
class UniversityFacultiesActivity : BaseActivity(), UniversityFacultiesView {

    private lateinit var presenter: UniversityFacultiesPresenter

    private val universityName: String by lazy {
        intent.extras.getString(EXTRA_UNIVERSITY_NAME)
    }

    private val universityId: String by lazy {
        intent.extras.getString(EXTRA_UNIVERSITY_INDEX)
    }

    private val color: Int by lazy {
        intent.extras.getInt(EXTRA_BACKGROUND_COLOR)
    }

    companion object {
        private const val EXTRA_UNIVERSITY_NAME = "UNIVERSITY_ID"
        private const val EXTRA_UNIVERSITY_INDEX = "UNIVERSITY_INDEX"
        private const val EXTRA_BACKGROUND_COLOR = "UNIVERSITY_MAIN_COLOR"

        fun getStartIntent(activity: Activity, university: String, index: String, color: Int): Intent
                = Intent(activity, UniversityFacultiesActivity::class.java)
                        .putExtra(EXTRA_UNIVERSITY_NAME, university)
                        .putExtra(EXTRA_UNIVERSITY_INDEX, index)
                        .putExtra(EXTRA_BACKGROUND_COLOR, color)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_university_faculties)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        setupPresenter()

        presenter.getUniversityFaculties(universityName)

        // sorry mvp

        cardview_uni_panel.setBackgroundColor(color)
        text_university.text = "${universityName}-ის ყველა ფაკულტეტი"
        ViewUtils.setImageWithGlide(this, Mapper.getLogo(universityId), image_university_logo)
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