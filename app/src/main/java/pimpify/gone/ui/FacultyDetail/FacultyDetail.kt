package pimpify.gone.ui.FacultyDetail

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.view.MenuItem
import pimpify.gone.R
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetail_Fragment
import pimpify.gone.ui.Base.BaseActivity
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper

class FacultyDetail : BaseActivity(R.id.item_detail_container),FacultyDetailActivityView {

    companion object {
        private val EXTRA_ID = "ID"

        fun getStartIntent(context: Context, id: String): Intent {
            return Intent(context, FacultyDetail::class.java)
                    .putExtra(EXTRA_ID, id)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_faculty_detail)

        setFragment(
                FacultyDetail_Fragment
                        .newInstance(intent.extras.getString(EXTRA_ID))
        )
    }

    override fun onOptionsItemSelected(item: MenuItem?): Boolean {
        if(item?.itemId == android.R.id.home) finish()
        return super.onOptionsItemSelected(item)
    }
}
