package pimpify.gone.data.Interactors

import io.realm.Realm
import io.realm.RealmResults
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.mappers.Mapper


/**
 * Realm Database Interactor  - class for interacting with (realm) database
 */
class DatabaseInteractorImpl : DatabaseInteractor {
    override fun findFaculty(id: String): Faculty = Realm.getDefaultInstance()
                                                          .where(Faculty::class.java)
                                                          .equalTo("Programa", id)
                                                          .findFirst()


    override fun findFavoriteFaculties(): RealmResults<Faculty> = Realm.getDefaultInstance()
                                                                        .where(Faculty::class.java)
                                                                        .equalTo("isFavorite", true)
                                                                        .findAll()

    override fun findFacultiesBySubjects(subject: String, subject5: String): RealmResults<Faculty> {
        val subjectColumn = Mapper.SubjectMapper.get(subject)
        val subject5Column = Mapper.SubjectMapper.get("მათემატიკა")

        return Realm.getDefaultInstance()
                .where(Faculty::class.java)
                .greaterThanOrEqualTo(subjectColumn + ".Koeficienti", 1)
                .or()
                .greaterThanOrEqualTo(subject5Column + ".Koeficienti", 1)
                .findAll()
    }

    override fun findFacultiesBySubjects(subject: String,
                                         subject5: String,
                                         filterValues: HashMap<Any, Any>): RealmResults<Faculty> { TODO("not implemented") }

    /* TODO strings -> ,  i do not like mapping way right now */
    override fun getAvailableSubjects(faculty: Faculty) =  hashMapOf("მათემატიკა" to faculty.Matematika,
                                                                     "ისტორია" to faculty.Istoria,
                                                                     "გეოგრაფია" to faculty.Geografia,
                                                                     "ლიტერატურა" to faculty.Literatura,
                                                                     "ფიზიკა" to faculty.Fizika,
                                                                     "ქიმია" to faculty.Qimia,
                                                                     "ბიოლოგია" to faculty.Biologia,
                                                                     "სამოქალაქო" to faculty.Samoqalaqo,
                                                                     "ხელოვნება" to faculty.Xelovneba,
                                                                     "შემ. ტური" to faculty.SemoqmedebitiTuri).filter { it.value.Koeficienti > 0 }

    override fun addToFavorite(id: String) {
        Realm.getDefaultInstance().executeTransaction { realm1 ->
            val faculty = realm1.where(Faculty::class.java)
                                .equalTo("Programa",id)
                                .findFirst()
            faculty.isFavorite = true
        }
    }

    override fun removeFromFavorite(id: String) {
        Realm.getDefaultInstance().executeTransaction { realm1 ->
            val faculty = realm1.where(Faculty::class.java)
                                .equalTo("Programa",id)
                                .findFirst()
            faculty.isFavorite = false
        }
    }

    override fun isFavorite(id: String): Boolean = Realm.getDefaultInstance()
                                                        .where(Faculty::class.java)
                                                        .equalTo("Programa",id)
                                                        .equalTo("isFavorite",true)
                                                        .count() > 0


    override fun isFacultyInDb(id: String): Boolean =  Realm.getDefaultInstance()
                                                            .where(Faculty::class.java)
                                                            .equalTo("Programa", id)
                                                            .count() > 0
}