package pimpify.gone.data

import android.content.Context
import android.util.Log
import io.realm.Realm
import io.realm.RealmConfiguration
import pimpify.gone.data.Models.Faculty.Faculty
import java.io.IOException


/*
 * DB manager class - creates initiates realm database first time
 * checks if there is already populated db , if not populates from local json file
 */
class DatabaseManager(private val context: Context) {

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