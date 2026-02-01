package com.example.attendance

import android.app.PendingIntent
import android.content.Intent
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.attendance.presentation.appStart.AppEntry
import com.example.attendance.presentation.appStart.AppStartViewModel
import com.example.attendance.presentation.home.HomeViewModel
import com.example.attendance.ui.theme.AttendanceTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val appStartViewModel: AppStartViewModel by viewModels()
    private val homeViewModel: HomeViewModel by viewModels()

    private lateinit var nfcAdapter: NfcAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        nfcAdapter = NfcAdapter.getDefaultAdapter(this)

        enableEdgeToEdge()

        setContent {
            AttendanceTheme {
                AppEntry()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if(appStartViewModel.isLoggedIn()){
            enableNfcForegroundDispatch()
        }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)

        val tag = intent?.getParcelableExtra<Tag>(NfcAdapter.EXTRA_TAG)
        tag?.let{
            homeViewModel.onNfcTagDetected(it)
        }
    }

    override fun onPause() {
        super.onPause()

        nfcAdapter.disableForegroundDispatch(this)
    }

    private fun enableNfcForegroundDispatch(){
        val intent = Intent(this, javaClass).apply {
            addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
        }

        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_MUTABLE
        )

        nfcAdapter.enableForegroundDispatch(
            this,
            pendingIntent,
            null,
            null
        )
    }
}