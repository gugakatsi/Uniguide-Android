package pimpify.gone.ui.FacultyDetail.Fragment


import android.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.fragment_faculty_detail_.*
import kotlinx.android.synthetic.main.layout_faculty_details.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.Adapters.SubjectListAdapter
import pimpify.gone.shared.mappers.Mapper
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
    private lateinit var facultyId: String
    private lateinit var currentFaculty: Faculty

    /* determines whether fragment is launched from activity or not */
    private var launchedFromActivity: Boolean = false

    /* */
    companion object {
        private const val ARGUMENT_ID = "ID"
        private const val ARGUMENT_LAUNCHED_FROM = "LAUNCHED_FROM_ACTIVITY"

        fun newInstance(id: String,launchedFromActivity: Boolean = true): Fragment {
            val facultyDetailFragment = FacultyDetailFragment()
            facultyDetailFragment.arguments = Bundle().apply {
                putString(ARGUMENT_ID,id)
                putBoolean(ARGUMENT_LAUNCHED_FROM,launchedFromActivity)
            }
            return facultyDetailFragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View?
            = inflater.inflate(R.layout.fragment_faculty_detail_, container, false)


    override fun onViewCreated(view: View?, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        /* setting up view , presenter , also extras from bundle getBundleData() */
        setupPresenter()
        getBundleData()

        /* setup view */
        setupGridView()
        displayFacultyInfo()

        /* if it's launched from activity Toolbar should be displayed otherwise not */
        presenter.checkToolbarVisibility(launchedFromActivity)
        /* if faculty is marked as favorite shows X button else Heart button */
        presenter.checkFavoriteButton(facultyId)

        /* TODO move this to activity */
        toolbar.setNavigationOnClickListener {
            activity.onBackPressed()
        }

        button_university_profile.setOnClickListener {
            startActivity(UniversityProfileActivity.getStartIntent(activity,currentFaculty.Universiteti))
        }

        /* TODO extract to presenter */
        button_compareScores.setOnClickListener {
            startActivity(ComparePointsActivity.getStartIntent(activity,facultyId))
        }

        /* TODO */
        button_add_to_favorite.setOnClickListener {
            presenter.addOrRemoveFromFavorites(facultyId)
            presenter.checkFavoriteButton(facultyId)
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

    override fun displayFacultyInfo() {
        collapsingToolbar.title = currentFaculty.Universiteti
        image_university.setImageResource(Mapper.getBackgroundImage(currentFaculty.id()))

        info_faculty.setSubtitle(currentFaculty.Fakulteti)
        info_id.setSubtitle(currentFaculty.Programa)
        info_qualification.setSubtitle(currentFaculty.Kvalifikacia)
        info_finance.setSubtitle(if(currentFaculty.Dafinanseba) "დიახ" else "არა")
        info_teaching_lang.setSubtitle(currentFaculty.Swavlebis_ena)
        info_credits.setSubtitle(currentFaculty.Kreditebi.toString())
        info_places.setSubtitle(currentFaculty.Adgilebi.toString())
        info_price.setSubtitle(currentFaculty.Gadasaxadi.toString())
    }

    override fun getBundleData() {
        launchedFromActivity = arguments.getBoolean(ARGUMENT_LAUNCHED_FROM)
        facultyId = arguments.getString(ARGUMENT_ID)
        currentFaculty = presenter.getFaculty(facultyId)
    }

    override fun setupGridView() {
        val subjects = presenter.getFacultySubjects(facultyId)
        val adapter = SubjectListAdapter(activity,subjects,presenter.getFacultyKeys(subjects))
        gridview_subjects.adapter = adapter
    }

    override fun addToFavorites() = presenter.addOrRemoveFromFavorites(facultyId)

    override fun setAddButton() = button_add_to_favorite.setImageResource(R.drawable.ic_favorite_border)

    override fun setRemoveButton() = button_add_to_favorite.setImageResource(R.drawable.ic_delete_cross)

    override fun showToolbar() {
        toolbar.visibility = View.VISIBLE
    }

    override fun dismissToolbar() {
        toolbar.visibility = View.GONE
    }

}
