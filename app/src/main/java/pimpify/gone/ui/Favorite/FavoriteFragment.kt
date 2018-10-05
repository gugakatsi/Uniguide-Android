package pimpify.gone.ui.Favorite


import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.support.design.widget.Snackbar
import android.support.v4.app.ActivityCompat
import android.support.v4.app.Fragment
import android.support.v4.content.ContextCompat
import android.support.v7.app.AppCompatActivity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.fragment_favorite.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyAdapterPresenter
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyListAdapter
import pimpify.gone.shared.utils.SocialUtils
import pimpify.gone.shared.utils.ViewUtils
import pimpify.gone.ui.PlaceHolder.PlaceHolderFragment


/**
 * A simple [Fragment] subclass.
 */
class FavoriteFragment : Fragment(),FavoriteView {

    /* */
    private lateinit var presenter: FavoritePresenter

    companion object {
        private const val PERMISSION_REQUEST_EXTERNAL_STORAGE = 0

        fun newInstance(): Fragment = FavoriteFragment()

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View?
            = inflater.inflate(R.layout.fragment_favorite, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupPresenter()
        presenter.getFavoriteFaculties()

        button_share.setOnClickListener {
            presenter.share(recyclerview_favorite_faculties.adapter!!.itemCount, isUriPermission())
        }
    }

    /* TODO extract logic to presenter */
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        when (requestCode) {
            PERMISSION_REQUEST_EXTERNAL_STORAGE -> {
                if (grantResults.isNotEmpty() &&
                        grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    presenter.share(recyclerview_favorite_faculties.adapter!!.itemCount, true)
                } else if (grantResults.isNotEmpty()
                        && grantResults[0] == PackageManager.PERMISSION_DENIED
                        && shouldShowExplanation() == false) {
                    openPermissionSettings()
                }
            }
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
        val adapter = FacultyListAdapter(
                activity as AppCompatActivity,
                false,
                FacultyAdapterPresenter(favoriteFaculties, true), Glide.with(this)
        )
        ViewUtils.setupRecyclerView(context!!, adapter, recyclerview_favorite_faculties)
    }

    // could not be hmore happy ?
    override fun setNotFoundFragment() {
        activity?.supportFragmentManager?.beginTransaction()
                        ?.replace(R.id.container, PlaceHolderFragment.newInstance(PlaceHolderFragment.HOLDER_TYPE_NOT_FOUND))
                        ?.commit()
    }

    override fun startShareIntent(list: String) = SocialUtils.shareOnSocialMedia(activity!!, list)

    // TODO
    override fun openPermissionSettings() {
        val snackbar = Snackbar.make(container, "გასაზიარებლად საჭიროა თქვენი \'ნებართვა\'", Snackbar.LENGTH_INDEFINITE)
                            .setAction("პარამეტრები") {
                                val uri = Uri.fromParts("package", activity?.packageName, null)
                                val intent = Intent()
                                        .setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                                        .setData(uri)
                                startActivity(intent)
                            }

        val snackbarView = snackbar.view
        val snackTextView = snackbarView.findViewById<View>(android.support.design.R.id.snackbar_text) as TextView
        snackTextView.maxLines = 3
        snackbar.show()
    }

    override fun getCurrentFavoritesFromAdapter(): ArrayList<Faculty> {
        val listAdapter = recyclerview_favorite_faculties.adapter as FacultyListAdapter
        return listAdapter.getCurrentData()
    }

    override fun isUriPermission()
            = ContextCompat.checkSelfPermission(activity!!, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED

    override fun getUriPermissionStatus() = ContextCompat.checkSelfPermission(activity!!, Manifest.permission.WRITE_EXTERNAL_STORAGE)

    override fun shouldShowExplanation()
            = ActivityCompat.shouldShowRequestPermissionRationale(activity!!, Manifest.permission.WRITE_EXTERNAL_STORAGE)

    override fun isNeverAskChecked() = shouldShowRequestPermissionRationale(Manifest.permission.WRITE_EXTERNAL_STORAGE)

    override fun requestUriPermission()
            = requestPermissions(arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE), PERMISSION_REQUEST_EXTERNAL_STORAGE)

    override fun showError(message: String) =
            Snackbar.make(container, message, Snackbar.LENGTH_INDEFINITE)
                    .setAction("OK",{})
                    .show()
}
