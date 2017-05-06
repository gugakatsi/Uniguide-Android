package pimpify.gone.ui.FacultyDetail.Fragment


import android.os.Bundle
import android.support.v4.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import pimpify.gone.R


/**
 * A simple [Fragment] subclass.
 */
class FacultyDetail_Fragment : Fragment() {


    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        return inflater?.inflate(R.layout.fragment_faculty_detail_, container, false)
    }

}
