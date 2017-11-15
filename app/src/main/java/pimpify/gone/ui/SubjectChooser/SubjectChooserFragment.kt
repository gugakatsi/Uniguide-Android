package pimpify.gone.ui.SubjectChooser


import android.app.Fragment
import android.os.Bundle
import android.support.design.widget.Snackbar
import android.support.v4.content.ContextCompat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.fragment_subject_chooser.*
import kotlinx.android.synthetic.main.fragment_subject_chooser.view.*
import pimpify.gone.R
import pimpify.gone.shared.Adapters.SpinnerAdapter
import pimpify.gone.ui.SubjectChooseResult.SubjectChooseResultActivity


/**
 * A simple [Fragment] subclass.
 */
class SubjectChooserFragment : Fragment(),SubjectChooserView {

    private lateinit var presenter: SubjectChooserPresenter

    companion object {
        fun newInstance(): Fragment = SubjectChooserFragment()
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View?
            = inflater.inflate(R.layout.fragment_subject_chooser, container, false)

    override fun onViewCreated(view: View?, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupSpinners()
        setupPresenter()

        button_add_subject.setOnClickListener {
            presenter.addSubject(isSpinnerVisible())
        }

        button_submit.setOnClickListener {
            presenter.onSubmit(getSubject(), getSubjectAdditional(), getForeignSubject(), isSpinnerVisible())
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = SubjectChooserPresenter()
        presenter.bind(this)
    }

    override fun getSubject() = spinner_elective_subject.selectedItem.toString()

    override fun getSubjectAdditional() = view?.spinner_additional_subject?.selectedItem.toString()

    override fun getForeignSubject() = view?.spinner_foreign?.selectedItem.toString()

    override fun isSpinnerVisible() = spinner_additional_subject.visibility == View.VISIBLE

    override fun showSpinner() {
        spinner_additional_subject.visibility = View.VISIBLE
        changeButton(R.string.action_remove_subject,R.drawable.ic_delete_cross)
    }

    override fun dismissSpinner() {
        spinner_additional_subject.visibility = View.GONE
        changeButton(R.string.action_add_subject,R.drawable.ic_plus_resized)
    }

    override fun showError(message: String)
            =  Snackbar.make(container, message, Snackbar.LENGTH_INDEFINITE)
                       .setAction("OK",{})
                       .show()

    override fun startResultActivity(subject: String, additionalSubject: String, foreign: String) {
        val intent  = SubjectChooseResultActivity.getStartIntent(view.context, subject, additionalSubject, foreign)
        startActivity(intent)
    }

    private fun changeButton(title: Int, icon: Int) {
        button_add_subject.text = getString(title)
        button_add_subject.setCompoundDrawablesWithIntrinsicBounds((ContextCompat.getDrawable(view.context,icon)),null,null,null)
    }

    private fun setupSpinners() {
        val adapterGeorgian = SpinnerAdapter(activity, R.layout.item_spinner_gray, R.array.georgian)
        val adapterUnarebi = SpinnerAdapter(activity, R.layout.item_spinner_gray, R.array.unarebi)
        val adapterForeign= SpinnerAdapter(activity, R.layout.item_spinner_gray, R.array.foreign)
        val adapterElectiveSubject = SpinnerAdapter(activity, R.layout.item_spinner_gray, R.array.elective_subject)

        spinner_native_georgian.adapter = adapterGeorgian
        spinner_unarebi.adapter = adapterUnarebi
        spinner_foreign.adapter = adapterForeign
        spinner_elective_subject.adapter = adapterElectiveSubject
        spinner_additional_subject.adapter = adapterElectiveSubject
    }
}
