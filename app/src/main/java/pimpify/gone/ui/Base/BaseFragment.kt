package pimpify.gone.ui.Base

import android.app.Fragment
import android.graphics.Bitmap
import android.support.v7.graphics.Palette

/**
 * Created by el on 7/29/17.
 */
abstract class BaseFragment : Fragment() {

    fun getColorPalette(bitmap: Bitmap): HashMap<String, Palette.Swatch?> {
        val palette = Palette.from(bitmap).generate()
        val vibrantSwatch = getVibrantSwatch(palette)
        return hashMapOf("vibrant" to vibrantSwatch, "lightVibrant" to getLightVibrantSwatch(palette,vibrantSwatch))
    }

    private fun getVibrantSwatch(palette: Palette): Palette.Swatch = when(palette.vibrantSwatch) {
        null -> palette.dominantSwatch!!
        else -> palette.vibrantSwatch!!
    }

    private fun getLightVibrantSwatch(palette: Palette, replaceMentPalette: Palette.Swatch): Palette.Swatch
            = when(palette.lightVibrantSwatch) {
                null -> replaceMentPalette
                else -> palette.lightVibrantSwatch!!
            }

}