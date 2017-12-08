package pimpify.gone.shared.Adapters

import android.content.Context
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import pimpify.gone.shared.utils.fontFactory


/**
 * Created by el on 5/9/17.
 */
class SpinnerAdapter(context: Context, resource: Int, items: Int, font: String = "dejavu") :
        ArrayAdapter<String>(context, resource,context.resources.getStringArray(items)) {

    private val font = when (font) {
        "dejavu" -> fontFactory.dejavuBold(context)
        "default" -> fontFactory.asGramatika(context)
        "tbc" -> fontFactory.tbc(context)
         else -> fontFactory.asGramatika(context)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View? {
        val view = super.getView(position, convertView, parent) as TextView
        view.typeface = font
        return view
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup?): View? {
        val view = super.getDropDownView(position, convertView, parent) as TextView
        view.typeface = font
        view.setTextColor(Color.GRAY)
        view.gravity = Gravity.LEFT
        view.setPadding(20, 20, 20, 20)
        return view
    }
}