package pimpify.gone.ui.Intro

import agency.tango.materialintroscreen.MaterialIntroActivity
import agency.tango.materialintroscreen.SlideFragmentBuilder
import android.content.Context
import android.content.Intent
import android.os.Bundle
import pimpify.gone.R
import pimpify.gone.data.preferenceManager
import pimpify.gone.ui.Main.MainActivity

/**
 * Created by desire-rawr on 11/24/17.
 */
class IntroActivity : MaterialIntroActivity() {

    companion object {
        private const val PREF_NAME = "FIRST_LAUNCHED"

        fun getStartIntent(context: Context): Intent = Intent(context, IntroActivity::class.java)
    }

    private val preferenceManager: preferenceManager by lazy {
        preferenceManager(this, PREF_NAME)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        addSlide(IntroWelcomeFragment())
        addSlide(IntroSubjectFragment())
        addSlide(IntroSearchFragment())
    }

    override fun onFinish() {
        super.onFinish()
        preferenceManager.saveKeyValue(1)
        startActivity(MainActivity.getStartIntent(this@IntroActivity))
    }

}