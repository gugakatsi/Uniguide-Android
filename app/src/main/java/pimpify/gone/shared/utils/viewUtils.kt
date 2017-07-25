package pimpify.gone.shared.utils

import android.app.Activity
import android.content.Context
import android.graphics.Bitmap
import android.support.v7.widget.LinearLayoutManager
import android.support.v7.widget.RecyclerView
import android.view.View
import android.view.inputmethod.InputMethodManager
import pimpify.gone.shared.Adapters.FacultyListAdapter
import pimpify.gone.shared.Adapters.SubjectListAdapter


/**
 * Created by el on 5/9/17.
 */
object viewUtils {
    fun hideKeyboard(activity: Activity) {
        val inputMethodManager = activity.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        inputMethodManager.hideSoftInputFromWindow(activity.window.decorView.windowToken, 0)
    }

    fun getScreenShot(view: View): Bitmap {
        val screenView = view.rootView
        screenView.isDrawingCacheEnabled = true

        val bitmap = Bitmap.createBitmap(screenView.drawingCache)
        screenView.isDrawingCacheEnabled = false

        return bitmap
    }

    fun setupRecyclerView(context: Context,facultyListAdapter: FacultyListAdapter,
                          recyclerView: RecyclerView) {
        recyclerView.layoutManager = LinearLayoutManager(context);
        recyclerView.adapter = facultyListAdapter;
        recyclerView.setHasFixedSize(true);
    }

    /* TODO */
    fun setupRecyclerView(context: Context,facultyListAdapter: SubjectListAdapter,
                          recyclerView: RecyclerView) {
        recyclerView.layoutManager = LinearLayoutManager(context);
        recyclerView.adapter = facultyListAdapter;
        recyclerView.setHasFixedSize(true);
    }
}