package pimpify.gone.shared.utils

import android.content.Context
import android.graphics.Typeface

/**
 * Created by el on 5/9/17.
 *  Singleton class returns custom fonts from assets ( Typefaces )
 *  სინგლტონი კლასი , რომელიც სხვადასხვა ფონტებს აბრუნეტს ასეტ ფოლდერიდან
 */
object fontFactory {

    fun dejavu(context: Context): Typeface = Typeface.createFromAsset(context.assets,"fonts/BPG DejaVuSans-Bold.ttf")

    fun dejavuBold(context: Context): Typeface = Typeface.createFromAsset(context.assets,"fonts/caps-head-dejavu.ttf")

    fun capsHeader(context: Context): Typeface = Typeface.createFromAsset(context.assets,"fonts/caps-head.ttf")

    fun dejavuSans(context: Context): Typeface = Typeface.createFromAsset(context.assets,"")

    fun tbc(context: Context): Typeface = Typeface.createFromAsset(context.assets,"fonts/tbc.ttf")

}