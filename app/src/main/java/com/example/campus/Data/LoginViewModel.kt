package com.example.campus.Data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class LoginViewModel(private val tokenManager: TokenManager) : ViewModel() {

    // Use this state to navigate or show success in UI
    var loginState by mutableStateOf<LoginState>(LoginState.Loading)

    fun login(username: String, password: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.authService.login(LoginRequest(username, password))
                // Save the token returned from server
                tokenManager.saveToken(response.token)
                loginState = LoginState.Success
            } catch (e: Exception) {
                loginState = LoginState.Error(e.message ?: "Login failed")
            }
        }
    }
}