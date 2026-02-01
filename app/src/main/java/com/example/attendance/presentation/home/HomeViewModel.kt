package com.example.attendance.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.attendance.domain.model.Attendance
import com.example.attendance.domain.model.User
import com.example.attendance.domain.usecase.GetAndroidIdUseCase
import com.example.attendance.domain.usecase.GetUserUseCase
import com.example.attendance.domain.usecase.LogoutUseCase
import com.example.attendance.domain.usecase.SendAttendanceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase,
    private val getAndroidIdUseCase: GetAndroidIdUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val sendAttendanceUseCase: SendAttendanceUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState

    private val _attendanceState = MutableStateFlow<AttendanceUiState>(AttendanceUiState.Idle)
    val attendanceUiState: StateFlow<AttendanceUiState> = _attendanceState


    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            val user = getUserUseCase()
            val androidId = getAndroidIdUseCase()

            _uiState.value =
                if (user == null) HomeUiState.Empty else HomeUiState.Success(user, androidId)
        }
    }

    fun onLogoutClick() {
        viewModelScope.launch {
            logoutUseCase()
            _uiState.value = HomeUiState.Empty
        }
    }

    fun onNfcTagDetected(tag: android.nfc.Tag){
        val currentState = _uiState.value
        if(currentState is HomeUiState.Success){
            sendAttendance(currentState.user, currentState.androidId,tag)
        }
    }

    private fun sendAttendance(user: User, androidId: String, tag: android.nfc.Tag) {
        viewModelScope.launch {
            _attendanceState.value = AttendanceUiState.Sending
            val success = sendAttendanceUseCase(
                Attendance(
                    name = user.name,
                    id = androidId,
                    timeStamp = System.currentTimeMillis()
                ),
                tag
            )

            _attendanceState.value =
                if (success) AttendanceUiState.Success else AttendanceUiState.Error("NFC send failed")
        }
    }
}