package pimpify.gone.shared.utils

import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.text.InputType
import com.afollestad.materialdialogs.MaterialDialog

/**
 * Created by el on 5/9/17.
 */
object dialogFactory {
    /* TODO extract to R.string */
    private const val POSITIVE_ANSWER = "OK"
    private const val NEGATIVE_ANSWER = ""
    private const val CONFIRMATION_ANSWER = "კი"
    private const val REFUSING_ANSWER = "არა"

    private const val NETWORK_ERROR_TITLE = ""
    private const val TRY_AGAIN = ""

    private const val DELETE_TITLE = ""

    fun successDialog(context: Context,title: String): MaterialDialog.Builder =  MaterialDialog.Builder(context)
                                                                                    .title(title)
                                                                                    .positiveText(POSITIVE_ANSWER)
                                                                                    .typeface(fontFactory.dejavuBold(context),fontFactory.dejavuBold(context))

    fun errorDialog(context: Context,title: String,onPositiveClick: () -> Unit = {}): MaterialDialog.Builder = MaterialDialog.Builder(context)
                                                                                                                .title(title)
                                                                                                                .titleColor(Color.BLACK)
                                                                                                                .positiveColor(Color.rgb(33,200,255))
                                                                                                                .negativeColor(Color.BLUE)
                                                                                                                .positiveText(POSITIVE_ANSWER)
                                                                                                                .onPositive { _, _ ->  onPositiveClick }

    fun confirmationDialog(context: Context,title: String): MaterialDialog.Builder = MaterialDialog.Builder(context)
                                                                                        .title(title)
                                                                                        .positiveText(CONFIRMATION_ANSWER)
                                                                                        .negativeText(REFUSING_ANSWER)

    fun inputDialog(context: Context,
                    title: String,
                    inputType: Int): MaterialDialog.Builder = MaterialDialog.Builder(context)
                                                                .title(title)
                                                                .inputType(inputType)

    fun progressDialog(context: Context,title: String): ProgressDialog = ProgressDialog.show(context, "dialog title", "dialog message", true)

}