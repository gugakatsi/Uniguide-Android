package pimpify.gone.ui.SubjectChooseResult

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import kotlinx.android.synthetic.main.item_list.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.DatabaseInteractorImpl
import pimpify.gone.shared.Adapters.FacultyListAdapter
import pimpify.gone.shared.utils.viewUtils
import pimpify.gone.ui.BaseView

class SubjectChooseResult : AppCompatActivity(),SubjectChooseResultView {

    private lateinit var presenter: SubjectChooseResultPresenter

    private lateinit var subject: String
    private lateinit var additionalSubject: String

    private val SUBJECT = "Subject"
    private val EXTRA_SUBJECT = "additional_Subject"


    fun getStartIntent(context: Context,subject: String,additionalSubject: String): Intent {
        return Intent(context,this::class.java)
                .putExtra(SUBJECT,subject)
                .putExtra(EXTRA_SUBJECT,additionalSubject)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_subject_choose_result)

        getSubjects()
        setupPresenter()
        setupRecyclerView()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    fun setupPresenter() {
        val databaseInteractor = DatabaseInteractorImpl()
        presenter = SubjectChooseResultPresenter(databaseInteractor)
        presenter.bind(this)
    }

    fun setupRecyclerView() {
        val adapter = FacultyListAdapter(this,presenter.getFaculties(subject,additionalSubject),checkTabletOrPhone())
        viewUtils.setupRecyclerView(this,adapter,recyclerview_faculties)
        runOnUiThread { adapter.notifyDataSetChanged() }
    }

    fun checkTabletOrPhone(): Boolean = item_detail_container != null

    override fun getSubjects() {
        val bundle = intent.extras
        subject = bundle.getString(SUBJECT)
        additionalSubject = bundle.getString(EXTRA_SUBJECT)
    }

    override fun startDetailActivity() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun startFilterActivity() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}
