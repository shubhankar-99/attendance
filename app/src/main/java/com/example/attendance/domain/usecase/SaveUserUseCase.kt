package com.example.attendance.domain.usecase

import com.example.attendance.domain.model.User
import com.example.attendance.domain.repository.UserRepository

class SaveUserUseCase(private val userRepo: UserRepository) {
    suspend operator fun invoke(user: User) = userRepo.saveUser(user)
}