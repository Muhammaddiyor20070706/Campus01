package com.example.campus.Data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// Simple state to track if we are loading, have data, or have an error
sealed class UiState {
    object Loading : UiState()
    data class Success(val gpa: Double, val rank: Int) : UiState()
    data class Error(val message: String) : UiState()
}
// Define a state specifically for login results
sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val user: UserModel) : LoginState()
    data class Error(val message: String) : LoginState()
}


class HemisViewModel(private val apiService: HemisApiService) : ViewModel() {

    private val _gpaState = MutableStateFlow<UiState>(UiState.Loading)
    val gpaState: StateFlow<UiState> = _gpaState

    fun fetchStudentGpa() {
        viewModelScope.launch {
            _gpaState.value = UiState.Loading
            try {
                val response = apiService.getGpa()
                if (response.success) {
                    val data = response.data.current_student
                    _gpaState.value = UiState.Success(data.gpa, data.rank)
                } else {
                    _gpaState.value = UiState.Error("Failed to load data")
                }
            } catch (e: Exception) {
                _gpaState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}