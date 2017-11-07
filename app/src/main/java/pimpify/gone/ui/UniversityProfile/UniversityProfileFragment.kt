package pimpify.gone.ui.UniversityProfile

import android.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.fragment_university_profile.*
import pimpify.gone.R
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.data.Interactors.local.UniversityDbInteractor.UniversityDbInteractorImpl
import pimpify.gone.data.Models.University
import pimpify.gone.shared.mappers.Mapper
import pimpify.gone.shared.utils.fontFactory

/**
 * Created by desire-rawr on 11/2/17.
 */
class UniversityProfileFragment : Fragment(),UniversityProfileView {

    private lateinit var presenter: UniversityProfilePresenter

    private lateinit var universityName: String
    private var launchedFromActivity: Boolean = false

    companion object {
        private const val ARGUMENT_UNIVERSITY_NAME = "UNIVERSITY_NAME"
        private const val ARGUMENT_LAUNCHED_FROM_ACTIVITY = "LAUNCHED_FROM_ACTIVITY"

        fun newInstance(universityName: String,launchedFromActivity: Boolean) : Fragment {
            val fragment = UniversityProfileFragment()
            fragment.arguments = Bundle().apply {
                putString(ARGUMENT_UNIVERSITY_NAME,universityName)
                putBoolean(ARGUMENT_LAUNCHED_FROM_ACTIVITY,launchedFromActivity)
            }
            return fragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View
            = inflater.inflate(R.layout.fragment_university_profile, container, false)

    override fun onViewCreated(view: View?, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupPresenter()
        getBundleData()

        presenter.checkToolbarVisibility(launchedFromActivity)
        presenter.setupUniversityProfile(universityName)

        toolbar.setNavigationOnClickListener {
            activity.onBackPressed()
        }

        appBar.addOnOffsetChangedListener { appBarLayout,verticalOffSet ->
            presenter.checkLogoVisibility(appBarLayout.totalScrollRange,verticalOffSet)
        }

        button_faculties.setOnClickListener {
            // TODO get all faculties by university
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = UniversityProfilePresenter(FacultyDbInteractorImpl(),UniversityDbInteractorImpl())
        presenter.bind(this)
    }

    override fun setupUniversityProfileView(universityInfo: University) {
        image_university.setImageResource(Mapper.getBackgroundImage(universityInfo.Nomeri))
        image_university_logo.setImageResource(Mapper.getLogo(universityInfo.Nomeri))

        text_university_name.text = universityInfo.Saxeli
        info_university_name.setSubtitle(universityInfo.Saxeli)
        info_programa.setSubtitle(universityInfo.Nomeri)
        info_address.setSubtitle(universityInfo.Misamarti)
        info_phone.setSubtitle(universityInfo.Telefoni)
        info_email.setSubtitle(universityInfo.Email)
        info_website.setSubtitle(universityInfo.Site)
        text_more_info.text = universityInfo.Info

        button_faculties.typeface = fontFactory.tbc(activity)
        text_university_name.typeface = fontFactory.tbc(activity)
        text_more_info.typeface = fontFactory.tbc(activity) //setting custom type face to info textview , TODO
    }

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

    private fun getBundleData() {
        universityName = arguments.getString(ARGUMENT_UNIVERSITY_NAME)
        launchedFromActivity = arguments.getBoolean(ARGUMENT_LAUNCHED_FROM_ACTIVITY)
    }

}