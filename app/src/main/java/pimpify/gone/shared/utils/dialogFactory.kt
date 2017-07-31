package pimpify.gone.shared.utils

import android.content.Context
import android.graphics.Color
import android.text.InputType
import com.afollestad.materialdialogs.MaterialDialog

/**
 * Created by el on 5/9/17.
 */
object dialogFactory {
    /* TODO extract to R.string */
    private val POSITIVE_ANSWER = "OK"
    private val NEGATIVE_ANSWER = ""
    private val CONFIRMATION_ANSWER = "კი"
    private val REFUSING_ANSWER = "არა"

    private val NETWORK_ERROR_TITLE = ""
    private val TRY_AGAIN = ""

    private val DELETE_TITLE = ""

    fun successDialog(context: Context,title: String) =  MaterialDialog.Builder(context)
                                                                .title(title)
                                                                .positiveText(POSITIVE_ANSWER)
                                                                .typeface(fontFactory.dejavuBold(context),fontFactory.dejavuBold(context))

    fun errorDialog(context: Context,title: String) = MaterialDialog.Builder(context)
                                                            .title(title)
                                                            .titleColor(Color.RED)
                                                            .positiveColor(Color.BLACK)
                                                            .negativeColor(Color.BLACK)

    fun confirmationDialog(context: Context,title: String) = MaterialDialog.Builder(context)
                                                            .title(title)
                                                            .positiveText(CONFIRMATION_ANSWER)
                                                            .negativeText(REFUSING_ANSWER)

    fun inputDialog(context: Context,
                    title: String,
                    inputType: Int) = MaterialDialog.Builder(context)
                                            .title(title)
                                            .inputType(inputType)

    fun progressDialog() {

    }
}