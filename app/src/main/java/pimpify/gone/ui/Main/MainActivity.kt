package pimpify.gone.ui.Main

import android.app.Fragment
import android.os.Bundle
import android.support.design.widget.NavigationView
import android.support.v4.view.GravityCompat
import android.support.v7.app.ActionBarDrawerToggle
import android.view.MenuItem
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.app_bar_main.*
import pimpify.gone.R
import pimpify.gone.data.preferenceManager
import pimpify.gone.ui.Base.BaseActivity
import pimpify.gone.ui.Favorite.FavoriteFragment
import pimpify.gone.ui.SearchFaculties.SearchFacultyActivity
import pimpify.gone.ui.StaticPages.AboutAppFragment
import pimpify.gone.ui.StaticPages.AboutExamsFragment
import pimpify.gone.ui.SubjectChooser.SubjectChooserFragment
import pimpify.gone.ui.UniveristyProfile.UniversityProfileFragment

class MainActivity : BaseActivity(R.id.content_layout), NavigationView.OnNavigationItemSelectedListener {

    private val PREF_NAME = "FRAGMENT_ID"
    private lateinit var preferenceManager: preferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(toolbar)

        /**/
        preferenceManager = preferenceManager(this, PREF_NAME)

        /* setting default fragment argument */
        setActiveFragment(getLastFragmentId())

        val toggle = ActionBarDrawerToggle(
                this,
                drawer_layout,
                toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        )

        drawer_layout.setDrawerListener(toggle)
        toggle.syncState()
        nav_view.setNavigationItemSelectedListener(this)
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        setActiveFragment(item.itemId)
        drawer_layout.closeDrawer(GravityCompat.START)
        return true
    }

    private fun setActiveFragment(fragmentId: Int) {
        when(fragmentId) {
            R.id.nav_subject_chooser -> {
                setupFragment(SubjectChooserFragment(),fragmentId)
            }
            R.id.nav_favorite -> {
                setupFragment(FavoriteFragment(),fragmentId)
            }
            R.id.nav_search_faculties -> {
                startActivity(SearchFacultyActivity.getStartIntent(this))
            }
            R.id.nav_about_app -> {
                setupFragment(AboutAppFragment(),fragmentId)
            }
            R.id.nav_about_exam -> {
                //setupFragment(AboutExamsFragment(),fragmentId)
                setupFragment(UniversityProfileFragment.newInstance("",false),R.id.nav_about_app)
            }
        }
    }

    /* TODO naming */
    private fun setupFragment(fragment: Fragment,fragmentId: Int) {
        setFragment(fragment)
        supportActionBar?.setCustomTitle(fragmentId)
        preferenceManager.saveKeyValue(fragmentId)
    }

    private fun getLastFragmentId(): Int {
        val lastFragmentId = preferenceManager.retrieveValue()
        if(lastFragmentId == -1) return R.id.nav_subject_chooser
        return lastFragmentId
    }

}
