package pimpify.gone.ui.SubjectChooseResult

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.view.MotionEvent
import android.view.View
import kotlinx.android.synthetic.main.activity_subject_choose_result.*
import kotlinx.android.synthetic.main.item_list.*
import kotlinx.android.synthetic.main.layout_filter_sheet.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.DatabaseInteractorImpl
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyListAdapter
import pimpify.gone.shared.utils.toolbarUtils
import pimpify.gone.shared.utils.viewUtils
import pimpify.gone.ui.Filter.Filter
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper
import android.annotation.SuppressLint
import android.support.v4.view.ViewCompat.animate
import android.view.View.OnFocusChangeListener
import android.support.v4.view.ViewCompat.animate
import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.support.v4.view.ViewCompat.animate
import android.R.attr.translationY









class SubjectChooseResult : AppCompatActivity(),SubjectChooseResultView {

    private lateinit var presenter: SubjectChooseResultPresenter

    private lateinit var bundle_subject: String
    private lateinit var bundle_additionalSubject: String

    /* for detecting touch events*/
    private var y1: Float = 0f
    private var y2: Float = 0f
    /* */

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


        sheet_filter.y = (sheet_filter.height.toFloat()*(-1))

        button_filter.setOnClickListener {
            showFilterSheet()
        }

        sheet_filter.setOnTouchListener { _ , event ->
            when(event.action) {
                MotionEvent.ACTION_DOWN -> y1 = event.y
                MotionEvent.ACTION_UP -> {
                    y2 = event.y
                    if(y1 < y2) dismissFilterSheet()
                }
            }
            false
        }
    }

    /* TEST */
    private fun showFilterSheet() {
        println("POSITION ${sheet_filter.y}")
        sheet_filter.visibility = View.VISIBLE
    }

    private fun dismissFilterSheet() {
        sheet_filter.alpha = 0.0f
        sheet_filter.animate()
                .translationY(sheet_filter.height.toFloat())
                .alpha(1.0f)
                .setDuration(1000)
                .setListener(object : AnimatorListenerAdapter() {
                        override fun onAnimationEnd(animation: Animator) {
                            super.onAnimationEnd(animation)
                            sheet_filter.visibility = View.GONE
                        }
                    })

        println("Y NOW : ${sheet_filter.y}")
    }
    /* */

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

    private fun setupRecyclerView() {
        val adapter = FacultyListAdapter(this, presenter.getFaculties(bundle_subject, bundle_additionalSubject), checkTabletOrPhone())
        viewUtils.setupRecyclerView(this,adapter,recyclerview_faculties)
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
