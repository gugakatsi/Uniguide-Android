package pimpify.gone.data.Interactors.remote

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError

/**
 * class to interact with Firebase Database
 * We're handling async callbacks with high order functions
 * instead of sending callback back from fb , we're sending high order function
 */
interface FirebaseInteractor {

    /* */

    fun fetchScoresById(id: String,onDataReceived: (dataSnapShot: DataSnapshot) -> Unit,onError: (error: DatabaseError) -> Unit)

    /* */

    fun fetchScoresByFaculty(facultyName: String,onDataReceived: () -> Unit,onError: () -> Unit)

}