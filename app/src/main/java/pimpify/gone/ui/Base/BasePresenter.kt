package pimpify.gone.ui.Base

/**
 * Created by el on 5/30/17.
 */
interface BasePresenter<T: BaseView> {

    fun bind(view: T)

    fun unbind()

}