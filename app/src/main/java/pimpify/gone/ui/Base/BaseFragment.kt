package pimpify.gone.ui.Base

import android.graphics.BitmapFactory
import android.support.v4.app.Fragment
import android.support.v7.graphics.Palette
import pimpify.gone.shared.mappers.Mapper
import android.support.v7.graphics.Palette.PaletteAsyncListener
import android.R.attr.bitmap



/**
 * Created by el on 7/29/17.
 */
abstract class BaseFragment : Fragment() {

    fun getColorPalette(id: String): HashMap<String, Palette.Swatch> {
        val palette = Palette.from(BitmapFactory.decodeResource(resources, Mapper.getLogo(id))).generate()
        val vibrantSwatch = getVibrantSwatch(palette)
        return hashMapOf("vibrant" to vibrantSwatch, "lightVibrant" to getLightVibrantSwatch(palette,vibrantSwatch))
    }

    fun getColorPalette(id: String, function: (palette: Palette) -> Unit) {
        Palette.from(BitmapFactory.decodeResource(resources, Mapper.getLogo(id))).generate({ p ->
            function(p)
        })
    }

    fun getVibrantSwatch(palette: Palette): Palette.Swatch = when(palette.vibrantSwatch) {
        null -> palette.dominantSwatch!!
        else -> palette.vibrantSwatch!!
    }

    fun getLightVibrantSwatch(palette: Palette, replaceMentPalette: Palette.Swatch = getVibrantSwatch(palette)): Palette.Swatch
            = when(palette.lightVibrantSwatch) {
                null -> replaceMentPalette
                else -> palette.lightVibrantSwatch!!
            }
}