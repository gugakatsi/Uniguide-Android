package pimpify.gone.ui.SubjectChooser

import android.content.Context
import android.support.v7.app.AppCompatActivity
import android.os.Bundle

import pimpify.gone.R
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper

class SubjectChooser : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_subject_chooser)
    }

    override fun attachBaseContext(newBase: Context?) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase))
    }
}
