package pimpify.detailview

import android.content.Context
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import pimpify.gone.R


/**
 * TODO: document your custom view class.
 */
class SubtitleView : LinearLayout {

    private var title: String = "Title yo"
    private var subTitle: String ? = null
    private lateinit var typeface: Typeface
    private var fontName: String ? = null
    private var iconDrawableId: Int ? = null

    lateinit var titleTextView: TextView
    lateinit var subtitleTextView: TextView
    lateinit var imageView: ImageView


    /* Constructors */
    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) {
        init(attrs)
    }

    constructor(context: Context, attrs: AttributeSet,defStyleAttr: Int) : super(context, attrs,defStyleAttr) {
        init(attrs)
    }

    /* setting up view */

    private fun init(attrs: AttributeSet) {
        /* getting values from attributes */
        val a = context.theme.obtainStyledAttributes(
                attrs,
                R.styleable.SubtitleView,
                0, 0)

        fontName = a.getString(R.styleable.SubtitleView_typeface)
        title = a.getString(R.styleable.SubtitleView_title)
        subTitle = a.getString(R.styleable.SubtitleView_subtitle)
        iconDrawableId = a.getResourceId(R.styleable.SubtitleView_iconDrawableId,-1)


        /* setting up view stuff */
        setupView()
    }

    private fun setupView() {
        /* inflate view item layout - see res folder */
        View.inflate(context,R.layout.item_subtitle_view,this)

        /* setting up views textfields etc */
        titleTextView = findViewById(R.id.textview_title) as TextView
        subtitleTextView = findViewById(R.id.textview_subtitle) as TextView
        imageView = findViewById(R.id.imageview_hint_logo) as ImageView

        /* Setting icon*/
        imageView.setImageDrawable(resources.getDrawable(iconDrawableId!!))

        /* setting default values to views */
        titleTextView.text = title
        titleTextView.typeface = Typeface.createFromAsset(context.assets,fontName)
        subtitleTextView.typeface = Typeface.createFromAsset(context.assets,fontName)
    }


    /* view properties
    *  Setters */


    fun setTitle(title: String) {
        titleTextView.text = title
    }


    fun setSubtitle(subtitle: String) {
        subtitleTextView.text = subtitle
    }

    fun setIcon() {

    }

    /* Getters */

    fun getTitle() {

    }

    fun getSubTitle() {

    }

    fun getIconId() {

    }

}
