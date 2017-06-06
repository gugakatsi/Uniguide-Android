package pimpify.gone.ui.FacultyDetail.Fragment


import android.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import pimpify.gone.R
import pimpify.gone.ui.FacultyDetail.FacultyDetailPresenter
import pimpify.gone.ui.FacultyDetail.FacultyDetailView


/**
 * slam shot
 */
class FacultyDetail_Fragment : Fragment(),FacultyDetailView {

    private lateinit var presenter: FacultyDetailPresenter

    private val ARGUMENT_ID = "ID"

    fun newInstance(id: String): Fragment {
        val facultyDetail_Fragment = FacultyDetail_Fragment()
        val args = Bundle()
        args.putString(ARGUMENT_ID,id)
        facultyDetail_Fragment.arguments = args

        return facultyDetail_Fragment
    }

    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        return inflater?.inflate(R.layout.fragment_faculty_detail_, container, false)
    }

    override fun onDestroy() {
        super.onDestroy()
        //presenter.unbind()
    }

    override fun setupPresenter() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun setupExpandableListView() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun setupRecyclerView() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun addToFavorites() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun checkFavoriteButton() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}
