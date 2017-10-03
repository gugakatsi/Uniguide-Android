package pimpify.gone.ui.Main

import android.app.Fragment
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.design.widget.NavigationView
import android.support.v4.view.GravityCompat
import android.support.v4.widget.DrawerLayout
import android.support.v7.app.ActionBarDrawerToggle
import android.support.v7.app.AppCompatActivity
import android.view.MenuItem
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.app_bar_main.*
import pimpify.gone.R
import pimpify.gone.shared.mappers.Mapper
import pimpify.gone.shared.utils.preferenceManager
import pimpify.gone.shared.utils.toolbarUtils
import pimpify.gone.ui.Favorite.Favorite
import pimpify.gone.ui.SubjectChooser.SubjectChooser
import pimpify.gone.ui.Base.BaseActivity
import pimpify.gone.ui.ComparePoints.ComparePoints
import pimpify.gone.ui.SearchFaculties.SearchFaculty
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper

class MainActivity : BaseActivity(R.id.content_layout), NavigationView.OnNavigationItemSelectedListener {

    private val PREF_NAME = "FRAGMENT_ID"
    private lateinit var preferenceManager: preferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(toolbar)

        /**/
        preferenceManager = preferenceManager(this,PREF_NAME)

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

    /* TODO dry out this with high order functions */
    private fun setActiveFragment(fragmentId: Int) {
        when(fragmentId) {
            R.id.nav_subject_chooser -> {
                setFragment(SubjectChooser())
                toolbarUtils.setupToolbarTitle(this,supportActionBar!!,fragmentId)
                preferenceManager.saveKeyValue(fragmentId)
            }
            R.id.nav_favorite -> {
                setFragment(Favorite())
                toolbarUtils.setupToolbarTitle(this,supportActionBar!!,fragmentId)
                preferenceManager.saveKeyValue(fragmentId)
            }
            R.id.nav_search_faculties -> {
                startActivity(SearchFaculty.getStartIntent(this))
            }
        }
    }

    private fun getLastFragmentId(): Int {
        val lastFragmentId = preferenceManager.retrieveValue()
        if(lastFragmentId == -1) return R.id.nav_subject_chooser
        return lastFragmentId
    }

}
