package com.example.attendance.presentation.home

import com.example.attendance.domain.model.User

sealed class HomeUiState {

    object Loading: HomeUiState()

    object Empty: HomeUiState()

    data class Success(
        val user: User,
        val androidId: String
    ): HomeUiState()
}