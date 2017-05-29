package pimpify.gone.ui.SubjectChooser


import android.os.Bundle
import android.app.Fragment
import android.content.Context
import android.support.design.widget.Snackbar
import android.support.v4.content.ContextCompat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Spinner
import kotlinx.android.synthetic.main.fragment_subject_chooser.*
import kotlinx.android.synthetic.main.fragment_subject_chooser.view.*


import pimpify.gone.R
import pimpify.gone.data.Interactors.DatabaseInteractorImpl
import pimpify.gone.shared.Adapters.SpinnerAdapter
import pimpify.gone.ui.SubjectChooseResult.SubjectChooseResult


/**
 * A simple [Fragment] subclass.
 */
class SubjectChooser : Fragment(),SubjectChooserView {

    private lateinit var presenter: SubjectChooserPresenter

    /* fix it later */
 //     lateinit  var spinner_georgian: Spinner
//    lateinit  var spinner_unarebi_: Spinner
//    lateinit  var spinner_foreign_: Spinner
//    lateinit  var spinner_elective: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val view = inflater!!.inflate(R.layout.fragment_subject_chooser, container, false)

        setupSpinners(view)
        setupPresenter()

        view?.button_add_subject?.setOnClickListener {
            presenter.addSubject()
        }

        return view
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    fun setupPresenter() {
        presenter = SubjectChooserPresenter()
        presenter.bind(this)
    }

    fun setupSpinners(mView: View) {
//        val spinner_georgian = mView.findViewById(R.id.spinner_native_georgian) as Spinner
//        val spinner_unarebi_ = mView.findViewById(R.id.spinner_unarebi) as Spinner
//        val spinner_foreign_ = mView.findViewById(R.id.spinner_foreign) as Spinner
//        val spinner_elective = mView.findViewById(R.id.spinner_elective_subject) as Spinner

        println("HELLO : "+view?.spinner_elective_subject)

        val adapter_georgian = SpinnerAdapter(mView.context,R.layout.item_spinner,R.array.georgian)
        val adapter_unarebi = SpinnerAdapter(mView.context,R.layout.item_spinner,R.array.unarebi)
        val adapter_foreign = ArrayAdapter.createFromResource(mView.context,android.R.layout.simple_list_item_1,R.array.foreign)
        val adapter_elective_subject = SpinnerAdapter(mView.context,R.layout.item_spinner,R.array.elective_subject)

        view?.spinner_native_georgian?.adapter = adapter_georgian
        view?.spinner_unarebi?.adapter = adapter_unarebi
        view?.spinner_foreign?.adapter = adapter_foreign
        view?.spinner_elective_subject?.adapter = adapter_elective_subject
    }

    override fun getSubject(): String = spinner_elective_subject.selectedItem.toString()

    override fun getSubjectAdditional(): String = spinner_additional_subject.selectedItem.toString()

    override fun getForeignSubject(): String = spinner_foreign.selectedItem.toString()

    override fun isSpinnerVisible(): Boolean = spinner_additional_subject.visibility == View.VISIBLE

    override fun showSpinner() {
        spinner_additional_subject.visibility = View.VISIBLE
        changeButton(R.string.action_remove_subject,R.drawable.ic_add_circle)
    }

    override fun dismissSpinner() {
        spinner_additional_subject.visibility = View.GONE
        changeButton(R.string.action_add_subject,R.drawable.ic_add_circle)
    }

    fun changeButton(title: Int,icon: Int) {
        button_add_subject.text = getString(title)
        button_add_subject.setCompoundDrawables((ContextCompat.getDrawable(view.context,icon)),null,null,null)
    }

    override fun showError(message: String) {
        val snackbar = Snackbar.make(container,message,Snackbar.LENGTH_INDEFINITE)
        snackbar.setAction("OK",{})
        snackbar.show()
    }

    override fun startResultActivity(subject: String,additionalSubject: String) {
        val intent  = SubjectChooseResult().getStartIntent(view.context,subject,additionalSubject)
        startActivity(intent)
    }
}
