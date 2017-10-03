package pimpify.gone.shared.utils

import android.app.Activity
import android.graphics.Color
import android.support.v7.app.ActionBar
import android.widget.RelativeLayout
import android.widget.TextView
import pimpify.gone.shared.mappers.Mapper


/**
 * Created by el on 5/9/17.
 */
object toolbarUtils {
    fun setupToolbarTitle(activity: Activity,
                          actionBar: ActionBar,
                          id: Int? = null) {
        val titleTextView = TextView(activity)
        val layoutParams = RelativeLayout.LayoutParams(ActionBar.LayoutParams.WRAP_CONTENT, ActionBar.LayoutParams.WRAP_CONTENT)
        titleTextView.layoutParams = layoutParams
        titleTextView.setPadding(0,5,0,0)
        titleTextView.setTextColor(Color.WHITE)
        titleTextView.textSize = 17F
        titleTextView.text = if(id != null) Mapper.titleMapper[id]!! else actionBar.title
        titleTextView.typeface = fontFactory.dejavuBold(activity)

        actionBar.customView = null
        actionBar.customView = titleTextView
        actionBar.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM
    }
}