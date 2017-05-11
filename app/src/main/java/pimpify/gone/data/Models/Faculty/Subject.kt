package pimpify.gone.data.Models.Faculty

import io.realm.RealmObject
import io.realm.annotations.RealmClass

/**
 * Created by el on 5/9/17.
 */
@RealmClass
open class Subject : RealmObject() {
    open var Koeficienti: Int = 0
    open var Qvota: Int = 0
    open var Zgvari: Int = 0
    open var Shezgudva: String = ""
}