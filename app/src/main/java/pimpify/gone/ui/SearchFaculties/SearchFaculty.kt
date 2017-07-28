package pimpify.gone.ui.SearchFaculties


import android.app.Fragment
import android.os.Bundle
import android.view.*

import pimpify.gone.R
import pimpify.gone.data.Interactors.DatabaseInteractorImpl
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetail_Fragment
import android.support.v4.widget.SearchViewCompat.setSearchableInfo
import android.support.v4.view.MenuItemCompat.getActionView
import android.content.Context.SEARCH_SERVICE
import android.app.SearchManager
import android.content.Context
import android.view.MenuInflater
import android.widget.SearchView


/**
 * A simple [Fragment] subclass.
 */
class SearchFaculty : Fragment(),SearchFacultyView {

    lateinit var presenter: SearchFacultyPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        /* */
        setHasOptionsMenu(true)
    }

    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val view = inflater?.inflate(R.layout.fragment_search_faculty, container, false)

        setupPresenter()

        return view
    }

    override fun onCreateOptionsMenu(menu: Menu?, inflater: MenuInflater?) {
        inflater?.inflate(R.menu.menu_search, menu)
        super.onCreateOptionsMenu(menu,inflater);
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = SearchFacultyPresenter()
        presenter.bind(this)
    }

    /* TODO DRY OUT THIS */
    override fun setFragment(facultyId: String) {
        fragmentManager.beginTransaction()
                .replace(R.id.item_detail_container, FacultyDetail_Fragment.newInstance(facultyId))
                .commit()
    }

    /* TODO DRY THIS TOO */
    override fun showError(message: String) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

}
