package pimpify.gone

import com.nhaarman.mockito_kotlin.any
import com.nhaarman.mockito_kotlin.then
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.junit.MockitoJUnit
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.ui.Favorite.FavoritePresenter
import pimpify.gone.ui.Favorite.FavoriteView

/**
 * Created by desire-rawr on 11/18/17.
 */
class FavoritePresenterTest {
    private lateinit var presenter: FavoritePresenter
    @JvmField @Rule var mockitoRule = MockitoJUnit.rule()
    @Mock private lateinit var mockView: FavoriteView
    @Mock private lateinit var mockDb: FacultyDbInteractor

    @Before
    fun setup() {
        presenter = FavoritePresenter(mockDb)
        presenter.bind(mockView)
    }

    //@Test
    fun should_setup_recyclerview_on_get_faculties() {
        presenter.getFavoriteFaculties()
        //then(mockView).should().setupRecyclerView(any())
    }

    @Test
    fun should_not_share_content() {
        presenter.share(0, false)
        then(mockView).should().showError("ფავორიტები ცარიელია")
    }

    @Test
    fun should_request_permission_on_share() {
        presenter.share(1, false)
        then(mockView).should().requestUriPermission()
    }

    @Test
    fun should_share_content() {
        presenter.share(1, true)
        then(mockView).should().startShareIntent(mockView.takeSnapShot())
    }

}