package com.example.shale_nammapride.viewmodel

import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.shale_nammapride.models.*
import com.example.shale_nammapride.repository.MainRepository

class MainViewModel : ViewModel() {
    private val repository = MainRepository()

    private val _operationState = MutableLiveData<OperationState>()
    val operationState: LiveData<OperationState> = _operationState

    private val _announcements = MutableLiveData<List<Announcement>>()
    val announcements: LiveData<List<Announcement>> = _announcements

    private val _achievements = MutableLiveData<List<Achievement>>()
    val achievements: LiveData<List<Achievement>> = _achievements

    private val _userProfile = MutableLiveData<User?>()
    val userProfile: LiveData<User?> = _userProfile

    fun uploadMealUpdate(mealUpdate: MealUpdate, imageUri: Uri) {
        _operationState.value = OperationState.Loading
        repository.uploadMealUpdate(mealUpdate, imageUri) { success, error ->
            if (success) _operationState.value = OperationState.Success("Meal updated successfully")
            else _operationState.value = OperationState.Error(error ?: "Failed to update meal")
        }
    }

    fun fetchAnnouncements() {
        repository.getAnnouncements { list ->
            _announcements.value = list
        }
    }

    fun postAnnouncement(announcement: Announcement) {
        _operationState.value = OperationState.Loading
        repository.postAnnouncement(announcement) { success, error ->
            if (success) _operationState.value = OperationState.Success("Announcement posted")
            else _operationState.value = OperationState.Error(error ?: "Failed to post")
        }
    }

    fun fetchAchievements() {
        repository.getAchievements { list ->
            _achievements.value = list
        }
    }

    fun addAchievement(achievement: Achievement, imageUri: Uri) {
        _operationState.value = OperationState.Loading
        repository.addAchievement(achievement, imageUri) { success, error ->
            if (success) _operationState.value = OperationState.Success("Achievement added")
            else _operationState.value = OperationState.Error(error ?: "Failed to add achievement")
        }
    }

    fun submitFeedback(feedback: Feedback) {
        _operationState.value = OperationState.Loading
        repository.submitFeedback(feedback) { success, error ->
            if (success) _operationState.value = OperationState.Success("Feedback submitted")
            else _operationState.value = OperationState.Error(error ?: "Failed to submit feedback")
        }
    }

    fun fetchUserProfile(uid: String) {
        repository.getUserProfile(uid) { user ->
            _userProfile.value = user
        }
    }

    sealed class OperationState {
        object Loading : OperationState()
        data class Success(val message: String) : OperationState()
        data class Error(val message: String) : OperationState()
    }
}
