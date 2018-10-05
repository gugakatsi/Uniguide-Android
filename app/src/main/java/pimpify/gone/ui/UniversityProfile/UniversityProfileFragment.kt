package pimpify.gone.ui.UniversityProfile

import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Bundle
import android.support.design.button.MaterialButton
import android.support.v4.app.Fragment
import android.support.v7.graphics.Palette
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import kotlinx.android.synthetic.main.fragment_university_profile.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.local.UniversityDbInteractor.UniversityDbInteractorImpl
import pimpify.gone.data.Models.University
import pimpify.gone.shared.mappers.Mapper
import pimpify.gone.shared.utils.ViewUtils
import pimpify.gone.shared.utils.fontFactory
import pimpify.gone.ui.Base.BaseFragment
import pimpify.gone.ui.UniversityProfileFaculties.UniversityFacultiesActivity
import android.opengl.ETC1.getHeight
import android.support.design.widget.AppBarLayout




/**
 * Created by desire-rawr on 11/2/17.
 */
class UniversityProfileFragment : BaseFragment(),UniversityProfileView {

    private lateinit var presenter: UniversityProfilePresenter

    private val universityId: String by lazy {
        arguments!!.getString(ARGUMENT_UNIVERSITY_ID)
    }

    private val launchedFromActivity: Boolean by lazy {
        arguments!!.getBoolean(ARGUMENT_LAUNCHED_FROM_ACTIVITY)
    }

    private val extractedPalette: HashMap<String,Palette.Swatch> by lazy {
        getColorPalette(universityId)
    }

    companion object {
        private const val ARGUMENT_UNIVERSITY_ID = "UNIVERSITY_ID"
        private const val ARGUMENT_LAUNCHED_FROM_ACTIVITY = "LAUNCHED_FROM_ACTIVITY"

        fun newInstance(universityId: String, launchedFromActivity: Boolean): Fragment {
            val fragment = UniversityProfileFragment()
            fragment.arguments = Bundle().apply {
                putString(ARGUMENT_UNIVERSITY_ID, universityId)
                putBoolean(ARGUMENT_LAUNCHED_FROM_ACTIVITY, launchedFromActivity)
            }
            return fragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View
            = inflater.inflate(R.layout.fragment_university_profile, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPresenter()

        presenter.checkToolbarVisibility(launchedFromActivity)
        presenter.setupUniversityProfile(universityId)

        toolbar.setNavigationOnClickListener {
            activity!!.onBackPressed()
        }

        appBar.addOnOffsetChangedListener(AppBarLayout.OnOffsetChangedListener { appBarLayout, verticalOffset ->
            presenter.checkLogoVisibility(appBarLayout.totalScrollRange, verticalOffset)
        })

        button_faculties.setOnClickListener {
            presenter.onFacultiesButtonClicked(universityId)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = UniversityProfilePresenter(UniversityDbInteractorImpl())
        presenter.bind(this)
    }

    override fun setupUniversityProfileView(universityInfo: University) {
        setupColorPalette()
        setupTypefaces()

        image_university.setImageResource(Mapper.getBackgroundImage(universityInfo.Nomeri))
        ViewUtils.setImageWithGlide(this, Mapper.getLogo(universityInfo.Nomeri), image_university_logo)

        text_university_name.text = universityInfo.Saxeli
        info_university_name.setSubtitle(universityInfo.Saxeli)
        info_programa.setSubtitle(universityInfo.Nomeri)
        info_address.setSubtitle(universityInfo.Misamarti)
        info_phone.setSubtitle(universityInfo.Telefoni)
        info_email.setSubtitle(universityInfo.Email)
        info_website.setSubtitle(universityInfo.Site)
        text_more_info.text = universityInfo.Info
    }

    override fun startUniversityFacultiesActivity(university: String) {
        startActivity(
                UniversityFacultiesActivity.getStartIntent(
                        activity!!,
                        university,
                        universityId,
                        extractedPalette["vibrant"]!!.rgb
                )
        )
    }

    override fun makeToolbarColorfull() = toolbar.setBackgroundColor(extractedPalette["vibrant"]!!.rgb)

    override fun makeToolbarTransparent() = toolbar.setBackgroundColor(Color.TRANSPARENT)

    override fun isLogoVisible(): Boolean = image_university_logo.visibility == View.VISIBLE

    override fun showLogo() {
        image_university_logo.visibility = View.VISIBLE
    }

    override fun dismissLogo() {
        image_university_logo.visibility = View.GONE
    }

    override fun showToolbar() {
        toolbar.visibility = View.VISIBLE
    }

    override fun dismissToolbar() {
        toolbar.visibility = View.GONE
    }

    override fun animateLogoVisibility() {

    }

    override fun animateLogoInvisibility() {

    }

    private fun setupColorPalette() {
        button_faculties.setBorderColor(extractedPalette["lightVibrant"]!!.rgb)
        view_padding.setBackgroundColor(extractedPalette["vibrant"]!!.rgb)
        view_padding_border.setBackgroundColor(extractedPalette["lightVibrant"]!!.rgb)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            activity!!.window.statusBarColor = extractedPalette["lightVibrant"]!!.rgb
        }
    }

    private fun setupTypefaces() {
        button_faculties.typeface = fontFactory.tbc(activity!!)
        text_university_name.typeface = fontFactory.tbc(activity!!)
        text_more_info.typeface = fontFactory.tbc(activity!!) //setting custom type face to info textview
    }

    private fun Button.setBorderColor(borderColor: Int) {
        val drawable = GradientDrawable()
        drawable.shape = GradientDrawable.RECTANGLE
        drawable.cornerRadius = 9f
        drawable.setStroke(4, borderColor)
        drawable.setColor(Color.TRANSPARENT)
        this.setBackgroundDrawable(drawable)
    }

}