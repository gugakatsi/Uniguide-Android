package pimpify.gone

import org.junit.Before
import org.junit.Rule
import org.mockito.Mock
import org.mockito.junit.MockitoJUnit
import pimpify.gone.data.Interactors.local.FacultyDbInteractor.FacultyDbInteractor
import pimpify.gone.shared.Adapters.SubjectAdapter.SubjectAdapterHolderView
import pimpify.gone.shared.Adapters.SubjectAdapter.SubjectAdapterPresenter

/**
 * Created by desire-rawr on 11/20/17.
 */

class SubjectAdapterPresenterTest {
    private lateinit var presenter: SubjectAdapterPresenter
    @JvmField @Rule
    var mockitoRule = MockitoJUnit.rule()
    @Mock private lateinit var mockView: SubjectAdapterHolderView
    @Mock private lateinit var mockDb: FacultyDbInteractor

    @Before
    fun setup() {
       // presenter = SubjectAdapterPresenter("","")
    }

}
