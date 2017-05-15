package pimpify.gone.ui.SubjectChooser


import android.os.Bundle
import android.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.fragment_subject_chooser.*

import pimpify.gone.R
import pimpify.gone.data.Interactors.DatabaseInteractorImpl
import pimpify.gone.shared.Adapters.SpinnerAdapter


/**
 * A simple [Fragment] subclass.
 */
class SubjectChooser : Fragment(),SubjectChooserView {

    private lateinit  var presenter: SubjectChooserPresenter


    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val view = inflater?.inflate(R.layout.fragment_subject_chooser, container, false)

        setupSpinners()
        setupPresenter()

        return view
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    fun setupPresenter() {
        val databaseInteractor = DatabaseInteractorImpl()
        presenter = SubjectChooserPresenter(databaseInteractor)
        presenter.bind(this)
    }

    fun setupSpinners() {
        val adapter_georgian = SpinnerAdapter(activity,R.layout.item_spinner,R.array.georgian)
        val adapter_unarebi = SpinnerAdapter(view!!.context,R.layout.item_spinner,R.array.unarebi)
        val adapter_foreign = SpinnerAdapter(view!!.context,R.layout.item_spinner,R.array.foreign)
        val adapter_elective_subject = SpinnerAdapter(view!!.context,R.layout.item_spinner,R.array.elective_subject)

        spinner_native_georgian.adapter = adapter_georgian
        spinner_unarebi.adapter = adapter_unarebi
        spinner_foreign.adapter = adapter_foreign
        spinner_elective_subject.adapter = adapter_elective_subject
    }

    override fun showError() {
        //Show snackbar for error
    }

    override fun getSubject(): String {
        return spinner_elective_subject.selectedItem.toString()
    }

    override fun getSubjectAdditional(): String {
        return spinner_additional_subject.selectedItem.toString()
    }

    override fun showSpinner() {
        spinner_additional_subject.visibility = View.VISIBLE
    }

    override fun dismissSpinner() {
        spinner_additional_subject.visibility = View.GONE
    }

    override fun submit() {

    }

    //        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase))
}
