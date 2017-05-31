package pimpify.gone.ui.FacultyDetail

import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import pimpify.gone.R

class FacultyDetail : AppCompatActivity(),FacultyDetailView {

    private lateinit var presenter: FacultyDetailPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_faculty_detail)

        setupPresenter()
        setupExpandableListView()
        setupRecyclerView()
    }

    override fun onDestroy() {
        super.onDestroy()
    }

    override fun setupPresenter() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }


    override fun setupExpandableListView() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun setupRecyclerView() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun addToFavorites() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun checkFavoriteButton() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}
