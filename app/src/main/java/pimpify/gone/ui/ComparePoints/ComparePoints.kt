package pimpify.gone.ui.ComparePoints


import android.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import pimpify.gone.R


/**
 * A simple [Fragment] subclass.
 */
class ComparePoints : Fragment() {

    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        return inflater?.inflate(R.layout.fragment_compare_points, container, false)
    }

}
