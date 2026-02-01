package com.example.attendance.presentation.login

data class LoginUiState(
    val name: String = "",
    val age: String = "",
    val company: String = "",
    val email: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val loginSuccess: Boolean = false
)
