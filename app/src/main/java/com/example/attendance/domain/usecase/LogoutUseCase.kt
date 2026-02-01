package com.example.attendance.domain.usecase

import com.example.attendance.domain.repository.UserRepository

class LogoutUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke() = userRepository.clearUser()
}