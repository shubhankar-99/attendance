package com.example.attendance.data.repository

import com.example.attendance.data.local.DeviceInfoProvider
import com.example.attendance.data.local.UserPreference
import com.example.attendance.domain.model.User
import com.example.attendance.domain.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepositoryImpl(
    private val userPreference: UserPreference,
    private val deviceInfoProvider: DeviceInfoProvider
) : UserRepository {
    override suspend fun saveUser(user: User) {
        withContext(Dispatchers.IO) {
            userPreference.saveUser(user)
        }
    }

    override suspend fun getUser(): User? =
        withContext(Dispatchers.IO) {
            userPreference.getUser()
        }

    override suspend fun getAndroidId(): String =
        withContext(Dispatchers.Default) {
            deviceInfoProvider.getAndroidId()
        }

    override suspend fun clearUser() {
        withContext(Dispatchers.IO){
            userPreference.clearUser()
        }
    }
}