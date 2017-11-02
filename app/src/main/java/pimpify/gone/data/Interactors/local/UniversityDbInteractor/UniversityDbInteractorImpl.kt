package pimpify.gone.data.Interactors.local.UniversityDbInteractor

import io.realm.Realm
import io.realm.RealmResults
import pimpify.gone.data.Models.University

/**
 * Created by desire-rawr on 11/2/17.
 */
class UniversityDbInteractorImpl : UniversityDbInteractor {

    override fun getUniversityInfo(universityName: String): University
            = Realm.getDefaultInstance()
                    .where(University::class.java)
                    .contains("Saxeli",universityName)
                    .findFirst()


    override fun getAllUniversityInfo(): RealmResults<University>
            =  Realm.getDefaultInstance()
                    .where(University::class.java)
                    .findAll()

}