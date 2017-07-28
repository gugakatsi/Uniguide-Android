package pimpify.gone.ui.Favorite


import android.app.Fragment
import android.graphics.Bitmap
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.fragment_favorite.*
import kotlinx.android.synthetic.main.fragment_favorite.view.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.DatabaseInteractorImpl
import pimpify.gone.shared.Adapters.FacultyListAdapter
import pimpify.gone.shared.utils.socialNet
import pimpify.gone.shared.utils.viewUtils


/**
 * A simple [Fragment] subclass.
 */
class Favorite : Fragment(),FavoriteView {

    /* */
    private lateinit var presenter: FavoritePresenter

    /* helper for social media share */
    lateinit var socialUtils: socialNet

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val view =  inflater.inflate(R.layout.fragment_favorite, container, false)

        setupPresenter()
        socialUtils = socialNet(activity)

        return view
    }

    override fun onViewCreated(view: View?, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        button_share.setOnClickListener { presenter.share(recyclerview_favorite_faculties.adapter.itemCount) }
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = FavoritePresenter(DatabaseInteractorImpl())
        presenter.bind(this)
    }

    override fun setupRecyclerView() {
        val adapter = FacultyListAdapter(activity,presenter.getFavoriteFaculties(),false)
        viewUtils.setupRecyclerView(activity,adapter,recyclerview_favorite_faculties)
    }

    override fun startShareIntent(image: Bitmap) = socialUtils.shareOnSocialMedia(image)

    override fun takeSnapShot() = viewUtils.getScreenShot(recyclerview_favorite_faculties)

}
