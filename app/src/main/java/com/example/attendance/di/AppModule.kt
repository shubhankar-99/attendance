package com.example.attendance.di

import android.content.Context
import com.example.attendance.data.local.DeviceInfoProvider
import com.example.attendance.data.local.UserPreference
import com.example.attendance.data.nfc.NfcAttendanceSender
import com.example.attendance.data.repository.AttendanceRepositoryImpl
import com.example.attendance.data.repository.UserRepositoryImpl
import com.example.attendance.domain.repository.AttendanceRepository
import com.example.attendance.domain.repository.UserRepository
import com.example.attendance.domain.usecase.GetAndroidIdUseCase
import com.example.attendance.domain.usecase.GetUserUseCase
import com.example.attendance.domain.usecase.LogoutUseCase
import com.example.attendance.domain.usecase.SaveUserUseCase
import com.example.attendance.domain.usecase.SendAttendanceUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // Providing LOCAL DATA

    @Provides
    @Singleton
    fun providesUserPreferences(
        @ApplicationContext context: Context
    ): UserPreference {
        return UserPreference(context)
    }

    @Provides
    @Singleton
    fun providesDeviceInfoProvider(
        @ApplicationContext context: Context
    ): DeviceInfoProvider {
        return DeviceInfoProvider(context)
    }

    // Providing NFC

    @Provides
    @Singleton
    fun providesNfcAttendanceSender(): NfcAttendanceSender {
        return NfcAttendanceSender()
    }

    // Providing Repositories

    @Provides
    @Singleton
    fun providesUserRepository(
        userPreference: UserPreference,
        deviceInfoProvider: DeviceInfoProvider
    ): UserRepository {
        return UserRepositoryImpl(
            userPreference,
            deviceInfoProvider
        )
    }

    @Provides
    @Singleton
    fun providesAttendanceRepository(nfcAttendanceSender: NfcAttendanceSender): AttendanceRepository {
        return AttendanceRepositoryImpl(nfcAttendanceSender)
    }

    // Providing Use Cases

    @Provides
    fun providesSendAttendanceUseCase(
        attendanceRepository: AttendanceRepository
    ): SendAttendanceUseCase {
        return SendAttendanceUseCase(attendanceRepository)
    }

    @Provides
    fun providesSaveUserUseCase(userRepository: UserRepository): SaveUserUseCase {
        return SaveUserUseCase(userRepository)
    }

    @Provides
    fun providesLogoutUserUseCase(userRepository: UserRepository): LogoutUseCase {
        return LogoutUseCase(userRepository)
    }

    @Provides
    fun providesGetUserUseCase(userRepository: UserRepository): GetUserUseCase {
        return GetUserUseCase(userRepository)
    }

    @Provides
    fun providesGetAndroidIdUseCase(userRepository: UserRepository): GetAndroidIdUseCase {
        return GetAndroidIdUseCase(userRepository)
    }
}