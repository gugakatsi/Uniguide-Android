package pimpify.gone.ui.SearchFaculties


import android.os.Bundle
import android.support.v4.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import pimpify.gone.R


/**
 * A simple [Fragment] subclass.
 */
class SearchFaculty : Fragment() {


    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        return inflater?.inflate(R.layout.fragment_search_faculty, container, false)
    }

}
