package pimpify.gone.data.Models.Faculty

import android.os.Parcel
import android.os.Parcelable
import io.realm.RealmObject
import io.realm.annotations.RealmClass

/**
 * Created by el on 5/7/17.
 */
@RealmClass
open class Faculty() : RealmObject(), Parcelable {
    open var isFavorite: Boolean = false
    open var Adgilebi: Int = 0
    open var Adgilmdebareoba: String = ""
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

    constructor(parcel: Parcel) : this() {
        isFavorite = parcel.readByte() != 0.toByte()
        Adgilebi = parcel.readInt()
        Gadasaxadi = parcel.readInt()
        Kreditebi = parcel.readInt()
        Akreditebuli = parcel.readByte() != 0.toByte()
        Dafinanseba = parcel.readByte() != 0.toByte()
        Programa = parcel.readString()
        Fakulteti = parcel.readString()
        Kvalifikacia = parcel.readString()
        Swavlebis_ena = parcel.readString()
        Universiteti = parcel.readString()
        Qartuli = parcel.readParcelable(Subject::class.java.classLoader)
        Unarebi = parcel.readParcelable(Subject::class.java.classLoader)
        UcxoEna = parcel.readParcelable(Subject::class.java.classLoader)
        Matematika = parcel.readParcelable(Subject::class.java.classLoader)
        Istoria = parcel.readParcelable(Subject::class.java.classLoader)
        Geografia = parcel.readParcelable(Subject::class.java.classLoader)
        Literatura = parcel.readParcelable(Subject::class.java.classLoader)
        Fizika = parcel.readParcelable(Subject::class.java.classLoader)
        Qimia = parcel.readParcelable(Subject::class.java.classLoader)
        Biologia = parcel.readParcelable(Subject::class.java.classLoader)
        Samoqalaqo = parcel.readParcelable(Subject::class.java.classLoader)
        Xelovneba = parcel.readParcelable(Subject::class.java.classLoader)
        SemoqmedebitiTuri = parcel.readParcelable(Subject::class.java.classLoader)
    }

    fun id(): String = Programa.substring(0,3)

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeByte(if (isFavorite) 1 else 0)
        parcel.writeInt(Adgilebi)
        parcel.writeInt(Gadasaxadi)
        parcel.writeInt(Kreditebi)
        parcel.writeByte(if (Akreditebuli) 1 else 0)
        parcel.writeByte(if (Dafinanseba) 1 else 0)
        parcel.writeString(Programa)
        parcel.writeString(Fakulteti)
        parcel.writeString(Kvalifikacia)
        parcel.writeString(Swavlebis_ena)
        parcel.writeString(Universiteti)
        parcel.writeParcelable(Qartuli, flags)
        parcel.writeParcelable(Unarebi, flags)
        parcel.writeParcelable(UcxoEna, flags)
        parcel.writeParcelable(Matematika, flags)
        parcel.writeParcelable(Istoria, flags)
        parcel.writeParcelable(Geografia, flags)
        parcel.writeParcelable(Literatura, flags)
        parcel.writeParcelable(Fizika, flags)
        parcel.writeParcelable(Qimia, flags)
        parcel.writeParcelable(Biologia, flags)
        parcel.writeParcelable(Samoqalaqo, flags)
        parcel.writeParcelable(Xelovneba, flags)
        parcel.writeParcelable(SemoqmedebitiTuri, flags)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Faculty> {
        override fun createFromParcel(parcel: Parcel): Faculty = Faculty(parcel)
        override fun newArray(size: Int): Array<Faculty?> = arrayOfNulls(size)
    }
}