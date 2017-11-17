package pimpify.gone

import com.nhaarman.mockito_kotlin.then
import org.mockito.Mock
import org.mockito.junit.MockitoJUnit
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import pimpify.gone.data.Interactors.remote.FirebaseInteractor
import pimpify.gone.ui.ComparePoints.ComparePointsPresenter
import pimpify.gone.ui.ComparePoints.ComparePointsView

/**
 * Created by desire-rawr on 11/18/17.
 */
public class ComparePointsPresenterTest {
    private lateinit var presenter: ComparePointsPresenter
    @JvmField @Rule var mockitoRule = MockitoJUnit.rule()
    @Mock private lateinit var mockView: ComparePointsView
    @Mock private lateinit var mockFirebase: FirebaseInteractor

    @Before
    fun setup() {
        presenter = ComparePointsPresenter(mockFirebase)
        presenter.bind(mockView)
    }

    @Test
    fun test_fetch_scores_on_network_error() {
        presenter.fetchScores("0010101", false)
        then(mockView).should().showError("ინტერნეტთან კავშირი არ არის")
    }

    @Test
    fun test_fetch_scores_on_network_success() {
        presenter.fetchScores("0010101", true)
        then(mockView).should().showProgressDialog("იტვირთება ქულები...")
    }

}