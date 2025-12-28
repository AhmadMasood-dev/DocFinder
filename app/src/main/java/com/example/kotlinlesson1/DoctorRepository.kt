package com.example.kotlinlesson1

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class DoctorRepository {
    private val db = FirebaseFirestore.getInstance()
    private val doctorsCollection = db.collection("doctors")

    fun getDoctors(): Flow<List<Doctor>> = callbackFlow {
        val subscription = doctorsCollection.addSnapshotListener { snapshot, e ->
            if (e != null) {
                close(e)
                return@addSnapshotListener
            }
            if (snapshot != null) {
                val doctors = snapshot.documents.mapNotNull { doc ->
                    try {
                        Doctor(
                            doctorID = doc.getString("doctorID") ?: "",
                            name = doc.getString("name") ?: "",
                            specialty = doc.getString("specialty") ?: "",
                            qualification = doc.getString("qualification") ?: "",
                            clinicName = doc.getString("clinicName") ?: "",
                            fee = doc.getDouble("fee") ?: 0.0,
                            rating = doc.getDouble("rating") ?: 0.0,
                            distance = doc.getDouble("distance") ?: 0.0,
                            isAvailable = doc.getBoolean("available") ?: false,
                            phone = doc.getString("phone") ?: "",
                            workingHours = doc.getString("workingHours") ?: ""
                        )
                    } catch (e: Exception) {
                        Log.e("DoctorRepository", "Error parsing doctor", e)
                        null
                    }
                }
                trySend(doctors)
            }
        }
        awaitClose { subscription.remove() }
    }

    fun addDoctor(doctor: Doctor, onSuccess: () -> Unit, onFailure: (Exception) -> Unit) {
        val docMap = hashMapOf(
            "doctorID" to doctor.doctorID,
            "name" to doctor.name,
            "specialty" to doctor.specialty,
            "qualification" to doctor.qualification,
            "clinicName" to doctor.clinicName,
            "fee" to doctor.fee,
            "rating" to doctor.rating,
            "distance" to doctor.distance,
            "available" to doctor.isAvailable,
            "phone" to doctor.phone,
            "workingHours" to doctor.workingHours
        )
        doctorsCollection.add(docMap)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onFailure(it) }
    }

    suspend fun checkAndSeedData(sampleData: List<Doctor>) {
        try {
            val snapshot = doctorsCollection.get().await()
            if (snapshot.isEmpty) {
                Log.d("DoctorRepository", "Database empty, seeding data...")
                sampleData.forEach { doctor ->
                    val docMap = hashMapOf(
                        "doctorID" to doctor.doctorID,
                        "name" to doctor.name,
                        "specialty" to doctor.specialty,
                        "qualification" to doctor.qualification,
                        "clinicName" to doctor.clinicName,
                        "fee" to doctor.fee,
                        "rating" to doctor.rating,
                        "distance" to doctor.distance,
                        "available" to doctor.isAvailable,
                        "phone" to doctor.phone,
                        "workingHours" to doctor.workingHours
                    )
                    doctorsCollection.add(docMap)
                }
            } else {
                Log.d("DoctorRepository", "Database already has data.")
            }
        } catch (e: Exception) {
            Log.e("DoctorRepository", "Error checking/seeding data", e)
        }
    }
}
