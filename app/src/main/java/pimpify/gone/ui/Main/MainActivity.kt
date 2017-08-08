package pimpify.gone.ui.Main

import android.app.Fragment
import android.content.Context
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
import pimpify.gone.ui.Favorite.Favorite
import pimpify.gone.ui.SubjectChooser.SubjectChooser
import pimpify.gone.ui.Base.BaseActivity
import pimpify.gone.ui.ComparePoints.ComparePoints
import pimpify.gone.ui.SearchFaculties.SearchFaculty
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper

class MainActivity : BaseActivity(R.id.content_layout), NavigationView.OnNavigationItemSelectedListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(toolbar)

        /* setting default fragment argument */
        setFragment(SubjectChooser())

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

        when(item.itemId) {
            R.id.nav_subject_chooser -> setFragment(SubjectChooser())
            R.id.nav_favorite -> setFragment(Favorite())
            R.id.nav_search_faculties -> setFragment(SearchFaculty())
            R.id.nav_compare_points -> setFragment(ComparePoints())
        }

        val drawer = findViewById(R.id.drawer_layout) as DrawerLayout
        drawer.closeDrawer(GravityCompat.START)
        return true
    }

}
