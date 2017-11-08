package pimpify.gone.data.Interactors.local.UniversityDbInteractor

import io.realm.Realm
import io.realm.RealmResults
import pimpify.gone.data.Models.University

/**
 * Created by desire-rawr on 11/2/17.
 */
class UniversityDbInteractorImpl : UniversityDbInteractor {

    override fun getUniversityInfo(universityId: String): University
            = Realm.getDefaultInstance()
                    .where(University::class.java)
                    .contains("Nomeri",universityId)
                    .findFirst()


    override fun getAllUniversityInfo(): RealmResults<University>
            =  Realm.getDefaultInstance()
                    .where(University::class.java)
                    .findAll()

}