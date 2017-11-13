package pimpify.gone.ui.Favorite

import android.graphics.Bitmap
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface FavoriteView : BaseView {

    fun setupRecyclerView(favoriteFaculties: ArrayList<Faculty>)

    fun setNotFoundFragment()

    fun showError(message: String)

    fun takeSnapShot(): Bitmap

    fun startShareIntent(image: Bitmap)

    fun isUriPermission(): Boolean

    fun getUriPermissionStatus(): Int

    fun shouldShowExplanation(): Boolean

    fun requestUriPermission()

}