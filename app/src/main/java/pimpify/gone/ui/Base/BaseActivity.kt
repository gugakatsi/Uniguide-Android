package pimpify.gone.ui.Base

import android.content.Context
import android.graphics.Color
import android.support.v4.app.Fragment
import android.support.v4.app.FragmentTransaction
import android.support.v7.app.ActionBar
import android.support.v7.app.AppCompatActivity
import android.widget.RelativeLayout
import android.widget.TextView
import pimpify.gone.shared.mappers.Mapper
import pimpify.gone.shared.utils.fontFactory
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper

/**
 * Created by el on 6/1/17.
 * TODO document all base classes nicely
 */
abstract class BaseActivity(val container: Int? = null) : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context?) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase))
    }


    fun setFragment(fragment: Fragment, addBackStackNull: Boolean = false) {
        val fragmentTransaction = supportFragmentManager.beginTransaction()
        fragmentTransaction.replace(container!!, fragment)

        if (addBackStackNull) fragmentTransaction.addToBackStack(null)
        fragmentTransaction.commit()
    }


    fun setFragment(fragment: android.app.Fragment) =
            fragmentManager.beginTransaction()
                .replace(container!!, fragment)
                .commit()

    fun ActionBar.setCustomTitle(id: Int? = null) {
        val titleTextView = TextView(baseContext)
        val layoutParams = RelativeLayout.LayoutParams(ActionBar.LayoutParams.WRAP_CONTENT, ActionBar.LayoutParams.WRAP_CONTENT)
        titleTextView.layoutParams = layoutParams
        titleTextView.setPadding(0,5,0,0)
        titleTextView.setTextColor(Color.WHITE)
        titleTextView.textSize = 17F
        titleTextView.text = if(id != null) Mapper.titleMapper[id]!! else this.title
        titleTextView.typeface = fontFactory.dejavuBold(baseContext)

        this.customView = null
        this.customView = titleTextView
        this.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM
    }


}