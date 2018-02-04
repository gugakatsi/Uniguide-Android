package pimpify.gone.data.Models.Faculty

import android.os.Parcel
import android.os.Parcelable
import io.realm.RealmObject
import io.realm.annotations.RealmClass
import java.io.Serializable

/**
 * Created by el on 5/9/17.
 */
@RealmClass
open class Subject() : RealmObject(), Parcelable {
    open var Koeficienti: Int = 0
    open var Qvota: Int = 0
    open var Zgvari: Int = 0
    open var Shezgudva: String = ""

    constructor(parcel: Parcel) : this() {
        Koeficienti = parcel.readInt()
        Qvota = parcel.readInt()
        Zgvari = parcel.readInt()
        Shezgudva = parcel.readString()
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(Koeficienti)
        parcel.writeInt(Qvota)
        parcel.writeInt(Zgvari)
        parcel.writeString(Shezgudva)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Subject> {
        override fun createFromParcel(parcel: Parcel): Subject {
            return Subject(parcel)
        }

        override fun newArray(size: Int): Array<Subject?> {
            return arrayOfNulls(size)
        }
    }
}