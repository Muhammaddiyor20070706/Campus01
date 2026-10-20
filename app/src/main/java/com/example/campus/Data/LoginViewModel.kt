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
    private val userDao: UserDao,
    private val hemisApiService: HemisApiService? = null
) : ViewModel() {

    var loginState by mutableStateOf<LoginState>(LoginState.Idle)

    fun login(studentId: String, pass: String) {
        viewModelScope.launch {
            loginState = LoginState.Loading
            try {
                val authResponse = authService.login(LoginRequest(studentId, pass))

                if (authResponse.success) {
                    tokenManager.saveToken(authResponse.data.token)
                    
                    var fullName = "Student $studentId"
                    var facultyName = ""
                    var groupName = ""

                    // Fetch profile if hemisApiService is available
                    hemisApiService?.let { api ->
                        try {
                            val meResponse = api.getMe()
                            if (meResponse.success) {
                                meResponse.data.fullName.let { if (it.isNotBlank()) fullName = it }
                                meResponse.data.faculty?.name?.let { facultyName = it }
                                meResponse.data.group?.name?.let { groupName = it }
                            }
                        } catch (e: Exception) {
                            // Non-critical API failure; proceed with fallback profile
                        }
                    }

                    val user = UserModel(
                        login = studentId,
                        fullName = fullName,
                        faculty = facultyName,
                        group = groupName,
                        password = pass,
                        accessLevel = 1
                    )
                    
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
