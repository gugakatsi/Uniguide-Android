package pimpify.gone.shared.utils

import android.app.Activity
import android.content.Intent
import android.text.Html

/**
 * Created by el on 5/9/17.
 */
object SocialUtils {

    fun shareOnSocialMedia(activity: Activity, list: String) {
        val intent = Intent()
                .setAction(Intent.ACTION_SEND)
                .setType("text/plain")
                .putExtra(android.content.Intent.EXTRA_TEXT, list)

        val chooser = Intent.createChooser(intent,"გააზიარე სოც. ქსელში, ჩატში ....")
        activity.startActivity(chooser)
    }

}
