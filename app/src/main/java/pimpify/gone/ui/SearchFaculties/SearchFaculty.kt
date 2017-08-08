package pimpify.gone.ui.SearchFaculties


import android.app.Fragment
import android.os.Bundle
import android.text.InputType
import android.view.*
import com.afollestad.materialdialogs.MaterialDialog
import pimpify.gone.R
import pimpify.gone.shared.utils.dialogFactory
import pimpify.gone.ui.FacultyDetail.Fragment.FacultyDetail_Fragment


/**
 * A simple [Fragment] subclass.
 */
class SearchFaculty : Fragment(),SearchFacultyView {

    lateinit var presenter: SearchFacultyPresenter

    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? = inflater?.inflate(R.layout.fragment_search_faculty, container, false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onViewCreated(view: View?, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupPresenter()

        showSearchDialog()
    }

    override fun onCreateOptionsMenu(menu: Menu?, inflater: MenuInflater?) {
        inflater?.inflate(R.menu.menu_search, menu)
        super.onCreateOptionsMenu(menu,inflater);
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.unbind()
    }

    override fun setupPresenter() {
        presenter = SearchFacultyPresenter()
        presenter.bind(this)
    }

    /* TODO DRY OUT THIS */
    override fun setFragment(facultyId: String) {
        fragmentManager.beginTransaction()
                .replace(R.id.item_detail_container, FacultyDetail_Fragment.newInstance(facultyId))
                .commit()
    }

    /* TODO DRY THIS TOO */
    override fun showError(message: String) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    fun showSearchDialog() {
        dialogFactory.inputDialog(activity,
            "ჩაწერე პროგრამის ნომერი",
            InputType.TYPE_CLASS_NUMBER)
                .positiveText("n")
                .negativeText("k")
                .inputRange(7,7)
                .input("","0010101", { _, input -> presenter.findFaculty(input.toString())  })
                .show()
    }
}
