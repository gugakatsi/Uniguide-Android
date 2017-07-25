package pimpify.gone.ui.FacultyDetail.Fragment


import android.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.fragment_faculty_detail_.*
import kotlinx.android.synthetic.main.fragment_faculty_detail_.view.*

import pimpify.gone.R
import pimpify.gone.data.Interactors.DatabaseInteractorImpl
import pimpify.gone.ui.FacultyDetail.FacultyDetailPresenter
import pimpify.gone.ui.FacultyDetail.FacultyDetailView


/**
 * slam shot
 */
class FacultyDetail_Fragment : Fragment(),FacultyDetailView {

    private lateinit var presenter: FacultyDetailPresenter

    /* tracking current faculty's id */
    private lateinit var facultyId: String

    /* */
    companion object {
        private val ARGUMENT_ID = "ID"

        fun newInstance(id: String): Fragment {
            val facultyDetail_Fragment = FacultyDetail_Fragment()
            val args = Bundle()
            args.putString(ARGUMENT_ID, id)
            facultyDetail_Fragment.arguments = args

            return facultyDetail_Fragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_faculty_detail_, container, false)

        /* TODO move this to activity */
        view.toolbar.setNavigationOnClickListener {  activity.onBackPressed() }

        setupPresenter()
        getBundleData()
//        setupRecyclerView()

//        presenter.checkFavoriteButton(facultyId)
        displayFacultyInfo(view)

        return view
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = FacultyDetailPresenter(DatabaseInteractorImpl())
        presenter.bind(this)
    }

    override fun displayFacultyInfo(view: View) {
        /* TODO just tested , it will not be local here */
        view.info_faculty.setSubTitle(presenter.getFacultyDetails(facultyId).Fakulteti)
    }

    override fun getBundleData() {
        facultyId = arguments.getString(ARGUMENT_ID)
    }

    override fun setupRecyclerView() {
        TODO("not implemented")
    }

    override fun addToFavorites() = presenter.addOrRemoveFromFavorites(facultyId)

    override fun setAddButton() = button_add_to_favorite.setImageResource(R.drawable.ic_add_circle)

    override fun setRemoveButton() = button_add_to_favorite.setImageResource(R.drawable.ic_delete_cross)
}
