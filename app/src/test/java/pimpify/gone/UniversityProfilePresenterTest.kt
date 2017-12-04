package pimpify.gone

import com.nhaarman.mockito_kotlin.then
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.junit.MockitoJUnit
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Interactors.local.UniversityDbInteractor.UniversityDbInteractor
import pimpify.gone.ui.UniversityProfile.UniversityProfilePresenter
import pimpify.gone.ui.UniversityProfile.UniversityProfileView

/**
 * Created by desire-rawr on 11/18/17.
 */
class UniversityProfilePresenterTest {
    private lateinit var presenter: UniversityProfilePresenter
    @JvmField @Rule
    var mockitoRule = MockitoJUnit.rule()
    @Mock private lateinit var mockView: UniversityProfileView
    @Mock private lateinit var mockDb: UniversityDbInteractor
    @Mock private lateinit var mockFacultyDb: FacultyDbInteractor

    @Before
    fun setup() {
        presenter = UniversityProfilePresenter(mockFacultyDb, mockDb)
        presenter.bind(mockView)
    }

    @Test
    fun test_if_setups_university_prof_view() {
        presenter.setupUniversityProfile("უნივერსიტეტი")
        then(mockView).should().setupUniversityProfileView(mockDb.getUniversityInfo("უნივერსიტეტი"))
    }

    //@Test
    fun test_university_logo_visibility() {

    }

    @Test
    fun test_if_toolbar_hides() {
        presenter.checkToolbarVisibility(true)
        then(mockView).should().showToolbar()
    }

    @Test
    fun test_if_toolbar_shows() {
        presenter.checkToolbarVisibility(false)
        then(mockView).should().dismissToolbar()
    }


}