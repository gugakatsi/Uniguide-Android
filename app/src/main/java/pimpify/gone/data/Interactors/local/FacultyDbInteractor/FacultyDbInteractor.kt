package pimpify.gone.data.Interactors.local.FacultyDbInteractor

import io.realm.RealmResults
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.data.Models.Faculty.Subject

/**
 * Created by el on 5/7/17.
 */
interface FacultyDbInteractor {

    fun findFacultiesByUni(university: String): RealmResults<Faculty>

    fun findFaculty(id: String): Faculty

    fun findFavoriteFaculties(): RealmResults<Faculty>

    fun findFacultiesBySubjects(subject: String, additionalSubject: String): RealmResults<Faculty>

    fun findFacultiesBySubjects(subject: String, additionalSubject: String, foreign: String): RealmResults<Faculty>

    fun addToFavorite(id: String)

    fun removeFromFavorite(id: String)

    fun isFavorite(id: String): Boolean

    fun isFacultyInDb(id: String): Boolean

    fun getAvailableSubjects(faculty: Faculty): Map<String,Subject>

}