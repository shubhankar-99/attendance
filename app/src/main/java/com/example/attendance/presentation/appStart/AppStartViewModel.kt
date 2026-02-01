package com.example.attendance.presentation.appStart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.attendance.domain.usecase.GetUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppStartViewModel @Inject constructor(private val getUserUseCase: GetUserUseCase) :
    ViewModel() {

    private val _state = MutableStateFlow<AppStartState>(AppStartState.Loading)
    val state: StateFlow<AppStartState> = _state

    init {
        checkUser()
    }

    fun isLoggedIn(): Boolean = state.value is AppStartState.LoggedIn

    fun checkUser() {
        viewModelScope.launch {
            val user = getUserUseCase()
            _state.value = if (user == null) AppStartState.LoggedOut else AppStartState.LoggedIn
        }
    }
}