package com.example.attendance.domain.usecase

import com.example.attendance.domain.repository.UserRepository

class GetAndroidIdUseCase(private val userRepo: UserRepository) {
    suspend operator fun invoke() = userRepo.getAndroidId()
}