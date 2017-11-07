package pimpify.gone.ui.UniversityProfile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import pimpify.gone.R
import pimpify.gone.ui.Base.BaseActivity

/**
 * Created by desire-rawr on 11/2/17.
 */
class UniversityProfileActivity : BaseActivity(R.id.container) {

    companion object {
        private const val EXTRA_UNIVERSITY_NAME = "UNIVERSITY_NAME"

        fun getStartIntent(context: Context,universityName: String): Intent
                = Intent(context,UniversityProfileActivity::class.java)
                        .putExtra(EXTRA_UNIVERSITY_NAME,universityName)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_university_profile)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setFragment(
                UniversityProfileFragment.newInstance(intent.extras.getString(EXTRA_UNIVERSITY_NAME),
                true)
        )
    }

    override fun onOptionsItemSelected(item: MenuItem?): Boolean {
        if(item?.itemId == android.R.id.home) finish()
        return super.onOptionsItemSelected(item)
    }

}