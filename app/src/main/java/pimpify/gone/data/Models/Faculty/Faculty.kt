package pimpify.gone.data.Models.Faculty

import io.realm.RealmObject
import io.realm.annotations.RealmClass

/**
 * Created by el on 5/7/17.
 */
@RealmClass
open class Faculty :RealmObject() {
    open var isFavorite: Boolean = false
    open var Adgilebi: Int = 0
    open var Gadasaxadi: Int = 0
    open var Kreditebi: Int = 0
    open var Akreditebuli: Boolean = false
    open var Dafinanseba: Boolean = false
    open var Programa: String = ""
    open var Fakulteti: String = ""
    open var Kvalifikacia: String = ""
    open var Swavlebis_ena: String = ""
    open var Universiteti: String = ""
    open var Qartuli: Subject = Subject()
    open var Unarebi: Subject = Subject()
    open var UcxoEna: Subject = Subject()
    open var Matematika: Subject = Subject()
    open var Istoria: Subject = Subject()
    open var Geografia: Subject = Subject()
    open var Literatura: Subject = Subject()
    open var Fizika: Subject = Subject()
    open var Qimia: Subject = Subject()
    open var Biologia: Subject = Subject()
    open var Samoqalaqo: Subject = Subject()
    open var Xelovneba: Subject = Subject()
    open var SemoqmedebitiTuri: Subject = Subject()

    fun id(): String = Programa.substring(0,3)
    fun displayTitle(): String = ""
}