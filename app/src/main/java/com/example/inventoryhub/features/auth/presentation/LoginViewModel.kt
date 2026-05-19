package com.example.inventoryhub.features.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryhub.core.ui.AppError
import com.example.inventoryhub.core.ui.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val uiState: StateFlow<UiState<Unit>> = _uiState.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            if (email.isBlank() || password.isBlank()) {
                _uiState.value = UiState.Error(AppError.Validation("Fields cannot be empty"))
                return@launch
            }

            _uiState.value = UiState.Loading
            delay(2000) // Simulate network call

            if (email == "admin@example.com" && password == "password") {
                _uiState.value = UiState.Success(Unit)
            } else {
                _uiState.value = UiState.Error(AppError.Unauthorized)
            }
        }
    }

    fun resetState() {
        _uiState.value = UiState.Idle
    }
}