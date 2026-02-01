package com.example.attendance.data.repository

import android.nfc.Tag
import com.example.attendance.data.nfc.NfcAttendanceSender
import com.example.attendance.domain.model.Attendance
import com.example.attendance.domain.repository.AttendanceRepository
import javax.inject.Inject

class AttendanceRepositoryImpl @Inject constructor(
    private val nfcSender: NfcAttendanceSender
) : AttendanceRepository {
    override suspend fun sendAttendance(attendance: Attendance, tag: Tag): Boolean {

        val payload = "${attendance.name},${attendance.id},${attendance.timeStamp}"

        return nfcSender.sendAttendance(tag, payload)
    }
}