package pimpify.gone.data

import android.app.Activity
import android.content.SharedPreferences

/**
 * Created by zoolander on 10/2/17.
 *  TODO this class should be generic later
 */
class preferenceManager(activity: Activity,
                        private val PREF_NAME: String) {

    private var  sharedPreference: SharedPreferences = activity.getSharedPreferences(PREF_NAME,0)
    private var  preferenceEditor = sharedPreference.edit()

    fun saveKeyValue(value: Int) {
        preferenceEditor.apply {
            putInt(PREF_NAME, value)
            commit()
        }
    }

    fun retrieveValue() = sharedPreference.getInt(PREF_NAME,-1)

}