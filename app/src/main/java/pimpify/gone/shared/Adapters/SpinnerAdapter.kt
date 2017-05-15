package pimpify.gone.shared.Adapters

import android.content.Context
import android.graphics.Color
import android.view.Gravity
import android.widget.TextView
import android.view.ViewGroup
import android.graphics.Typeface
import android.view.View
import android.widget.ArrayAdapter
import pimpify.gone.shared.utils.fontFactory
import java.util.*


/**
 * Created by el on 5/9/17.
 */
class SpinnerAdapter(context: Context, resource: Int, items: Int) :
        ArrayAdapter<String>(context, resource,items) {

    private var font = fontFactory.dejavu(getContext())

    override fun getView(position: Int, convertView: View, parent: ViewGroup): View {
        val view = super.getView(position, convertView, parent) as TextView
        view.typeface = font
        return view
    }

    override fun getDropDownView(position: Int, convertView: View, parent: ViewGroup): View {
        val view = super.getDropDownView(position, convertView, parent) as TextView
        view.typeface = font
        view.setTextColor(Color.GRAY)
        view.gravity = Gravity.LEFT
        view.setPadding(20, 20, 20, 20)
        return view
    }
}