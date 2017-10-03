package pimpify.gone.ui.FacultyDetail.Fragment


import android.app.Fragment
import android.opengl.Visibility
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.fragment_faculty_detail_.*
import kotlinx.android.synthetic.main.fragment_faculty_detail_.view.*
import kotlinx.android.synthetic.main.layout_faculty_details.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.DatabaseInteractorImpl
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.Adapters.SubjectListAdapter
import pimpify.gone.shared.mappers.Mapper
import pimpify.gone.shared.utils.viewUtils
import pimpify.gone.ui.ComparePoints.ComparePoints
import pimpify.gone.ui.FacultyDetail.FacultyDetailPresenter
import pimpify.gone.ui.FacultyDetail.FacultyDetailView


/**
 * slam shot
 */
class FacultyDetail_Fragment : Fragment(),FacultyDetailView {

    private lateinit var presenter: FacultyDetailPresenter

    /* tracking current faculty's id */
    private lateinit var facultyId: String
    private lateinit var currentFaculty: Faculty

    /* determines whether fragment is launched from activity or not */
    private var launchedFromActivity: Boolean = false

    /* */
    companion object {
        private const val ARGUMENT_ID = "ID"
        private const val ARGUMENT_LAUNCHEDFROM = "LAUCNHED_FROM_ACTIVITY"

        /* TODO can be replaced with apply */
        fun newInstance(id: String,launchedFromActivity: Boolean = true): Fragment {
            val facultyDetail_Fragment = FacultyDetail_Fragment()
            val args = Bundle()
            args.putString(ARGUMENT_ID, id)
            args.putBoolean(ARGUMENT_LAUNCHEDFROM,launchedFromActivity)
            facultyDetail_Fragment.arguments = args

            return facultyDetail_Fragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? = inflater.inflate(R.layout.fragment_faculty_detail_, container, false)


    override fun onViewCreated(view: View?, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupPresenter()
        getBundleData()

        setupGridView()
        presenter.checkFavoriteButton(facultyId)
        displayFacultyInfo()

        /* if it's launched from activity Toolbar should be displayed otherwise not */
        toolbar.visibility = if(launchedFromActivity) View.VISIBLE else View.GONE

        /* TODO move this to activity */
        toolbar.setNavigationOnClickListener {  activity.onBackPressed() }

        /* */
        button_compareScores.setOnClickListener { startActivity(ComparePoints.getStartIntent(activity,facultyId))}

        /* TODO */
        button_add_to_favorite.setOnClickListener {  presenter.addOrRemoveFromFavorites(facultyId) }
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = FacultyDetailPresenter(DatabaseInteractorImpl())
        presenter.bind(this)
    }

    override fun displayFacultyInfo() {
        collapsingToolbar.title = currentFaculty.Universiteti
        image_university.setImageResource(Mapper.getBackgroundImage(currentFaculty.id()))

        info_faculty.setSubTitle(currentFaculty.Fakulteti)
        info_id.setSubTitle(currentFaculty.Programa)
        info_qualification.setSubTitle(currentFaculty.Kvalifikacia)
        info_finance.setSubTitle(if(currentFaculty.Dafinanseba) "დიახ" else "არა")
        info_teaching_lang.setSubTitle(currentFaculty.Swavlebis_ena)
        info_credits.setSubTitle(currentFaculty.Kreditebi.toString())
        info_places.setSubTitle(currentFaculty.Adgilebi.toString())
        info_price.setSubTitle(currentFaculty.Gadasaxadi.toString())
    }

    override fun getBundleData() {
        launchedFromActivity = arguments.getBoolean(ARGUMENT_LAUNCHEDFROM)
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

}
