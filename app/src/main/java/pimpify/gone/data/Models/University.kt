package pimpify.gone.data.Models

import io.realm.RealmObject
import io.realm.annotations.RealmClass

/**
 * Created by desire-rawr on 11/2/17.
 */
@RealmClass
open class University : RealmObject() {
    open var Saxeli: String = ""
    open var Nomeri: String = ""
    open var Misamarti: String = ""
    open var Telefoni: String = ""
    open var Site: String = ""
    open var Email: String = ""
    open var Info: String = ""
}