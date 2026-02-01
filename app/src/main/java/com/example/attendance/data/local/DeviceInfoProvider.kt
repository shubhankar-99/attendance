package com.example.attendance.data.local

import android.annotation.SuppressLint
import android.content.Context
import android.provider.Settings

class DeviceInfoProvider(private val context: Context) {

    @SuppressLint("HardwareIds")
    fun getAndroidId(): String =
        Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ANDROID_ID
        )
}