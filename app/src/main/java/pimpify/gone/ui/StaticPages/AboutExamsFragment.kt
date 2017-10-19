package pimpify.gone.ui.StaticPages

import android.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import pimpify.gone.R

/**
 * Created by zoolander on 10/18/17.
 */
class AboutExamsFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater?,
                              container: ViewGroup?,
                              savedInstanceState: Bundle?): View?
            = inflater!!.inflate(R.layout.fragment_exams, container, false)

}