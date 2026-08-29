package com.example.campus.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class LoginViewModel(
    private val tokenManager: TokenManager,
    private val authService: AuthService,
    private val userDao: UserDao
) : ViewModel() {

    var loginState by mutableStateOf<LoginState>(LoginState.Idle)

    fun login(studentId: String, pass: String) {
        viewModelScope.launch {
            loginState = LoginState.Loading
            try {
                val authResponse = authService.login(LoginRequest(studentId, pass))

                if (authResponse.success) {
                    tokenManager.saveToken(authResponse.data.token)
                    
                    // Create a placeholder user to satisfy app logic without profile API call
                    val user = UserModel(
                        login = studentId,
                        fullName = "Student",
                        faculty = "",
                        group = "",
                        password = pass,
                        accessLevel = 1
                    )
                    
                    // Optional: Save to Room if you want to remember the login
                    userDao.insertUser(user)
                    
                    loginState = LoginState.Success(user)
                } else {
                    loginState = LoginState.Error("Login failed: Invalid credentials")
                }
            } catch (e: Exception) {
                loginState = LoginState.Error("Network error: ${e.message}")
            }
        }
    }
}
