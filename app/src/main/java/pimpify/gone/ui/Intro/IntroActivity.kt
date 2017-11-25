package pimpify.gone.ui.Intro

import agency.tango.materialintroscreen.MaterialIntroActivity
import agency.tango.materialintroscreen.SlideFragmentBuilder
import android.content.Intent
import android.os.Bundle
import pimpify.gone.R
import pimpify.gone.ui.Main.MainActivity

/**
 * Created by desire-rawr on 11/24/17.
 */
class IntroActivity : MaterialIntroActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        addSlide(IntroWelcomeFragment())
        addSlide(IntroSubjectFragment())
        addSlide(IntroSearchFragment())
    }

    override fun onFinish() {
        super.onFinish()
        startActivity(Intent(this@IntroActivity, MainActivity::class.java))
    }

}