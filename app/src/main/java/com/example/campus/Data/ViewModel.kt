package com.example.campus.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    data object Loading : UiState()
    data class Success(val gpa: Double, val rank: Int) : UiState()
    data class Error(val message: String) : UiState()
}

sealed class LoginState {
    data object Idle : LoginState()
    data object Loading : LoginState()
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
                    val data = response.data.currentStudent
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
