package com.example.attendance.presentation.home

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.attendance.domain.model.User
import com.example.attendance.ui.theme.AttendanceTheme

@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel(), onLogout: () -> Unit) {

    val state by viewModel.uiState.collectAsState()
    val attendanceUiState by viewModel.attendanceUiState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(attendanceUiState) {
        if (attendanceUiState is AttendanceUiState.Success) {
            Toast.makeText(context, "Attendance sent!", Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.refresh()
    }

    LaunchedEffect(state) {
        if (state is HomeUiState.Empty) {
            onLogout()
        }
    }


    HomeContent(
        state = state,
        onLogoutClick = {
            viewModel.onLogoutClick()
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContent(state: HomeUiState, onLogoutClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Attendance") },
                actions = {
                    if (state is HomeUiState.Success) {
                        IconButton(onClick = onLogoutClick) {
                            Icon(
                                imageVector = Icons.Default.Logout,
                                contentDescription = "Logout"
                            )
                        }
                    }
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                HomeUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                HomeUiState.Empty -> {
                    Text(
                        text = "No user data available",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is HomeUiState.Success -> {

                    UserInfoCard(state)
                }
            }
        }
    }
}

@Composable
private fun UserInfoCard(state: HomeUiState.Success) {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "Tap on the device to mark your attendance",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            InfoRow(label = "Name", value = state.user.name)
            InfoRow(label = "Age", value = state.user.age.toString())
            InfoRow(label = "Company", value = state.user.company)
            InfoRow(label = "E-mail", value = state.user.email)

            Divider()

            InfoRow(
                label = "Id",
                value = state.androidId
            )
        }
    }
}

@Composable
private fun InfoRow(
    label: String,
    value: String
) {
    Column {
        Column(modifier = Modifier.padding(vertical = 4.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewHomeScreenSuccess() {
    AttendanceTheme {
        HomeContent(
            state =
                HomeUiState.Success(
                    user = User(
                        name = "Shubhankar Saxena",
                        age = 26,
                        company = "Zeta",
                        email = "shubhankars@zeta.tech"
                    ), androidId = "HFKHJWREKGFJSDKV"
                ),
            onLogoutClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHomeScreenEmpty() {
    HomeContent(
        state =
            HomeUiState.Empty,
        onLogoutClick = {},
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewHomeScreenLoading() {
    HomeContent(
        state =
            HomeUiState.Loading,
        onLogoutClick = {},
    )
}