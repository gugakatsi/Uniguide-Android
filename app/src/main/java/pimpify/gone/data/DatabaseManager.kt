package pimpify.gone.data

import android.content.Context
import android.util.Log
import io.realm.Realm
import io.realm.RealmConfiguration
import io.realm.RealmModel
import io.realm.RealmObject
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.University
import java.io.IOException
import kotlin.reflect.KClass


/*
 * DB manager class - creates initiates realm database first time
 * checks if there is already populated db , if not populates from local json file
 */
class DatabaseManager(private val context: Context) {

    init {
        Realm.setDefaultConfiguration(RealmConfiguration.Builder()
                .deleteRealmIfMigrationNeeded()
                .build())

        if(!isFacultyDbPopulated()) populateFacultyDb()
        if(!isUniversityDbPopulated()) populateUniversityDb()
    }

    /* populates Realm database specific table if needed */
    private fun populateFacultyDb()  = populateRealmDb(Faculty(),"facultiesDb.json")

    private fun populateUniversityDb() = populateRealmDb(University(),"universityInfoDb.json")

    /* populates Realm Db from given json file and model Class */
    private fun populateRealmDb(model: RealmModel, fileName: String) {
        val realm = Realm.getDefaultInstance()
        val jsonStream = context.assets.open(fileName)

        realm.executeTransaction { realm1 ->
            try {
                realm1.createAllFromJson(model::class.java, jsonStream)
                Log.d("Status", "Good - $fileName")
            } catch (e: IOException) {
                e.printStackTrace()
            }
        }
    }

    /* Checkers , checking if table is already filled with data | Univeristy table or Faculty */
    private fun isFacultyDbPopulated(): Boolean = Realm.getDefaultInstance().where(Faculty::class.java).count() > 0

    private fun isUniversityDbPopulated(): Boolean = Realm.getDefaultInstance().where(University::class.java).count() > 0

}