package pimpify.gone.shared.utils

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.provider.MediaStore
import java.io.ByteArrayOutputStream


/**
 * Created by el on 5/9/17.
 */
class socialNet(activity: Activity) {
    val activity = activity

    fun shareOnSocialMedia(image: Bitmap){
        val intent = Intent()
                .setAction(Intent.ACTION_SEND)
                .putExtra(Intent.EXTRA_STREAM, getImageUri(image))
                .setType("image/jpeg")
        /* TODO extract to style xD */
        val chooser = Intent.createChooser(intent,"Share on social media")
        activity.startActivity(chooser)
    }

    private fun getImageUri(image: Bitmap) : Uri {
        val bytes = ByteArrayOutputStream()
        image.compress(Bitmap.CompressFormat.PNG, 100, bytes)
        val path = MediaStore.Images.Media.insertImage(activity.getContentResolver(), image, "shareImage", null)

        return Uri.parse(path)
    }
}