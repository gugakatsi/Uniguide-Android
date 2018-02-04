package pimpify.gone

import com.nhaarman.mockito_kotlin.then
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.junit.MockitoJUnit
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyAdapterHolderView
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyAdapterPresenter

/**
 * Created by desire-rawr on 12/4/17.
 */
class FacultyAdapterPresenterTest {
    private lateinit var presenter: FacultyAdapterPresenter
    @JvmField @Rule
    var mockitoRule = MockitoJUnit.rule()
    @Mock private lateinit var mockView: FacultyAdapterHolderView
    @Mock private lateinit var mockDb: FacultyDbInteractor

    /* Fake data */
    val faculties = ArrayList<Faculty>()

    @Before
    fun setup() {
        val faculty = Faculty()
        faculty.Adgilebi = 0
        faculty.Adgilmdebareoba = "თბილისი"
        faculty.Akreditebuli = true
        faculty.Fakulteti = "რაღაცის ფაკულტეტი"
        faculty.Gadasaxadi = 2250
        faculty.Dafinanseba = true
        faculty.Kreditebi = 300
        faculty.Universiteti = "თსუ ან რავი"
        faculty.Programa = "0010101"
        faculties.add(faculty)

        presenter = FacultyAdapterPresenter(faculties)
        presenter.bind(mockView)
    }

    //@Test()
    fun test_on_bind_view_holder() {
        presenter.onBindViewHolder(0)
        then(mockView).should().setFacultyName(faculties[0].Fakulteti)
        then(mockView).should().setUniversityName(faculties[0].Universiteti)
    }

    @Test()
    fun test_get_rows_count() {
        assertEquals(faculties.size, presenter.getFacultiesRowCount())
    }

    @Test
    fun test_reset_data() {
        presenter.resetData(faculties)
        then(mockView).should().notifyDataUpdate()
    }

    @Test
    fun test_on_faculty_card_click_on_phone() {
        presenter.onFacultyCardClick(0, false)
        then(mockView).should().launchFacultyDetailActivity(faculties[0].Programa)
    }

    @Test
    fun test_on_faculty_card_click_on_tablet() {
        presenter.onFacultyCardClick(0, true)
        then(mockView).should().addFacultyFragment(faculties[0].Programa)
    }
}