package com.example.shale_nammapride.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableCornerReportingLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.shale_nammapride.models.User
import com.example.shale_nammapride.repository.AuthRepository

class AuthViewModel : ViewModel() {
    private val repository = AuthRepository()

    private val _authState = MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> = _authState

    fun login(email: String, password: String) {
        _authState.value = AuthState.Loading
        repository.login(email, password) { success, error ->
            if (success) {
                _authState.value = AuthState.Success
            } else {
                _authState.value = AuthState.Error(error ?: "Unknown error")
            }
        }
    }

    fun register(user: User, password: String) {
        _authState.value = AuthState.Loading
        repository.register(user, password) { success, error ->
            if (success) {
                _authState.value = AuthState.Success
            } else {
                _authState.value = AuthState.Error(error ?: "Unknown error")
            }
        }
    }

    fun getCurrentUser() = repository.getCurrentUser()
    fun logout() = repository.logout()

    sealed class AuthState {
        object Loading : AuthState()
        object Success : AuthState()
        data class Error(val message: String) : AuthState()
    }
}
