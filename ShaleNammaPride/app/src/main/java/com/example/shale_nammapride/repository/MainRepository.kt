package com.example.shale_nammapride.repository

import android.net.Uri
import com.example.shale_nammapride.models.*
import com.example.shale_nammapride.utils.Constants
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.storage.FirebaseStorage

class MainRepository {
    private val database = FirebaseDatabase.getInstance()
    private val storage = FirebaseStorage.getInstance()

    // --- Meal Updates ---
    fun uploadMealUpdate(mealUpdate: MealUpdate, imageUri: Uri, onResult: (Boolean, String?) -> Unit) {
        val storageRef = storage.getReference("meal_images").child("${mealUpdate.id}.jpg")
        storageRef.putFile(imageUri).addOnSuccessListener {
            storageRef.downloadUrl.addOnSuccessListener { uri ->
                val updatedMeal = mealUpdate.copy(imageUrl = uri.toString())
                database.getReference(Constants.MEAL_UPDATES).child(mealUpdate.id).setValue(updatedMeal)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) onResult(true, null)
                        else onResult(false, task.exception?.message)
                    }
            }
        }.addOnFailureListener { onResult(false, it.message) }
    }

    fun getLatestMeal(date: String, onResult: (MealUpdate?) -> Unit) {
        database.getReference(Constants.MEAL_UPDATES).child(date.replace(" ", "_"))
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    onResult(snapshot.getValue(MealUpdate::class.java))
                }
                override fun onCancelled(error: DatabaseError) { onResult(null) }
            })
    }

    // --- Announcements ---
    fun postAnnouncement(announcement: Announcement, onResult: (Boolean, String?) -> Unit) {
        database.getReference(Constants.ANNOUNCEMENTS).child(announcement.id).setValue(announcement)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) onResult(true, null)
                else onResult(false, task.exception?.message)
            }
    }

    fun getAnnouncements(onResult: (List<Announcement>) -> Unit) {
        database.getReference(Constants.ANNOUNCEMENTS).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<Announcement>()
                for (child in snapshot.children) {
                    child.getValue(Announcement::class.java)?.let { list.add(it) }
                }
                onResult(list.sortedByDescending { it.timestamp })
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    // --- Achievements ---
    fun addAchievement(achievement: Achievement, imageUri: Uri, onResult: (Boolean, String?) -> Unit) {
        val storageRef = storage.getReference("achievement_images").child("${achievement.id}.jpg")
        storageRef.putFile(imageUri).addOnSuccessListener {
            storageRef.downloadUrl.addOnSuccessListener { uri ->
                val updatedAchievement = achievement.copy(studentPhotoUrl = uri.toString())
                database.getReference(Constants.ACHIEVEMENTS).child(achievement.id).setValue(updatedAchievement)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) onResult(true, null)
                        else onResult(false, task.exception?.message)
                    }
            }
        }.addOnFailureListener { onResult(false, it.message) }
    }

    fun getAchievements(onResult: (List<Achievement>) -> Unit) {
        database.getReference(Constants.ACHIEVEMENTS).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<Achievement>()
                for (child in snapshot.children) {
                    child.getValue(Achievement::class.java)?.let { list.add(it) }
                }
                onResult(list.sortedByDescending { it.timestamp })
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    // --- Feedback ---
    fun submitFeedback(feedback: Feedback, onResult: (Boolean, String?) -> Unit) {
        database.getReference(Constants.FEEDBACK).child(feedback.feedbackId).setValue(feedback)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) onResult(true, null)
                else onResult(false, task.exception?.message)
            }
    }

    // --- Profile ---
    fun getUserProfile(uid: String, onResult: (User?) -> Unit) {
        database.getReference(Constants.USERS).child(uid).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                onResult(snapshot.getValue(User::class.java))
            }
            override fun onCancelled(error: DatabaseError) { onResult(null) }
        })
    }
}
