package pimpify.gone.data.Interactors

import pimpify.gone.data.Models.Score.Score

/**
 * Created by el on 7/25/17.
 */
interface FirebaseInteractor {

    fun fetchScoresById(id: String): ArrayList<Score>?

    fun fetchScoresByFaculty(faculty: String): ArrayList<Score>

}