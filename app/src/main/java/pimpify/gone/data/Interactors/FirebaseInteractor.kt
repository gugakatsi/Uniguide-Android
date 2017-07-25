package pimpify.gone.data.Interactors

/**
 * Created by el on 7/25/17.
 */
interface FirebaseInteractor {

    fun fetchScoresById(id: String)

    fun fetchScoresByFaculty(faculty: String)

}