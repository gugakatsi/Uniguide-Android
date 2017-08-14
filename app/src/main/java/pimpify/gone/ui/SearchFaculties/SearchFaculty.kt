package pimpify.gone.ui.SearchFaculties


import android.app.Fragment
import android.os.Bundle
import android.text.InputType
import android.view.*
import com.afollestad.materialdialogs.MaterialDialog
import pimpify.gone.R
import pimpify.gone.shared.utils.dialogFactory
import pimpify.gone.ui.Base.BaseActivity
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetail_Fragment
import android.support.v4.widget.SearchViewCompat.setSearchableInfo
import pimpify.gone.R.menu.search
import android.support.v4.view.MenuItemCompat.getActionView
import android.content.Context.SEARCH_SERVICE
import android.app.SearchManager
import android.content.Context
import android.content.Intent
import android.support.v7.widget.SearchView
import android.util.Log
import android.view.MenuInflater
import android.content.ComponentName
import android.support.v4.widget.SearchViewCompat.setSearchableInfo




/**
 * A simple [Fragment] subclass.
 */
class SearchFaculty : BaseActivity(R.id.container),SearchFacultyView {

    lateinit var presenter: SearchFacultyPresenter

    companion object {
        fun getStartIntent(context: Context)
                = Intent(context,SearchFaculty::class.java).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_faculty)

        setupPresenter()
        handleIntent(intent)
    }

    override fun onNewIntent(intent: Intent) = handleIntent(intent)

    private fun handleIntent(intent: Intent) {
        Log.d("Action : ","| "+intent.action)
        when(intent.action) {
            Intent.ACTION_SEARCH -> {
                Log.d("action ","search")
                val query = intent.getStringExtra(SearchManager.QUERY)
                presenter.findFaculty(query)
            }
            Intent.ACTION_VIEW -> {
                Log.d("action ","view")
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        val inflater = menuInflater
        inflater.inflate(R.menu.search, menu)

        // Get the SearchView and set the searchable configuration
        val searchManager = getSystemService(Context.SEARCH_SERVICE) as SearchManager
        val searchView = menu?.findItem(R.id.menu_search)?.actionView as SearchView

        searchView.setSearchableInfo(searchManager.getSearchableInfo(componentName))
        searchView.setIconifiedByDefault(false)
        searchView.isSubmitButtonEnabled = true
        searchView.requestFocus()

        return super.onCreateOptionsMenu(menu)
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = SearchFacultyPresenter()
        presenter.bind(this)
    }

    override fun setFacultyFragment(id: String) {
        setFragment(FacultyDetail_Fragment.newInstance(id))
    }

    /* TODO DRY THIS TOO */
    override fun showError(message: String) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}
