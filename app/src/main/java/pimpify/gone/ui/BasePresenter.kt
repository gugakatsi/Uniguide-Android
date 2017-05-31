package pimpify.gone.ui

/**
 * Created by el on 5/30/17.
 */
interface BasePresenter {
    fun <T> bind(view: T)
    fun unbind()
}