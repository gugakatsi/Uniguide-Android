package pimpify.gone.ui.StaticPages

import android.os.Bundle
import android.support.v4.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import mehdi.sakout.aboutpage.AboutPage
import pimpify.gone.R

/**
 * Created by zoolander on 10/18/17.
 */
class AboutExamsFragment : Fragment() {

    companion object {
        fun newInstance(): Fragment = AboutExamsFragment()
    }

    override fun onCreateView(inflater: LayoutInflater?,
                              container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        return AboutPage(activity.baseContext)
                .setCustomFont("fonts/tbc.ttf")
                .isRTL(false)
                .setImage(R.drawable.ic_naec)
                .setDescription(getString(R.string.about_exams))
                .addGroup("დამატებითი ინფო")
                .addEmail("pr@naec.ge","ელ-ფოსტა")
                .addWebsite("https://www.naec.ge/", "ვებ-გვერდი")
                .addFacebook("www.naec.ge", "facebook გვერდი")
                .create()
    }
}