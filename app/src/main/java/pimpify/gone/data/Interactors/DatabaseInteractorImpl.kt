package pimpify.gone.data.Interactors

import io.realm.Realm
import io.realm.RealmResults
import pimpify.gone.data.Models.Faculty.Faculty
import pimpify.gone.shared.mappers.Mapper


/**
 * Created by el on 5/7/17.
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

    override fun findFacultiesBySubjects(subject: String, subject5: String, filterValues: HashMap<Any, Any>): RealmResults<Faculty> {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun addToFavorite(id: String) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun removeFromFavorite(id: String) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun isFavorite(id: String): Boolean = Realm.getDefaultInstance()
                                                    .where(Faculty::class.java)
                                                    .equalTo("isFavorite",true)
                                                    .count() > 0
}