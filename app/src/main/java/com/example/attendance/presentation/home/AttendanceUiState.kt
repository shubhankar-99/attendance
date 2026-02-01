package com.example.attendance.presentation.home

sealed class AttendanceUiState{

    object Idle: AttendanceUiState()

    object Sending: AttendanceUiState()

    object Success: AttendanceUiState()

    data class Error(val message: String): AttendanceUiState()
}