package pimpify.gone.data.Interactors.local.FacultyDbInteractor

import io.realm.Realm
import io.realm.RealmResults
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.mappers.Mapper


/**
 * Realm Database Interactor  - class for interacting with (realm) database
 */
class FacultyDbInteractorImpl : FacultyDbInteractor {

    override fun findFacultiesByUni(university: String): RealmResults<Faculty>
        = Realm.getDefaultInstance()
                .where(Faculty::class.java)
                .equalTo("Universiteti", university)
                .findAll()



    override fun findFaculty(id: String): Faculty
            = Realm.getDefaultInstance()
                   .where(Faculty::class.java)
                   .equalTo("Programa", id)
                   .findFirst()


    override fun findFavoriteFaculties(): RealmResults<Faculty>
            = Realm.getDefaultInstance()
                   .where(Faculty::class.java)
                   .equalTo("isFavorite", true)
                   .findAll()

    override fun findFacultiesBySubjects(subject: String, additionalSubject: String): RealmResults<Faculty> {
        val subjectColumn = Mapper.SubjectMapper[subject]
        val additionalSubjectColumn = Mapper.SubjectMapper[additionalSubject]

        return Realm.getDefaultInstance()
                .where(Faculty::class.java)
                .greaterThanOrEqualTo(subjectColumn + ".Koeficienti", 1)
                .or()
                .greaterThanOrEqualTo(additionalSubjectColumn + ".Koeficienti", 1)
                .findAll()
    }


    override fun findFacultiesBySubjects(subject: String, additionalSubject: String, foreign: String): RealmResults<Faculty> {
        val subjectColumn = Mapper.SubjectMapper[subject]
        val additionalSubjectColumn = Mapper.SubjectMapper[additionalSubject]

        return Realm.getDefaultInstance()
                .where(Faculty::class.java)
                .beginGroup()
                    .greaterThanOrEqualTo(subjectColumn + ".Koeficienti", 1)
                    .contains("UcxoEna.Shezgudva", foreign)
                        .or()
                        .equalTo("UcxoEna.Shezgudva", "0")
                .endGroup()
                .or()
                .beginGroup()
                    .greaterThanOrEqualTo(additionalSubjectColumn + ".Koeficienti", 1)
                    .contains("UcxoEna.Shezgudva", foreign)
                        .or()
                        .equalTo("UcxoEna.Shezgudva", "0")
                .endGroup()
                .findAll()
    }


    /* TODO strings  */
    override fun getAvailableSubjects(faculty: Faculty)
            =  hashMapOf("ქართული" to faculty.Qartuli,
                         "უნარები" to faculty.Unarebi,
                         "უცხო ენა" to faculty.UcxoEna,
                         "მათემატიკა" to faculty.Matematika,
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

    override fun isFavorite(id: String): Boolean
            = Realm.getDefaultInstance()
                    .where(Faculty::class.java)
                    .equalTo("Programa",id)
                    .equalTo("isFavorite",true)
                    .count() > 0


    override fun isFacultyInDb(id: String): Boolean
            =  Realm.getDefaultInstance()
                    .where(Faculty::class.java)
                    .equalTo("Programa", id)
                    .count() > 0
}