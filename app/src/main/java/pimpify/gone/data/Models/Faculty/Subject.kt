package pimpify.gone.data.Models.Faculty

import io.realm.RealmObject

/**
 * Created by el on 5/9/17.
 */
data class Subject(val Koeficienti: Int,
                   val Qvota: Int,
                   val Zgvari: Int,
                   val Shezgudva: String) : RealmObject()