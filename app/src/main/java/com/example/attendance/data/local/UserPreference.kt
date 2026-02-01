package com.example.attendance.data.local

import android.content.Context
import com.example.attendance.domain.model.User
import androidx.core.content.edit

class UserPreference(context: Context) {
    private val prefs = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun saveUser(user: User) {
        prefs.edit {
            putString("name", user.name)
                .putInt("age", user.age)
                .putString("company", user.company)
                .putString("email", user.email)
        }
    }

    fun getUser(): User? {
        val name = prefs.getString("name", null) ?: return null
        return User(
            name,
            prefs.getInt("age", 0),
            prefs.getString("company", "") ?: "",
            prefs.getString("email", "") ?: ""
        )
    }

    fun clearUser() {
        prefs.edit { clear() }
    }
}