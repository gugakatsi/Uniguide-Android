package pimpify.gone

import android.app.Application
import com.squareup.leakcanary.LeakCanary
import io.realm.Realm
import pimpify.gone.data.DatabaseManager
import uk.co.chrisjenx.calligraphy.CalligraphyConfig

/**
 * Created by el on 5/7/17.
 */
class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        //init DB
        Realm.init(this)
        DatabaseManager(this)
        //custom fonts in xml
        initCalligraphy()
        //Initialize memory leak detection
        if (LeakCanary.isInAnalyzerProcess(this)) return
        LeakCanary.install(this)
        //Dagger (dependency injection)
        initDi()
    }

    private fun initDi(){

    }

    private fun initCalligraphy() {
//        CalligraphyConfig.initDefault(CalligraphyConfig.Builder()
//                .setDefaultFontPath("fonts/caps-head-dejavu.ttf")
//                .setFontAttrId(R.attr.fontPath)
//                .build())
    }
}
