package pimpify.gone.data.Interactors.local.UniversityDbInteractor

import io.realm.RealmResults
import pimpify.gone.data.Models.University

/**
 * Created by desire-rawr on 11/2/17.
 */
interface UniversityDbInteractor {

    fun getUniversityInfo(universityName: String): University

    fun getAllUniversityInfo(): RealmResults<University>

}