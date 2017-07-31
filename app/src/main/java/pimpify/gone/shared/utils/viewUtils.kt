package pimpify.gone.shared.utils

import android.app.Activity
import android.app.Fragment
import android.app.FragmentManager
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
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


    fun getScreenShot(recyclerView: RecyclerView): Bitmap {
        val adapter = recyclerView.adapter

        val size = if (adapter.itemCount >= 10) 10 else adapter.itemCount
        val holder = recyclerView.adapter.createViewHolder(recyclerView, 0)

        adapter.onBindViewHolder(holder, 0)
        holder.itemView.measure(View.MeasureSpec.makeMeasureSpec(recyclerView.width, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED))
        holder.itemView.layout(0, 0, holder.itemView.measuredWidth, holder.itemView.measuredHeight)

        val bigBitmap = Bitmap.createBitmap(recyclerView.measuredWidth,
                holder.itemView.measuredHeight * size,
                Bitmap.Config.ARGB_8888)

        val bigCanvas = Canvas(bigBitmap)
        bigCanvas.drawColor(Color.WHITE)
        val paint = Paint()

        var iHeight = 0f
        holder.itemView.isDrawingCacheEnabled = true
        holder.itemView.buildDrawingCache()

        bigCanvas.drawBitmap(holder.itemView.drawingCache, 0f, iHeight, paint)

        holder.itemView.isDrawingCacheEnabled = false
        holder.itemView.destroyDrawingCache()
        iHeight += holder.itemView.measuredHeight

        for (i in 1..size - 1) {
            adapter.onBindViewHolder(holder, i)
            holder.itemView.isDrawingCacheEnabled = true
            holder.itemView.buildDrawingCache()
            bigCanvas.drawBitmap(holder.itemView.drawingCache, 0f, iHeight, paint)
            iHeight += holder.itemView.measuredHeight
            holder.itemView.isDrawingCacheEnabled = false
            holder.itemView.destroyDrawingCache()
        }
        return bigBitmap
    }

    /* */
    fun Int.setFragment(fragmentManager: FragmentManager,fragment: Fragment) {
        fragmentManager.beginTransaction()
                .replace(this,fragment)
                .commit()
    }


    /* */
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