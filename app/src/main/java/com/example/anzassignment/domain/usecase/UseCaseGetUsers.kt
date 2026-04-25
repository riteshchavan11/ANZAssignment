package com.example.anzassignment.domain.usecase

import com.example.anzassignment.data.repository.UserRepositoryImpl
import com.example.anzassignment.domain.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class UseCaseGetUsers @Inject constructor(private val userRepository: UserRepository) {

    operator fun invoke() = flow {
        val response = userRepository.getUsers()
        emit(response)
    }.catch {
        emit(Result.failure(it))
    }

}