package pimpify.gone.ui.StaticPages


import android.os.Bundle
import android.app.Fragment
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import pimpify.gone.R
import mehdi.sakout.aboutpage.AboutPage
import mehdi.sakout.aboutpage.Element
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetailFragment


/*
 *  About app static activity
 */
class AboutAppFragment : Fragment() {

    companion object {
        fun newInstance() = FacultyDetailFragment()
    }

    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {

        val footerElement = Element().setTitle(getString(R.string.footer_text))
                                     .setGravity(Gravity.LEFT)
        val versionElement = Element().setTitle("v 1.0 ბეტა")

        /* TODO convert website and those values to res */
        return AboutPage(activity.baseContext)
                    .setCustomFont("fonts/tbc.ttf")
                    .isRTL(false)
                    .setImage(R.drawable.ic_uniguide_logo)
                    .setDescription(getString(R.string.about))
                    .addGroup("აპლიკაციის ვერსია")
                    .addItem(versionElement)
                    .addGroup(getString(R.string.contact_us))
                    .addEmail("support@uniguide.ge","ელ-ფოსტა")
                    .addWebsite("https://www.uniguide.ge/", getString(R.string.about_website))
                    .addFacebook("the.uniguide", getString(R.string.about_facebook))
                    .addTwitter("UniguideApp", getString(R.string.about_twitter))
                    .addPlayStore("com.ideashower.readitlater.pro", getString(R.string.about_play_store))
                    .addInstagram("uniguideApp", getString(R.string.about_instagram))
                    .addItem(footerElement)
                    .create()
    }

}
