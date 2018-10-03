package pimpify.gone.ui.FacultyDetail.Fragment

import android.os.Bundle
import android.support.v4.app.Fragment
import android.support.v7.widget.GridLayoutManager
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.fragment_faculty_detail_.*
import kotlinx.android.synthetic.main.layout_faculty_details.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.Faculty.Subject
import pimpify.gone.shared.Adapters.SubjectAdapter.SubjectAdapterPresenter
import pimpify.gone.shared.Adapters.SubjectAdapter.SubjectListAdapter
import pimpify.gone.shared.mappers.Mapper
import pimpify.gone.shared.utils.dialogFactory
import pimpify.gone.ui.ComparePoints.ComparePointsActivity
import pimpify.gone.ui.FacultyDetail.FacultyDetailPresenter
import pimpify.gone.ui.FacultyDetail.FacultyDetailView
import pimpify.gone.ui.UniversityProfile.UniversityProfileActivity


/**
 * slam shot
 */
class FacultyDetailFragment : Fragment(),FacultyDetailView {

    private lateinit var presenter: FacultyDetailPresenter

    /* tracking current faculty's id */
    private val facultyId: Faculty by lazy {
        arguments!!.getParcelable<Faculty>(ARGUMENT_ID)
    }

    /* determines whether fragment is launched from activity or not */
    private val launchedFromActivity: Boolean by lazy {
        arguments!!.getBoolean(ARGUMENT_LAUNCHED_FROM)
    }

    /* determnies whether we should show university detail button or not*/
    private val isUniversityButtonEnabled: Boolean by lazy {
        arguments!!.getBoolean(ARGUMENT_IS_BUTTON_ENABLED)
    }

    /* */
    companion object {
        private const val ARGUMENT_ID = "ID"
        private const val ARGUMENT_LAUNCHED_FROM = "LAUNCHED_FROM_ACTIVITY"
        private const val ARGUMENT_IS_BUTTON_ENABLED = "IS_BUTTON_ENABLED"

        fun newInstance(faculty: Faculty, launchedFromActivity: Boolean = true, isButtonEnabled: Boolean = true): Fragment {
            val facultyDetailFragment = FacultyDetailFragment()
            facultyDetailFragment.arguments = Bundle().apply {
                putParcelable(ARGUMENT_ID, faculty)
                putBoolean(ARGUMENT_LAUNCHED_FROM, launchedFromActivity)
                putBoolean(ARGUMENT_IS_BUTTON_ENABLED, isButtonEnabled)
            }
            return facultyDetailFragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View?
            = inflater.inflate(R.layout.fragment_faculty_detail_, container, false)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPresenter()

        presenter.setupSubjectsView(facultyId)
        presenter.setupFacultyView(facultyId)
        /* if it's launched from activity Toolbar should be displayed otherwise not */
        presenter.checkToolbarVisibility(launchedFromActivity)
        /* if it's */
        presenter.checkUniversityButtonVisibility(isUniversityButtonEnabled)
        /* if faculty is marked as favorite shows X button else Heart button */
        presenter.checkFavoriteButton(facultyId)

        toolbar.setNavigationOnClickListener {
            activity!!.onBackPressed()
        }

        button_university_profile.setOnClickListener {
            presenter.onUniProfileClicked(facultyId)
        }

        button_compareScores.setOnClickListener {
            presenter.onCompareScoreClicked(facultyId)
        }

        button_add_to_favorite.setOnClickListener {
            presenter.addOrRemoveFromFavorites(facultyId)
        }

        btn_hint_details.setOnClickListener {
            dialogFactory.errorDialog(context!!,"")
                    .onAny{_,_->  }
                    .show()
        }

        btn_hint_priority.setOnClickListener {
            dialogFactory.errorDialog(context!!,"საგნები რომლის ჩაბარებითაც შეგიძლიათ მოხვდეთ მოცმეულ ფაკულტეტზე")
                    .onAny{_,_->  }
                    .show()
        }

        btn_hint_more_info.setOnClickListener {
            dialogFactory.errorDialog(context!!,"აქ შეგიძლიათ ნახოთ გასულ წელს აბიტურიენტების ქულები ან დამატებითი ინფო უნივერსიტეტზე")
                    .onAny{_,_->  }
                    .show()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = FacultyDetailPresenter(FacultyDbInteractorImpl())
        presenter.bind(this)
    }

    override fun displayFacultyInfo(currentFaculty: Faculty) {
        collapsingToolbar.title = currentFaculty.Universiteti
        image_university.setImageResource(Mapper.getBackgroundImage(currentFaculty.id()))

        info_faculty.setSubtitle(currentFaculty.Fakulteti)
        info_id.setSubtitle(currentFaculty.Programa)
        info_qualification.setSubtitle(currentFaculty.Kvalifikacia)
        info_finance.setSubtitle(if (currentFaculty.Dafinanseba) "დიახ" else "არა")
        info_teaching_lang.setSubtitle(currentFaculty.Swavlebis_ena)
        info_credits.setSubtitle(currentFaculty.Kreditebi.toString())
        info_places.setSubtitle(currentFaculty.Adgilebi.toString())
        info_price.setSubtitle(currentFaculty.Gadasaxadi.toString())
    }

    override fun displaySubjectsInfo(subjects: Map<String, Subject>, keys: List<String>) {
        recyclerview_subjects.apply {
            adapter = SubjectListAdapter(context!!, SubjectAdapterPresenter(subjects, keys))
            layoutManager = GridLayoutManager(context!!, 2)
        }
    }

    override fun startComparePointsActivity(facultyId: String)
            = startActivity(ComparePointsActivity.getStartIntent(context!!, facultyId))

    override fun startUniversityProfileActivity(id: String)
            = startActivity(UniversityProfileActivity.getStartIntent(context!!, id))

    override fun addToFavorites() {
        presenter.addOrRemoveFromFavorites(facultyId)
    }

    override fun setAddButton()
            = button_add_to_favorite.setImageResource(R.drawable.ic_favorite_border_white_24dp)

    override fun setRemoveButton()
            = button_add_to_favorite.setImageResource(R.drawable.ic_favorite_white_24dp)

    override fun showToolbar() {
        toolbar.visibility = View.VISIBLE
    }

    override fun dismissToolbar() {
        toolbar.visibility = View.GONE
    }

    override fun showUniversityButton() {
        button_university_profile.visibility = View.VISIBLE
    }

    override fun dismissUniversityButton() {
        view_divider.visibility = View.GONE
        button_university_profile.visibility = View.GONE
    }
}
