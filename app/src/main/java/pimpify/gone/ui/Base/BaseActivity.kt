package pimpify.gone.ui.Base

import android.app.Fragment
import android.content.Context
import android.os.Bundle
import android.support.annotation.DrawableRes
import android.support.v7.app.AppCompatActivity
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper

/**
 * Created by el on 6/1/17.
 * TODO document all base classes nicely
 */
abstract class BaseActivity(val container: Int) : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun attachBaseContext(newBase: Context?) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }

    fun setFragment(fragment: Fragment) = fragmentManager.beginTransaction()
                                                    .replace(container,fragment)
                                                    .commit()
}