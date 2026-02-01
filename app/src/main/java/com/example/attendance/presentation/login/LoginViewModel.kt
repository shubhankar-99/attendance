package com.example.attendance.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.attendance.domain.model.User
import com.example.attendance.domain.usecase.SaveUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(private val saveUserUseCase: SaveUserUseCase) :
    ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState

    fun onNameChange(value: String) = _uiState.update { it.copy(name = value) }

    fun onAgeChange(value: String) = _uiState.update { it.copy(age = value) }

    fun onCompanyChange(value: String) = _uiState.update { it.copy(company = value) }

    fun onEmailChange(value: String) = _uiState.update { it.copy(email = value) }

    fun onLoginClick(
    ) {
        viewModelScope.launch {

            _uiState.update { it.copy(isLoading = true) }
            val user = User(
                _uiState.value.name,
                _uiState.value.age.toIntOrNull() ?: 0,
                _uiState.value.company,
                _uiState.value.email
            )
            saveUserUseCase(user)

            _uiState.update {
                it.copy(
                    isLoading = false,
                    loginSuccess = true
                )
            }
        }
    }

    fun reset() {
        _uiState.value = LoginUiState()
    }
}