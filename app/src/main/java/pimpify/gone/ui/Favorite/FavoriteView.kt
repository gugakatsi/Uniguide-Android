package pimpify.gone.ui.Favorite

import android.graphics.Bitmap
import android.view.View
import pimpify.gone.ui.Base.BaseView

/**
 * Created by el on 5/7/17.
 */
interface FavoriteView : BaseView {

    fun setupRecyclerView()

    fun takeSnapShot(): Bitmap

    fun startShareIntent(image: Bitmap)

}