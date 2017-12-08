package pimpify.gone

import com.nhaarman.mockito_kotlin.then
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.junit.MockitoJUnit
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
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

    @Before
    fun setup() {
        presenter = FacultyDetailPresenter(mockDb)
        presenter.bind(mockView)
    }

    @Test
    fun should_start_compare_points_activity() {
        presenter.onCompareScoreClicked("0010101")
        then(mockView).should().startComparePointsActivity("0010101")
    }

    @Test
    fun should_start_uni_profile_activity() {
        presenter.onUniProfileClicked("0010101")
        then(mockView).should().startUniversityProfileActivity("001")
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