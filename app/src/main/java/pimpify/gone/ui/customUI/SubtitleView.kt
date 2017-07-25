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

    private var mTitle: String = "Title yo"
    private var mSubtitle: String ? = null
    private lateinit var mTypeface: Typeface
    private var fontName: String ? = null
    private var iconDrawableId: Int ? = null

    lateinit var title: TextView
    lateinit var subTitle: TextView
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
        mTitle = a.getString(R.styleable.SubtitleView_title)
        mSubtitle = a.getString(R.styleable.SubtitleView_subtitle)
        iconDrawableId = a.getResourceId(R.styleable.SubtitleView_iconDrawableId,-1)


        /* setting up view stuff */
        setupView()
    }

    private fun setupView() {
        /* inflate view item layout - see res folder */
        View.inflate(context,R.layout.item_subtitle_view,this)

        /* setting up views textfields etc */
        title = findViewById(R.id.titleFor) as TextView
        subTitle = findViewById(R.id.subtitle) as TextView
        imageView = findViewById(R.id.imageView) as ImageView

        /* Setting icon*/
        imageView.setImageDrawable(resources.getDrawable(iconDrawableId!!))

        /* setting default values to views */
        title.text = mTitle
        title.typeface = Typeface.createFromAsset(context.assets,fontName)

        subTitle.text = "ივანე ჯავახიშვილის სახელობის უნი"
        subTitle.typeface = Typeface.createFromAsset(context.assets,fontName)
    }


    /* view properties
    *  Setters */

    fun setTypeFace(fontName: String) {

    }

    fun setTitle(title: String) {
        this.title.text = title
    }

    fun setSubTitle(subtitle: String) {
        subTitle.text = subtitle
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
