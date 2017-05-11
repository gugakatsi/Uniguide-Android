package pimpify.gone.shared.utils

import android.app.Activity
import android.graphics.Bitmap
import android.support.v4.content.ContextCompat.startActivity
import android.content.Intent
import android.R.attr.bitmap



/**
 * Created by el on 5/9/17.
 */
class socialNet(activity: Activity,bitmap: Bitmap) {
    val activity = activity
    val image = bitmap

//    fun shareOnSocialMedia(){
//        val intent = Intent()
//                .setAction(Intent.ACTION_SEND)
//                .putExtra(Intent.EXTRA_STREAM, getImageUri())
//                .setType("image/jpeg")
//
//        val chooser = Intent.createChooser(intent, activity.resources.getString(R.string.share))
//        activity.startActivity(chooser)
//    }
//
//    private fun getImageUri() : Bitmap{
//        return null
//    }
}