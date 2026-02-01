package com.example.attendance.data.nfc

import android.nfc.NdefMessage
import android.nfc.NdefRecord
import android.nfc.Tag
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.nio.charset.Charset

class NfcAttendanceSender {

    suspend fun sendAttendance(tag: Tag, payload: String): Boolean =
        withContext(Dispatchers.IO) {
            try {
                val message = createAttendanceMessage(payload)

                val ndef = android.nfc.tech.Ndef.get(tag)
                ndef.connect()
                ndef.writeNdefMessage(message)
                ndef.close()
                true
            } catch (e: Exception) {
                false
            }
        }

    private fun createAttendanceMessage(payload: String): NdefMessage {
        val record = NdefRecord.createMime(
            "text/plain",
            payload.toByteArray(Charset.forName("UTF-8"))
        )

        return NdefMessage(arrayOf(record))
    }
}