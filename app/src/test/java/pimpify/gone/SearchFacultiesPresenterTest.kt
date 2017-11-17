package pimpify.gone

import com.nhaarman.mockito_kotlin.then
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.junit.MockitoJUnit
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.ui.SearchFaculties.SearchFacultyPresenter
import pimpify.gone.ui.SearchFaculties.SearchFacultyView

/**
 * Created by desire-rawr on 11/18/17.
 */
class SearchFacultiesPresenterTest {
    private lateinit var presenter: SearchFacultyPresenter
    @JvmField @Rule
    var mockitoRule = MockitoJUnit.rule()
    @Mock private lateinit var mockView: SearchFacultyView
    @Mock private lateinit var mockDb: FacultyDbInteractor

    @Before
    fun setup() {
        presenter = SearchFacultyPresenter(mockDb)
        presenter.bind(mockView)
    }

    @Test
    fun should_show_error_on_less_than_seven_character_id() {
        presenter.findFaculty("123456")
        then(mockView).should().showError("პროგრამის ნომერი უნდა იყოს 7 ნიშნა")
    }
}