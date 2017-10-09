package pimpify.gone.ui.SubjectChooseResult

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import kotlinx.android.synthetic.main.activity_subject_choose_result.*
import kotlinx.android.synthetic.main.item_list.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.DatabaseInteractorImpl
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyAdapterPresenter
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyListAdapter
import pimpify.gone.shared.utils.toolbarUtils
import pimpify.gone.shared.utils.viewUtils
import pimpify.gone.ui.Filter.Filter
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper
import java.util.*
import kotlin.collections.ArrayList

class SubjectChooseResult : AppCompatActivity(),SubjectChooseResultView {

    private lateinit var presenter: SubjectChooseResultPresenter

    private lateinit var bundle_subject: String
    private lateinit var bundle_additionalSubject: String

    private lateinit var facultyListAdapter: FacultyListAdapter

    companion object {
        private const val EXTRA_SUBJECT = "Subject"
        private const val EXTRA_ADDITIONAL_SUBJECT = "additional_Subject"

        fun getStartIntent(context: Context, subject: String, additionalSubject: String): Intent = Intent(context, SubjectChooseResult::class.java)
                                                                                                        .putExtra(EXTRA_SUBJECT, subject)
                                                                                                        .putExtra(EXTRA_ADDITIONAL_SUBJECT, additionalSubject)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_subject_choose_result)
        toolbarUtils.setupToolbarTitle(this,supportActionBar!!)
        supportActionBar!!.setDisplayHomeAsUpEnabled(true)

        getSubjects()
        setupPresenter()
        setupRecyclerView()

        button_filter.setOnClickListener { facultyListAdapter.filterData() }
    }

    override fun attachBaseContext(newBase: Context?) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = SubjectChooseResultPresenter(DatabaseInteractorImpl())
        presenter.bind(this)
    }

    /* realm-s moutyan dedis muteli */
    private fun setupRecyclerView() {
        val facultiesData =
                presenter.getFaculties(bundle_subject,bundle_additionalSubject).filter { it.Akreditebuli } as ArrayList<Faculty>
        facultyListAdapter = FacultyListAdapter(this,checkTabletOrPhone(), FacultyAdapterPresenter(facultiesData))
        viewUtils.setupRecyclerView(this,facultyListAdapter,recyclerview_faculties)
    }

    private fun checkTabletOrPhone(): Boolean = item_detail_container != null

    override fun getSubjects() {
        val bundle = intent.extras
        if (bundle.getString(EXTRA_SUBJECT) != null) {
            bundle_subject = bundle.getString(EXTRA_SUBJECT)
            bundle_additionalSubject = bundle.getString(EXTRA_ADDITIONAL_SUBJECT)
        }
    }

    override fun startFilterActivity() = startActivity(Intent(this,Filter::class.java))

}
