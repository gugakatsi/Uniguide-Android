package pimpify.gone.ui.ComparePoints


import android.app.Fragment
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.ViewGroup

import pimpify.gone.R
import pimpify.gone.ui.Base.BaseActivity


/**
 * A simple [Fragment] subclass.
 */
class ComparePoints : BaseActivity(R.id.container),ComparePointsView {

    private lateinit var presenter: ComparePointsPresenter

    companion object {
        fun getStartIntent(context: Context)
                = Intent(context,ComparePoints::class.java).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP)

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_compare_points)
    }

    override fun onDestroy() {
        super.onDestroy()
    }

    override fun setupPresenter() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun setupRecyclerView() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun showError() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

}
