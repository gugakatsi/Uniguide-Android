package pimpify.gone

import android.app.Application
import com.squareup.leakcanary.LeakCanary
import uk.co.chrisjenx.calligraphy.CalligraphyConfig

/**
 * Created by el on 5/7/17.
 */
class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        //font support in xml
        CalligraphyConfig.initDefault(CalligraphyConfig.Builder()
                .setDefaultFontPath("fonts/BPG DejaVuSans-Oblique.ttf")
                .setFontAttrId(R.attr.fontPath)
                .build())
        //Initialize memory leak detection
        if (LeakCanary.isInAnalyzerProcess(this)) return
        LeakCanary.install(this)
        //Dagger (dependency injection)
        initDi()
    }

    fun initDi(){

    }
}
