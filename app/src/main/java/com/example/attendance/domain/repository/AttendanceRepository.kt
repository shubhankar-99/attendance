package com.example.attendance.domain.repository

import com.example.attendance.domain.model.Attendance

interface AttendanceRepository {

    suspend fun sendAttendance(attendance: Attendance, tag:android.nfc.Tag): Boolean
}