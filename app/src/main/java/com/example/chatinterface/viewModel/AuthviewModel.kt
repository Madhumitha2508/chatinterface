package com.example.chatinterface.viewModel

import androidx.lifecycle.ViewModel
import com.example.chatinterface.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    fun signup(email: String, password: String, name: String) {
        _authState.value = AuthState.Loading
        repository.signup(email, password, name) { success, error ->
            _authState.value =
                if (success) AuthState.Success
                else AuthState.Error(error ?: "Signup failed")
        }
    }

    fun login(email: String, password: String) {
        _authState.value = AuthState.Loading
        repository.login(email, password) { success, error ->
            _authState.value =
                if (success) AuthState.Success
                else AuthState.Error(error ?: "Login failed")
        }
    }
    
    fun logout() {
        repository.logout()
    }
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object Success : AuthState()
    data class Error(val msg: String) : AuthState()
}
