package pimpify.gone.ui.customUI

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.RelativeSizeSpan
import android.util.AttributeSet
import pimpify.gone.R

class SubtitleView  : android.support.v7.widget.AppCompatTextView {
    private lateinit var mTitle: String
    private var mSubtitle: String ? = null
    private lateinit var mTypeface: Typeface
    private var fontName: String ? = null
    private var iconDrawableId: Int ? = null

    constructor(context: Context) : super(context) {
        init(null)
    }

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) {
        init(attrs)
    }

    private fun init(attrs: AttributeSet?) {

        if (attrs != null) {
            val a = context.theme.obtainStyledAttributes(
                    attrs,
                    R.styleable.SubtitleView,
                    0, 0)

            mTitle = a.getString(R.styleable.SubtitleView_title)
            mSubtitle = a.getString(R.styleable.SubtitleView_subtitle)
            iconDrawableId = a.getResourceId(R.styleable.SubtitleView_iconDrawable, -1)
            fontName = a.getString(R.styleable.SubtitleView_fontName)

            a.recycle()
            invalidateTextPaintAndMeasurements()
            setupView()
        }

    }

    private fun invalidateTextPaintAndMeasurements() {
        if (iconDrawableId!! < 0) iconDrawableId = R.drawable.leak_canary_icon
        if (mSubtitle == null) mSubtitle = ""
        mTypeface = if (fontName == null) Typeface.DEFAULT else Typeface.createFromAsset(context.assets, fontName)
    }


    /*
        todo : decouple this
     */
    private fun setupView() {
        val text = SpannableString(mTitle + "\n" + mSubtitle)
        //make mTitle thicker font than subtitle
        text.setSpan(RelativeSizeSpan(1.4f), 0, mTitle.length, 0)
        text.setSpan(ForegroundColorSpan(Color.BLACK), 0, mTitle.length, 0)

        //setPadding(10,10,10,10)

        setText(text)
        textSize = 10f
        typeface = mTypeface
        setLineSpacing(10f, 1f)
        setCompoundDrawablesWithIntrinsicBounds(resources.getDrawable(iconDrawableId!!), null, null, null)
        compoundDrawablePadding = 50
    }

    private fun resizeIcon(icon: Drawable): BitmapDrawable {
        val b = (icon as BitmapDrawable).bitmap
        val bitmapResized = Bitmap.createScaledBitmap(b, 48, 48, false)
        return BitmapDrawable(resources, bitmapResized)
    }

    /*
        Properties
     */

    fun setmSubtitle(subtitle: String) {
        mSubtitle = subtitle
        invalidate()
        requestLayout()
    }

}