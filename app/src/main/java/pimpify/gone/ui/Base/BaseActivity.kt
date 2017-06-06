package pimpify.gone.ui.Base

import android.os.Bundle
import android.support.v7.app.AppCompatActivity

/**
 * Created by el on 6/1/17.
 */
abstract class BaseActivity<T: BasePresenter<BaseView>> : AppCompatActivity() {

    private lateinit var presenter: T

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setupPresenter()
    }

    fun setupPresenter() {

    }
}