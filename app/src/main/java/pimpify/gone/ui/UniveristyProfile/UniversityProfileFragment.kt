package pimpify.gone.ui.UniveristyProfile

import android.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import pimpify.gone.R
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractorImpl
import pimpify.gone.data.Interactors.local.UniversityDbInteractor.UniversityDbInteractorImpl

/**
 * Created by desire-rawr on 11/2/17.
 */
class UniversityProfileFragment : Fragment(),UniversityProfileView {

    private lateinit var presenter: UniversityProfilePresenter

    companion object {
        private const val ARGUMENT_UNIVERSITY_NAME = "UNIVERSITY_NAME"
        private const val ARGUMENT_LAUNCHED_FROM_ACTIVITY = "LAUNCHED_FROM_ACTIVITY"

        fun newInstance(universityName: String,launchedFromActivity: Boolean) : Fragment {
            val fragment = UniversityProfileFragment()
            fragment.arguments = Bundle().apply {
                putString(ARGUMENT_UNIVERSITY_NAME,universityName)
                putBoolean(ARGUMENT_LAUNCHED_FROM_ACTIVITY,launchedFromActivity)
            }
            return fragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View
            = inflater.inflate(R.layout.fragment_university_profile, container, false)

    override fun onViewCreated(view: View?, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = UniversityProfilePresenter(FacultyDbInteractorImpl(),UniversityDbInteractorImpl())
        presenter.bind(this)
    }

    private fun getBundleData() {

    }

}