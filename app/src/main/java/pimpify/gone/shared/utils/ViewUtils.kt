package pimpify.gone.shared.utils

import android.app.Activity
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.support.v4.app.Fragment
import android.support.v7.widget.LinearLayoutManager
import android.support.v7.widget.RecyclerView
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.ImageView
import com.bumptech.glide.Glide
import pimpify.gone.shared.Adapters.FacultyAdapter.FacultyListAdapter


/**
 * Created by el on 5/9/17.
 */
object ViewUtils {

    fun hideKeyboard(activity: Activity) {
        val inputMethodManager = activity.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        inputMethodManager.hideSoftInputFromWindow(activity.window.decorView.windowToken, 0)
    }

    fun setImageWithGlide(activity: Activity, image: Int, imageView: ImageView) {
        Glide.with(activity)
                .load(image)
                .into(imageView)
    }

    fun setImageWithGlide(fragment: Fragment, image: Int, imageView: ImageView) {
        Glide.with(fragment)
                .load(image)
                .into(imageView)
    }

    /* */
    fun setupRecyclerView(context: Context,
                          facultyListAdapter: FacultyListAdapter,
                          recyclerView: RecyclerView) {
        recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = facultyListAdapter
            setHasFixedSize(true)
        }
    }

}