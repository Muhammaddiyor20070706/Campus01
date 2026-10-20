package com.example.campus.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ArizaViewModel(private val repository: ArizaRepository) : ViewModel() {

    private val _requests = MutableStateFlow<List<ArizaModel>>(emptyList())
    val requests: StateFlow<List<ArizaModel>> = _requests.asStateFlow()

    private val _isSubmitting = MutableStateFlow(false)
    val isSubmitting: StateFlow<Boolean> = _isSubmitting.asStateFlow()

    fun observeUserRequests(userLogin: String) {
        viewModelScope.launch {
            repository.syncUserRequestsFromFirestore(userLogin)
            repository.getRequestsByUser(userLogin).collect { list ->
                _requests.value = list
            }
        }
    }

    fun submitRequest(
        userLogin: String,
        destination: String,
        reason: String,
        departureDate: String,
        returnDate: String,
        contact: String,
        recipient: String,
        time: Long,
        floor: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            _isSubmitting.value = true
            try {
                repository.submitAriza(
                    userLogin = userLogin,
                    destination = destination,
                    reason = reason,
                    departureDate = departureDate,
                    returnDate = returnDate,
                    contact = contact,
                    recipient = recipient,
                    time = time,
                    floor = floor
                )
                onSuccess()
            } finally {
                _isSubmitting.value = false
            }
        }
    }
}
