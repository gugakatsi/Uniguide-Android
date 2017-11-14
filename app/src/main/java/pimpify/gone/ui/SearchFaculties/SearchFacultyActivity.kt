package pimpify.gone.ui.SearchFaculties


import android.app.Fragment
import android.app.SearchManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.SearchRecentSuggestions
import android.support.v7.widget.SearchView
import android.view.Menu
import pimpify.gone.R
import pimpify.gone.data.ContentProviders.RecentSearchProvider
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.shared.utils.dialogFactory
import pimpify.gone.ui.Base.BaseActivity
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetailFragment
import pimpify.gone.ui.PlaceHolder.PlaceHolderFragment


/**
 * A simple [Fragment] subclass.
 */
class SearchFacultyActivity : BaseActivity(R.id.container),SearchFacultyView {

    private lateinit var presenter: SearchFacultyPresenter

    companion object {
        fun getStartIntent(context: Context): Intent
                = Intent(context, SearchFacultyActivity::class.java)
                        .setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_faculty)

        setupPresenter()
        handleIntent(intent)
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

    override fun onNewIntent(intent: Intent) = handleIntent(intent)

    private fun handleIntent(intent: Intent) {
        when(intent.action) {
            Intent.ACTION_SEARCH -> {
                val query = intent.getStringExtra(SearchManager.QUERY)
                presenter.findFaculty(query)
            }
            Intent.ACTION_VIEW -> {}
        }
    }

    override fun setupPresenter() {
        presenter = SearchFacultyPresenter(FacultyDbInteractorImpl())
        presenter.bind(this)
    }

    override fun saveSearchQuery(query: String) {
        val recentSearchSuggestions = SearchRecentSuggestions(this, RecentSearchProvider.AUTHORITY,
                RecentSearchProvider.MODE)
        recentSearchSuggestions.saveRecentQuery(query, null)
    }

    override fun setFacultyFragment(id: String) {
        setFragment(FacultyDetailFragment.newInstance(id,false))
    }

    override fun setNotFoundFragment() {
        fragmentManager.beginTransaction()
                .replace(R.id.container, PlaceHolderFragment.newInstance(PlaceHolderFragment.HOLDER_TYPE_EMPTY))
                .addToBackStack(null)
                .commit()
    }

    /* TODO DRY THIS TOO */
    override fun showError(message: String) {
        dialogFactory.errorDialog(this, message).show()
    }
}
