package pimpify.gone.ui.Favorite


import android.Manifest
import android.app.Fragment
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.support.design.R.id.container
import android.support.design.widget.Snackbar
import android.support.v4.app.ActivityCompat
import android.support.v4.content.ContextCompat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.fragment_favorite.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyAdapterPresenter
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyListAdapter
import pimpify.gone.shared.utils.socialNet
import pimpify.gone.shared.utils.viewUtils
import pimpify.gone.ui.PlaceHolder.PlaceHolderFragment


/**
 * A simple [Fragment] subclass.
 */
class FavoriteFragment : Fragment(),FavoriteView {

    /* */
    private lateinit var presenter: FavoritePresenter

    /* request code for write_external_storage permission */
    private val REQUEST_CODE = 69

    /* */
    private lateinit var adapter: FacultyListAdapter

    /* helper for social media share */
    private val socialUtils: socialNet by lazy {
        socialNet(activity)
    }

    companion object {
        fun newInstance(): Fragment = FavoriteFragment()
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? = inflater.inflate(R.layout.fragment_favorite, container, false)

    override fun onViewCreated(view: View?, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupPresenter()
        presenter.getFavoriteFaculties()

        button_share.setOnClickListener {
            presenter.share(recyclerview_favorite_faculties.adapter.itemCount)
        }
    }

    override fun onResume() {
        super.onResume()
        presenter.getFavoriteFaculties()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = FavoritePresenter(FacultyDbInteractorImpl())
        presenter.bind(this)
    }

    override fun setupRecyclerView(favoriteFaculties: ArrayList<Faculty>) {
        adapter = FacultyListAdapter(activity,false, FacultyAdapterPresenter(favoriteFaculties))
        viewUtils.setupRecyclerView(activity, adapter, recyclerview_favorite_faculties)
    }

    override fun setNotFoundFragment() {
        activity.fragmentManager.beginTransaction()
                .replace(R.id.container, PlaceHolderFragment.newInstance(PlaceHolderFragment.HOLDER_TYPE_NOT_FOUND))
                .addToBackStack(null)
                .commit()
    }


    override fun startShareIntent(image: Bitmap) = socialUtils.shareOnSocialMedia(image)

    override fun takeSnapShot()
            = viewUtils.getScreenShot(recyclerview_favorite_faculties)

    override fun isUriPermission()
            = ContextCompat.checkSelfPermission(activity, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED

    override fun getUriPermissionStatus() = ContextCompat.checkSelfPermission(activity, Manifest.permission.WRITE_EXTERNAL_STORAGE)

    override fun shouldShowExplanation()
            = ActivityCompat.shouldShowRequestPermissionRationale(activity, Manifest.permission.WRITE_EXTERNAL_STORAGE)

    override fun requestUriPermission()
            = ActivityCompat.requestPermissions(activity, arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE), REQUEST_CODE)

    override fun showError(message: String) =
            Snackbar.make(container, message, Snackbar.LENGTH_INDEFINITE)
                    .setAction("OK",{})
                    .show()

}
