package pimpify.gone.shared.utils

import android.content.Context
import android.graphics.Typeface

/**
 * Created by el on 5/9/17.
 */
object fontFactory {
    fun Mtavruli(context: Context): Typeface = Typeface.createFromAsset(context.assets,"")
    fun dejavu(context: Context): Typeface = Typeface.createFromAsset(context.assets,"")
    fun capsHeader(context: Context): Typeface = Typeface.createFromAsset(context.assets,"")
    fun dejavuSans(context: Context): Typeface = Typeface.createFromAsset(context.assets,"")
}