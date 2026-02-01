package com.example.attendance.presentation.appStart

sealed class AppStartState {
    object Loading : AppStartState()
    object LoggedOut : AppStartState()
    object LoggedIn : AppStartState()
}