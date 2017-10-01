package pimpify.gone.data.Interactors

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import pimpify.gone.data.Models.Score.Score

/**
 * Created by el on 7/25/17.
 *
 * CHECK FirebaseInteractor.kt interface for more desciption
 *
 */
class FirebaseInteractorImpl : FirebaseInteractor {

    private val databaseReference = FirebaseDatabase.getInstance().reference
                                            .child("Qulebi")
                                            .orderByChild("Programa")

    override fun fetchScoresByFaculty(facultyName: String,
                                      onDataReceived: () -> Unit,
                                      onError: () -> Unit) = TODO("not implemented")

    override fun fetchScoresById(id: String,
                                 onDataReceived: (dataSnapShot: DataSnapshot) -> Unit,
                                 onError: (error: DatabaseError) -> Unit) {

        databaseReference.equalTo(id).addListenerForSingleValueEvent(object: ValueEventListener {
            override fun onDataChange(databaseSnapshot: DataSnapshot) = onDataReceived(databaseSnapshot)
            override fun onCancelled(databaseError: DatabaseError) = onError(databaseError)
        })

    }

}