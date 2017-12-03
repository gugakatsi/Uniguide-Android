package pimpify.gone.ui.FacultyDetail

import android.app.Fragment
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import pimpify.gone.R
import pimpify.gone.ui.Base.BaseActivity
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetailFragment

class FacultyDetailActivity : BaseActivity(R.id.item_detail_container),FacultyDetailActivityView {

    companion object {
        private const val EXTRA_ID = "ID"

        fun getStartIntent(context: Context, id: String): Intent
                = Intent(context, FacultyDetailActivity::class.java)
                    .putExtra(EXTRA_ID, id)
                    .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_faculty_detail)

        setFragment(
                FacultyDetailFragment
                        .newInstance(intent.extras.getString(EXTRA_ID))
        )
    }

    override fun onOptionsItemSelected(item: MenuItem?): Boolean {
        if(item?.itemId == android.R.id.home) finish()
        return super.onOptionsItemSelected(item)
    }

}
