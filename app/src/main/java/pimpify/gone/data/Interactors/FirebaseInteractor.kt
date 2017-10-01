package pimpify.gone.data.Interactors

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError

/**
 * Created by el on 7/25/17.
 * class to interact with Firebase Database
 *
 * HANDLING CALLBACKS WITH HIGH ORDER FUNCTIONS:
 *
 *
 */
interface FirebaseInteractor {

    /* */

    fun fetchScoresById(id: String,onDataReceived: (dataSnapShot: DataSnapshot) -> Unit,onError: (error: DatabaseError) -> Unit)

    /* */

    fun fetchScoresByFaculty(facultyName: String,onDataReceived: () -> Unit,onError: () -> Unit)

}