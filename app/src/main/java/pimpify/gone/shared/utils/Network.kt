package pimpify.gone.shared.utils

import android.content.Context
import android.net.NetworkInfo
import android.net.ConnectivityManager



/**
 * Created by el on 5/9/17.
 */
object Network {
    fun isNetworkConnection(context: Context): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val networkInfo = connectivityManager.activeNetworkInfo
        return networkInfo != null && networkInfo.isConnectedOrConnecting
    }
}