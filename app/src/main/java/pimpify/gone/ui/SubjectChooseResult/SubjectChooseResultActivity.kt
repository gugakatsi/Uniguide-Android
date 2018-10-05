package pimpify.gone.ui.SubjectChooseResult

import android.animation.Animator
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Parcelable
import android.support.design.widget.BottomSheetBehavior
import android.support.design.widget.CoordinatorLayout
import android.support.v7.widget.RecyclerView
import android.view.View
import android.view.animation.AnimationUtils
import android.view.animation.LinearInterpolator
import android.widget.ArrayAdapter
import android.widget.SeekBar
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_subject_choose_result.*
import kotlinx.android.synthetic.main.item_list.*
import kotlinx.android.synthetic.main.layout_filter_sheet.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.FilterForm
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyAdapterPresenter
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyListAdapter
import pimpify.gone.shared.Adapters.SpinnerAdapter
import pimpify.gone.shared.utils.ViewUtils
import pimpify.gone.ui.Base.BaseActivity
import android.widget.Toast


class SubjectChooseResultActivity : BaseActivity(),SubjectChooseResultView {

    private lateinit var presenter: SubjectChooseResultPresenter

    /* vars to store extracted data from bundle */
    private lateinit var subject: String
    private lateinit var additionalSubject: String
    private lateinit var foreignSubject: String

    /*
       having instance of recyclerview componenets ,
       adapter - for getting current data ,
       ArrayList for persisting during orientation change etc.
       listState - cuz i cuz
    */
    private lateinit var facultyListAdapter: FacultyListAdapter
    private var facultiesData: ArrayList<Faculty> ? = null
    /* storing first data ever got from database , for future filtering perfomance */
    private var facultiesOriginalData: ArrayList<Faculty> ? = null
    /* var to save state of recyclerview ( scroll position ) */
    private var listState: Parcelable ? = null

    companion object {
        /* Key-s for saving data while configure changes */
        private val LIST_STATE_KEY = "LIST_STATE_KEY"
        private val LIST_DATA_KEY = "LIST_DATA_KEY"
        private val LIST_ORIGINAL_DATA_KEY = "LIST_ORIGINAL_DATA_KEY"

        /* Keys for bundle data */
        private const val EXTRA_SUBJECT = "Subject"
        private const val EXTRA_ADDITIONAL_SUBJECT = "additional_Subject"
        private const val EXTRA_FOREIGN_SUBJECT = "foreign_subject"

        /**
            @param subject - მეოთხე სავალდებულო საგანი
            @param additionalSubject - მეხუთე საგანი , არასავალდებულო
        */
        fun getStartIntent(context: Context, subject: String, additionalSubject: String, foreign: String): Intent
                = Intent(context, SubjectChooseResultActivity::class.java)
                    .putExtra(EXTRA_SUBJECT, subject)
                    .putExtra(EXTRA_ADDITIONAL_SUBJECT, additionalSubject)
                    .putExtra(EXTRA_FOREIGN_SUBJECT, foreign)
    }

    /*
        Boilerplate to save state of recyclerview alongside with data in case of android config changes
        მაგ: ორიენტაციის ცვლილების დროს თავიდან არ წამოიღოს ბაზიდან დატა და ასევე შეინარჩუნოს სკროლ პოზიცია
     */

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        listState = recyclerview_faculties.layoutManager?.onSaveInstanceState()
        outState.putParcelable(LIST_STATE_KEY, listState)
        outState.putParcelableArrayList(LIST_DATA_KEY, facultyListAdapter.getCurrentData())
        //outState.putParcelableArrayList(LIST_ORIGINAL_DATA_KEY, facultiesOriginalData)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle?) {
        super.onRestoreInstanceState(savedInstanceState)
        listState = savedInstanceState?.getParcelable(LIST_STATE_KEY)
        facultiesData = savedInstanceState?.getParcelableArrayList(LIST_DATA_KEY)
        //facultiesOriginalData = savedInstanceState?.getParcelableArrayList(LIST_ORIGINAL_DATA_KEY)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_subject_choose_result)
        supportActionBar?.setCustomTitle()
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        getSubjects()
        setupPresenter()
        setupFilterView()
        setupRecyclerView(savedInstanceState)

        button_filter.setOnClickListener {
            presenter.onFilterButtonClicked()
        }

        button_activate_filter.setOnClickListener {
            presenter.filterData()
            dismissBottomSheet() // TODO
        }

        button_clear_filter.setOnClickListener {
            presenter.onClearButtonClicked()
        }

        /* change fab visibility on scroll */
        recyclerview_faculties.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                presenter.onRecycleViewScroll(dx, dy, isFilterButtonVisible(), isBottomSheetVisible())
            }

            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView!!, newState)

                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    presenter.onScrollStateChanged(isFilterButtonVisible(), isBottomSheetVisible())
                }
            }
        })


        /* Listening to bottom Sheet events ( filter sheet ) */
        BottomSheetBehavior.from(bottom_sheet).setBottomSheetCallback(object : BottomSheetBehavior.BottomSheetCallback() {
            override fun onStateChanged(bottomSheet: View, newState: Int) {
                when(newState) {
                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        presenter.onBottomSheetDismissed()
                    }
                }
            }
            override fun onSlide(bottomSheet: View, slideOffset: Float) {}
        })

        /* Listening to Seekbar events for price and slot range */
        seekbar_price.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(
                    seekBar: SeekBar,
                    progress: Int,
                    fromUser: Boolean
            ) {
                text_price_filter.text = "\u20BE $progress"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar) {}

            override fun onStopTrackingTouch(seekBar: SeekBar) {}
        })

        seekbar_space.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(
                    seekBar: SeekBar,
                    progress: Int,
                    fromUser: Boolean
            ) {
                text_space_filter.text = "$progress"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar) {}

            override fun onStopTrackingTouch(seekBar: SeekBar) {}
        })
    }

    override fun onResume() {
        super.onResume()
        if (listState != null) {
            recyclerview_faculties.layoutManager?.onRestoreInstanceState(listState)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = SubjectChooseResultPresenter(FacultyDbInteractorImpl())
        presenter.bind(this)
    }

    /* gets bundle data from another activity ( subject ,additionalSubject ) */
    override fun getSubjects() {
        val bundle = intent.extras
        if (bundle.getString(EXTRA_SUBJECT) != null) {
            subject = bundle.getString(EXTRA_SUBJECT)
            additionalSubject = bundle.getString(EXTRA_ADDITIONAL_SUBJECT)
            foreignSubject = bundle.getString(EXTRA_FOREIGN_SUBJECT)
        }
    }

    override fun showBottomSheet() {
        BottomSheetBehavior.from(bottom_sheet).state = BottomSheetBehavior.STATE_EXPANDED
    }

    override fun showFilterButton() {
        button_filter.animate()
                .translationY(0F)
                .setInterpolator(LinearInterpolator())
                .setListener(object : Animator.AnimatorListener {
                    override fun onAnimationStart(animation: Animator?) {
                        button_filter.show()
                    }
                    override fun onAnimationRepeat(animation: Animator?) {}
                    override fun onAnimationCancel(animation: Animator?) {}
                    override fun onAnimationEnd(animation: Animator?) {}
                })
                .start()
    }

    override fun dismissFilterButton() {
        val layoutParams = button_filter.layoutParams as CoordinatorLayout.LayoutParams
        val bottomMargin = layoutParams.bottomMargin

        button_filter.animate()
                .translationY((button_filter.height + bottomMargin).toFloat())
                .setInterpolator(LinearInterpolator())
                .setListener(object : Animator.AnimatorListener {
                    override fun onAnimationStart(animation: Animator?) {}
                    override fun onAnimationRepeat(animation: Animator?) {}
                    override fun onAnimationCancel(animation: Animator?) {}
                    override fun onAnimationEnd(animation: Animator?) {
                        button_filter.hide()
                    }
                })
                .start()
    }

    override fun isFilterButtonVisible() = button_filter.visibility == View.VISIBLE

    override fun isBottomSheetVisible()
            = BottomSheetBehavior.from(bottom_sheet).state == BottomSheetBehavior.STATE_EXPANDED

    override fun dismissBottomSheet() {
        BottomSheetBehavior.from(bottom_sheet).state = BottomSheetBehavior.STATE_COLLAPSED
    }

    override fun animateRecyclerview() {
        val controller = AnimationUtils.loadLayoutAnimation(recyclerview_faculties.context,
                R.anim.layout_animation_fall_down)
        recyclerview_faculties.layoutAnimation = controller
        recyclerview_faculties.scheduleLayoutAnimation()
    }

    /*
        TODO probably move filter as a indepedent module ,
        Filter module methods etc
    */
    override fun filterRecyclerViewData(filterForm: FilterForm) = facultyListAdapter.filterData(filterForm)

    /* presente rhandles converting RealmResults to arrayList itselft , UGLY AF */
    override fun resetRecyclerViewData()
            = facultyListAdapter.resetData(facultiesOriginalData!!)

    override fun resetFilterFields() {
        //textview_price.setText("")
        //textview_space.setText("")
        //textview_university.setText("")
        textview_university.setText("")
        seekbar_price.progress = 0
        seekbar_space.progress = 0
        spinner_location.setSelection(0)
        spinner_teaching_lang.setSelection(0)
        Toast.makeText(this@SubjectChooseResultActivity, "ფილტრი გაუქმებულია", Toast.LENGTH_SHORT).show()
    }

    /* Getters for filter bottom sheet values */
    override fun getTeachingLang() = spinner_teaching_lang?.selectedItem.toString()

    override fun getLocation() = spinner_location?.selectedItem.toString()

    override fun getUniversity() = textview_university.text.toString()

    override fun getMaxPrice() = seekbar_price.progress.toString()

    override fun getMinSpace()= seekbar_space.progress.toString()

    /* settings up filter BottomSheet view , populating */
    private fun setupFilterView() {
        val universityAdapter = ArrayAdapter<String>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                resources.getStringArray(R.array.list_universities)
        )
        val teachingLangAdapter = SpinnerAdapter(
                this, R.layout.item_spinner,
                R.array.list_teachingLang,
                "tbc"
        )
        val locationAdapter = SpinnerAdapter(
                this,
                R.layout.item_spinner,
                R.array.list_ciites,
                "tbc"
        )

        textview_university.setAdapter(universityAdapter)
        spinner_location.adapter = locationAdapter
        spinner_teaching_lang.adapter = teachingLangAdapter
    }

    private fun setupRecyclerView(savedInstanceState: Bundle?) {
        /* TODO guga amas shexede xval*/
        facultiesData = when(savedInstanceState) {
            null -> {
                presenter.getFaculties(
                    subject,
                    additionalSubject,
                    foreignSubject
                ).filter { true } as ArrayList<Faculty>
            }
            else -> savedInstanceState.getParcelableArrayList(LIST_DATA_KEY)
        }

        facultiesOriginalData = presenter.getFaculties(
                                        subject,
                                        additionalSubject,
                                        foreignSubject
                                ).filter { true } as ArrayList<Faculty>

        facultyListAdapter = FacultyListAdapter(
                this,
                checkTabletOrPhone(),
                FacultyAdapterPresenter(facultiesData!!),
                Glide.with(this)
        )

        ViewUtils.setupRecyclerView(this, facultyListAdapter, recyclerview_faculties)
    }

    /* checks if user's device is tablet or mobile */
    private fun checkTabletOrPhone() = item_detail_container != null

}
