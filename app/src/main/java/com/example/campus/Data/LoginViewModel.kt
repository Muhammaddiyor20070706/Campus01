package com.example.campus.Data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
class LoginViewModel(
    private val tokenManager: TokenManager,
    private val apiService: HemisApiService,
    private val authService: AuthService,
    private val userDao: UserDao
) : ViewModel() {

    var loginState by mutableStateOf<LoginState>(LoginState.Idle)

    fun login(studentId: String, pass: String) {
        viewModelScope.launch {
            loginState = LoginState.Loading
            try {
                // Step 1: Login to get the JWT token
                val authResponse = authService.login(LoginRequest(studentId, pass))

                if (authResponse.success) {
                    // Step 2: Save token securely
                    tokenManager.saveToken(authResponse.data.token)

                    // Step 3: Use the token to get user data
                    val profileResponse = apiService.getStudentProfile()
                    if (profileResponse.success) {
                        val profile = profileResponse.data
                        val user = UserModel(
                            Login = profile.login,
                            FullName = profile.full_name,
                            Fakultet = profile.faculty?.name ?: "",
                            Guruh = profile.group?.name ?: "",
                            password = pass, // Storing for local session if needed, though usually not recommended
                            AccesLevel = 1
                        )
                        
                        // Save to Room
                        userDao.insertUser(user)
                        
                        loginState = LoginState.Success(user)
                    } else {
                        loginState = LoginState.Error("Failed to fetch profile")
                    }
                } else {
                    loginState = LoginState.Error("Login failed: Invalid credentials")
                }
            } catch (e: Exception) {
                loginState = LoginState.Error("Network error: ${e.message}")
            }
        }
    }
}