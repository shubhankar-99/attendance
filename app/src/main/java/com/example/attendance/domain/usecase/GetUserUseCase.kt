package com.example.attendance.domain.usecase

import com.example.attendance.domain.repository.UserRepository

class GetUserUseCase(val userRepo: UserRepository) {
    suspend operator fun invoke() = userRepo.getUser()
}