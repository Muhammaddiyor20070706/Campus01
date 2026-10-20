package com.example.campus.data

import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await

class ArizaRepository(private val arizaDao: ArizaDao) {

    fun getRequestsByUser(userLogin: String): Flow<List<ArizaModel>> {
        return arizaDao.getArizalarByUser(userLogin)
    }

    suspend fun submitAriza(
        userLogin: String,
        destination: String,
        reason: String,
        departureDate: String,
        returnDate: String,
        contact: String,
        recipient: String,
        time: Long,
        floor: String
    ) {
        val arizaModel = ArizaModel(
            userLogin = userLogin,
            destination = destination,
            reason = reason,
            departureDate = departureDate,
            returnDate = returnDate,
            contact = contact,
            time = time.toString(),
            state = ArizaState.Pending.name
        )

        // Insert into local Room database
        arizaDao.insertAriza(arizaModel)

        // Also post to Firebase Firestore
        try {
            val firestoreData = hashMapOf(
                "login" to userLogin,
                "destination" to destination,
                "reason" to reason,
                "departure" to departureDate,
                "returnDate" to returnDate,
                "contact" to contact,
                "recipient" to recipient,
                "time" to time,
                "state" to ArizaState.Pending.name,
                "floor" to floor
            )
            Firebase.firestore.collection("Ariza").add(firestoreData).await()
        } catch (e: Exception) {
            // Firestore write failed or offline; Room local record remains
        }
    }

    suspend fun syncUserRequestsFromFirestore(userLogin: String) {
        try {
            val snapshot = Firebase.firestore.collection("Ariza")
                .whereEqualTo("login", userLogin)
                .get()
                .await()

            for (doc in snapshot.documents) {
                val dest = doc.getString("destination") ?: continue
                val reason = doc.getString("reason") ?: ""
                val departure = doc.getString("departure") ?: ""
                val retDate = doc.getString("returnDate") ?: ""
                val contact = doc.getString("contact") ?: "+998 "
                val timeVal = doc.get("time")?.toString() ?: ""
                val stateStr = doc.getString("state") ?: ArizaState.Pending.name

                val ariza = ArizaModel(
                    userLogin = userLogin,
                    destination = dest,
                    reason = reason,
                    departureDate = departure,
                    returnDate = retDate,
                    contact = contact,
                    time = timeVal,
                    state = stateStr
                )
                arizaDao.insertAriza(ariza)
            }
        } catch (e: Exception) {
            // Firestore sync error; ignore if offline
        }
    }
}
