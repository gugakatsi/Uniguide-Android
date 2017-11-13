package pimpify.gone.ui.PlaceHolder

import android.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import pimpify.gone.ui.Base.BaseFragment

/**
 * Created by desire-rawr on 11/13/17.
 */
class PlaceHolderFragment : BaseFragment() {

    private val placeHolderType: String by lazy {
        arguments.getString(ARGUMENT_PLACEHOLDER_TYPE)
    }

    companion object {
        private const val ARGUMENT_PLACEHOLDER_TYPE = "PLACEHOLDER_TYPE"

        fun newInstance(holderType: String): Fragment {
            val fragment = PlaceHolderFragment()
            fragment.arguments = Bundle().apply {
                putString(ARGUMENT_PLACEHOLDER_TYPE, holderType)
            }
            return fragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return super.onCreateView(inflater, container, savedInstanceState)
    }

}