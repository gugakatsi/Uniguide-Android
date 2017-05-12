package pimpify.gone.ui.SubjectChooser


import android.os.Bundle
import android.support.v4.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import pimpify.gone.R


/**
 * A simple [Fragment] subclass.
 */
class SubjectChooser : Fragment() {


    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        return inflater?.inflate(R.layout.fragment_subject_chooser, container, false)
    }

    //        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase))
}
