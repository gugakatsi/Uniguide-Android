package pimpify.gone

import com.nhaarman.mockito_kotlin.mock
import com.nhaarman.mockito_kotlin.then
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.junit.MockitoJUnit
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.ui.FacultyDetail.FacultyDetailPresenter
import pimpify.gone.ui.FacultyDetail.FacultyDetailView

/**
 * Created by desire-rawr on 11/18/17.
 */
class FacultyDetailPresenterTest {
    private lateinit var presenter: FacultyDetailPresenter
    @JvmField @Rule var mockitoRule = MockitoJUnit.rule()
    @Mock private lateinit var mockView: FacultyDetailView
    @Mock private lateinit var mockDb: FacultyDbInteractor

    private  var faculty: Faculty = Faculty().apply {
        Adgilebi = 0
        Adgilmdebareoba = "თბილისი"
        Akreditebuli = true
        Fakulteti = "რაღაცის ფაკულტეტი"
        Gadasaxadi = 2250
        Dafinanseba = true
        Kreditebi = 300
        Universiteti = "თსუ ან რავი"
        Programa = "0010101"
    }

    @Before
    fun setup() {
        presenter = FacultyDetailPresenter(mockDb)
        presenter.bind(mockView)
    }

    @Test
    fun should_add_to_favorite() {
        presenter.addOrRemoveFromFavorites(faculty)
        then(mockDb).should().addToFavorite(faculty.Programa)
        then(mockView).should().setRemoveButton()
    }

    @Test
    fun should_remove_from_favorite() {
        faculty.isFavorite = true
        presenter.addOrRemoveFromFavorites(faculty)
        then(mockDb).should().removeFromFavorite(faculty.Programa)
        then(mockView).should().setAddButton()
    }

    @Test
    fun should_show_remove_button() {
        presenter.checkFavoriteButton(faculty)
        then(mockView).should().setAddButton()
    }

    @Test
    fun should_show_delete_button() {
        faculty.isFavorite = true
        presenter.checkFavoriteButton(faculty)
        then(mockView).should().setRemoveButton()
    }

    @Test
    fun should_setup_faculty_view() {
        presenter.setupFacultyView(faculty)
        then(mockView).should().displayFacultyInfo(faculty)
    }

    @Test
    fun should_start_compare_points_activity() {
        presenter.onCompareScoreClicked(faculty)
        then(mockView).should().startComparePointsActivity(faculty.Programa)
    }

    @Test
    fun should_start_uni_profile_activity() {
        presenter.onUniProfileClicked(faculty)
        then(mockView).should().startUniversityProfileActivity(faculty.id())
    }

    @Test
    fun should_hide_toolbar() {
        presenter.checkToolbarVisibility(false)
        then(mockView).should().dismissToolbar()
    }

    @Test
    fun should_show_toolbar() {
        presenter.checkToolbarVisibility(true)
        then(mockView).should().showToolbar()
    }

    @Test
    fun should_show_university_button() {
        presenter.checkUniversityButtonVisibility(true)
        then(mockView).should().showUniversityButton()
    }

    @Test
    fun should_hide_university_button() {
        presenter.checkUniversityButtonVisibility(false)
        then(mockView).should().dismissUniversityButton()
    }

}