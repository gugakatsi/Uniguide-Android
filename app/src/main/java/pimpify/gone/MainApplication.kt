package pimpify.gone

import android.app.Application
import com.squareup.leakcanary.LeakCanary

/**
 * Created by el on 5/7/17.
 */
class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        //Initialize memory leak detection
        if (LeakCanary.isInAnalyzerProcess(this)) return
        LeakCanary.install(this)
        //Dagger (dependency injection)
        initDi()
    }

    fun initDi(){

    }
}
