package pimpify.gone.shared.utils

import android.app.Activity
import android.graphics.Color
import android.support.v7.app.ActionBar
import android.widget.TextView
import android.widget.RelativeLayout



/**
 * Created by el on 5/9/17.
 */
object toolbarUtils {
    fun setupToolbarTitle(activity: Activity,actionBar: ActionBar){
        val title = TextView(activity)
        val lp = RelativeLayout.LayoutParams(ActionBar.LayoutParams.WRAP_CONTENT, ActionBar.LayoutParams.WRAP_CONTENT)
        title.layoutParams = lp
        title.setPadding(0,5,0,0)
        title.setTextColor(Color.WHITE)
        title.textSize = 17F
        title.text = "${actionBar.title}"
        title.typeface = fontFactory.dejavuBold(activity)

        actionBar.customView = title
        actionBar.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM
        actionBar.setDisplayHomeAsUpEnabled(true)
    }
}