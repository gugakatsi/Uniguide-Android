package pimpify.gone.ui.PlaceHolder

import android.os.Bundle
import android.support.v4.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import pimpify.gone.R
import pimpify.gone.ui.Base.BaseFragment

/**
 * Created by desire-rawr on 11/13/17.
 */
class PlaceHolderFragment : BaseFragment() {

    private val placeHolderType: String by lazy {
        arguments!!.getString(ARGUMENT_PLACEHOLDER_TYPE)
    }

    companion object {
        /* PLACEHOLDER TYPES , can be replaced with Enums */
        val HOLDER_TYPE_EMPTY = "EMPTY"
        val HOLDER_TYPE_FULL = "FULL"
        val HOLDER_TYPE_NOT_FOUND = "NOT_FOUND"

        /* */
        private const val ARGUMENT_PLACEHOLDER_TYPE = "PLACEHOLDER_TYPE"

        fun newInstance(holderType: String): Fragment {
            val fragment = PlaceHolderFragment()
            fragment.arguments = Bundle().apply {
                putString(ARGUMENT_PLACEHOLDER_TYPE, holderType)
            }
            return fragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View = when (placeHolderType) {
        HOLDER_TYPE_EMPTY -> inflater.inflate(R.layout.fragment_place_holder_empty, container, false)
        HOLDER_TYPE_NOT_FOUND -> inflater.inflate(R.layout.fragment_placeholder_not_found, container, false)
        else -> inflater.inflate(R.layout.fragment_placeholder_not_found, container, false)
    }
}