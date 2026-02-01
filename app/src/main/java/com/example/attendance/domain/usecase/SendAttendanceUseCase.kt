package com.example.attendance.domain.usecase

import com.example.attendance.domain.model.Attendance
import com.example.attendance.domain.repository.AttendanceRepository

class SendAttendanceUseCase(private val attendanceRepository: AttendanceRepository) {
    suspend operator fun invoke(attendance: Attendance, tag: android.nfc.Tag) =
        attendanceRepository.sendAttendance(attendance,tag)
}