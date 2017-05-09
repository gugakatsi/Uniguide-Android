package pimpify.gone.data

import android.content.Context
import android.util.Log
import io.realm.Realm
import pimpify.gone.data.Models.Faculty.Faculty
import java.io.IOException
import io.realm.RealmConfiguration



/**
 * Created by el on 5/7/17.
 */
class DatabaseManager(context: Context) {
    private val context = context

    init {
        Realm.setDefaultConfiguration(RealmConfiguration.Builder()
                .deleteRealmIfMigrationNeeded()
                .build())

        if(!isPopulated()) populateRealm()
    }

    private fun populateRealm() {
        val realm = Realm.getDefaultInstance()
        val jsonStream = context.assets.open("unibase.json")

        realm.executeTransaction { realm1 ->
            try {
                realm1.createAllFromJson(Faculty::class.java, jsonStream)
                Log.d("Status", "Good")
            } catch (e: IOException) {
                e.printStackTrace()
            }
        }
    }

    private fun isPopulated(): Boolean = Realm.getDefaultInstance().where(Faculty::class.java).count() > 0;

}