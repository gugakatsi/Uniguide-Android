package pimpify.gone.ui.SubjectChooseResult

import android.content.Context
import android.content.Intent
import android.support.v7.app.AppCompatActivity
import android.os.Bundle

import pimpify.gone.R

class SubjectChooseResult : AppCompatActivity(),SubjectChooseResultView {
    private val SUBJECT = "Subject"
    private val EXTRA_SUBJECT = "additional_Subject"

    fun getStartIntent(context: Context,subject: String,additionalSubject: String): Intent {
        return Intent(context,this::class.java)
                .putExtra(SUBJECT,subject)
                .putExtra(EXTRA_SUBJECT,additionalSubject)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_subject_choose_result)
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}
