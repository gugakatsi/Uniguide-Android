package pimpify.gone.data.Models.Faculty

import io.realm.RealmObject

/**
 * Created by el on 5/7/17.
 */
data class Faculty(val isFavorite: Boolean = false,
                   val Adgilebi: Int,
                   val Gadasaxadi: Int,
                   val Kreditebi: Int,
                   val Akreditebuli: Boolean,
                   val Dafinanseba: Boolean,
                   val Programa: String,
                   val Fakulteti: String,
                   val Kvalifikacia: String,
                   val Swavlebis_ena: String,
                   val Universiteti: String,
                   val Qartuli: Subject,
                   val Unarebi: Subject,
                   val UcxoEna: Subject,
                   val Matematika: Subject,
                   val Istoria: Subject,
                   val Geografia: Subject,
                   val Literatura: Subject,
                   val Fizika: Subject,
                   val Qimia: Subject,
                   val Biologia: Subject,
                   val Samoqalaqo: Subject,
                   val Xelovneba: Subject,
                   val SemoqmedebitiTuri: Subject) :RealmObject()