package pimpify.gone.data.Interactors

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import pimpify.gone.data.Models.Score.Score

/**
 * Created by el on 7/25/17.
 */
class FirebaseInteractorImpl : FirebaseInteractor {

    private val databaseReference = FirebaseDatabase.getInstance().reference
                                            .child("Qulebi")
                                            .orderByChild("Programa")


    override fun fetchScoresByFaculty(faculty: String): ArrayList<Score> {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun fetchScoresById(id: String): ArrayList<Score>? {
        val scores: ArrayList<Score> = ArrayList()

        databaseReference.equalTo(id).addListenerForSingleValueEvent(object: ValueEventListener {
            override fun onDataChange(databaseSnapshot: DataSnapshot?) {
               databaseSnapshot?.children?.forEach { scores.add(it.getValue<Score>(Score::class.java)) }
            }

            override fun onCancelled(databaseError: DatabaseError) {}
        })

        return scores
    }

}