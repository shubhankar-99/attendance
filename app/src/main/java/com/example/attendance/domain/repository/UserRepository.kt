package com.example.attendance.domain.repository

import com.example.attendance.domain.model.User

interface UserRepository {

    suspend fun saveUser(user: User)

    suspend fun getUser(): User?

    suspend fun getAndroidId(): String

    suspend fun clearUser()
}