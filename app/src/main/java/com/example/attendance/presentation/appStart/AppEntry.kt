package com.example.attendance.presentation.appStart

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.attendance.presentation.home.HomeScreen
import com.example.attendance.presentation.login.LoginScreen
import com.example.attendance.presentation.login.LoginViewModel

@Composable
fun AppEntry(viewModel: AppStartViewModel = hiltViewModel(), loginViewModel: LoginViewModel = hiltViewModel()) {

    val state by viewModel.state.collectAsState()

    when (state) {
        AppStartState.Loading -> {
            CircularProgressIndicator()
        }

        AppStartState.LoggedIn -> {
            HomeScreen(onLogout = { viewModel.checkUser() })
        }

        AppStartState.LoggedOut -> {
            loginViewModel.reset()
            LoginScreen(onLoginSuccess = {
                viewModel.checkUser()
            })
        }
    }
}