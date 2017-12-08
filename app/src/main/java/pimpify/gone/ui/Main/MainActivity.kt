package pimpify.gone.ui.Main

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.design.widget.NavigationView
import android.support.v4.app.Fragment
import android.support.v4.app.FragmentTransaction
import android.support.v4.view.GravityCompat
import android.support.v7.app.ActionBarDrawerToggle
import android.view.MenuItem
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.app_bar_main.*
import pimpify.gone.R
import pimpify.gone.data.preferenceManager
import pimpify.gone.ui.Base.BaseActivity
import pimpify.gone.ui.Favorite.FavoriteFragment
import pimpify.gone.ui.Intro.IntroActivity
import pimpify.gone.ui.SearchFaculties.SearchFacultyActivity
import pimpify.gone.ui.StaticPages.AboutAppFragment
import pimpify.gone.ui.StaticPages.AboutExamsFragment
import pimpify.gone.ui.SubjectChooser.SubjectChooserFragment

class MainActivity : BaseActivity(R.id.content_layout), NavigationView.OnNavigationItemSelectedListener {

    companion object {
        private const val PREF_NAME = "FRAGMENT_ID"
        private const val PREF_FIRSTLY_LAUNCHED = "FIRST_LAUNCHED"

        fun getStartIntent(context: Context): Intent
                = Intent(context, MainActivity::class.java)
    }

    private val preferenceManager: preferenceManager by lazy {
        preferenceManager(this, PREF_NAME)
    }

    private val launchPreferenceManager: preferenceManager by lazy {
        preferenceManager(this, PREF_FIRSTLY_LAUNCHED)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(toolbar)

        /* Check if app is firstly launched , show tutorial if it is*/
        checkTutorial()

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

    private fun checkTutorial() {
        val wasTutorialShown = launchPreferenceManager.retrieveValue()
        if (wasTutorialShown == -1) startActivity(IntroActivity.getStartIntent(this@MainActivity))
    }

    private fun setActiveFragment(fragmentId: Int) {
        when(fragmentId) {
            R.id.nav_subject_chooser -> {
                setupFragment(SubjectChooserFragment.newInstance(), fragmentId, true)
            }
            R.id.nav_favorite -> {
                setupFragment(FavoriteFragment.newInstance(), fragmentId, true)
            }
            R.id.nav_search_faculties -> {
                startActivity(SearchFacultyActivity.getStartIntent(this@MainActivity))
            }
            R.id.nav_about_app -> {
                setupFragment(AboutAppFragment.newInstance(), fragmentId, true)
            }
            R.id.nav_about_exam -> {
                setupFragment(AboutExamsFragment.newInstance(), fragmentId, true)
            }
            else -> {
                setupFragment(SubjectChooserFragment.newInstance(), R.id.nav_subject_chooser, true)
            }
        }
    }

    private fun setupFragment(fragment: Fragment, fragmentId: Int, addToBackStack: Boolean = false) {
        nav_view.setCheckedItem(fragmentId)
        setFragment(fragment, addToBackStack)
        supportActionBar?.setCustomTitle(fragmentId)
        preferenceManager.saveKeyValue(fragmentId)
    }

    private fun getLastFragmentId(): Int {
        val lastFragmentId = preferenceManager.retrieveValue()
        if(lastFragmentId == -1) return R.id.nav_subject_chooser
        return lastFragmentId
    }

}
