package pimpify.gone

import com.nhaarman.mockito_kotlin.then
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.junit.MockitoJUnit
import pimpify.gone.ui.SubjectChooser.SubjectChooserPresenter
import pimpify.gone.ui.SubjectChooser.SubjectChooserView

/**
 * Created by desire-rawr on 11/18/17.
 */

class SubjectChooserPresenterTest {
    private lateinit var presenter: SubjectChooserPresenter
    @JvmField @Rule var mockitoRule = MockitoJUnit.rule()
    @Mock private lateinit var mockView: SubjectChooserView

    @Before
    fun setup() {
        presenter = SubjectChooserPresenter()
        presenter.bind(mockView)
    }

    @Test
    fun should_add_subject() {
        presenter.addSubject(false)
        then(mockView).should().showSpinner()
    }

    @Test
    fun should_hide_subject() {
        presenter.addSubject(true)
        then(mockView).should().dismissSpinner()
    }

    @Test
    fun should_start_result_activity_with_subjects() {
        presenter.onSubmit("","","",false)
        then(mockView).should().startResultActivity("", "", "")
    }
}
