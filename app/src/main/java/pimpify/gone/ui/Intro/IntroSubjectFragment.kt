package pimpify.gone.ui.Intro

import agency.tango.materialintroscreen.SlideFragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.fragment_intro_subject_slide.*
import pimpify.gone.R
import pimpify.gone.shared.utils.fontFactory

/**
 * Created by desire-rawr on 11/26/17.
 */
class IntroSubjectFragment : SlideFragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View?
            = inflater.inflate(R.layout.fragment_intro_subject_slide, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupTypeFaces()
    }

    override fun backgroundColor(): Int = R.color.primary

    override fun buttonsColor(): Int = R.color.accent

    private fun setupTypeFaces() {
        text_title.typeface = fontFactory.tbc(context!!)
        text_description.typeface = fontFactory.tbc(context!!)
    }
}