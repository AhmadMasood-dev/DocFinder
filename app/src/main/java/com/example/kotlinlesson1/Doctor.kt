package com.example.kotlinlesson1

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// Add @Parcelize to make the object passable between screens
@Parcelize
data class Doctor(
    val doctorID: String,
    val name: String,
    val specialty: String,
    val qualification: String,
    val clinicName: String,
    val fee: Double,
    val rating: Double,
    val distance: Double, // in km
    val isAvailable: Boolean,
    val phone: String, // Added for detail screen
    val workingHours: String // Added for detail screen
) : Parcelable

val sampleDoctors = listOf(
    Doctor("D001", "Dr. Alice Smith", "Cardiologist", "MD, MBBS", "Heart Care Clinic", 150.0, 4.8, 2.5, true, "123-456-7890", "Mon-Fri: 9am-5pm"),
    Doctor("D002", "Dr. Bob Johnson", "Dermatologist", "MBBS, FCPS", "Skin First", 200.0, 4.5, 5.2, false, "234-567-8901", "Tue/Thu: 10am-7pm"),
    Doctor("D003", "Dr. Carol White", "Pediatrician", "MBBS", "Child Health Center", 100.0, 4.9, 1.8, true, "345-678-9012", "Mon-Sat: 8am-4pm"),
    Doctor("D004", "Dr. David Green", "Neurologist", "MD", "Brain & Spine Hospital", 250.0, 4.7, 8.1, true, "456-789-0123", "Wed/Fri: 11am-6pm"),
    Doctor("D005", "Dr. Eve Black", "General Physician", "MBBS", "Family Clinic", 80.0, 4.6, 3.0, false, "567-890-1234", "Mon-Fri: 9am-6pm")
)
