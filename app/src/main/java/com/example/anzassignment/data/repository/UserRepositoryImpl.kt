package com.example.anzassignment.data.repository

import com.example.anzassignment.data.di.network.ApiService
import com.example.anzassignment.data.di.network.RetrofitInstance
import com.example.anzassignment.domain.model.UserItem
import com.example.anzassignment.domain.repository.UserRepository
import jakarta.inject.Inject

class UserRepositoryImpl @Inject constructor(private val apiService: ApiService) : UserRepository {

//    private val apiService : ApiService by lazy { RetrofitInstance.getApiService() }

    override suspend fun getUsers(): Result<List<UserItem>> {
        return try {
            val resp = apiService.getUsers()
            val listOfUsers = resp.map {
                UserItem(
                    id = it.id,
                    address = it.address,
                    zip = it.zip,
                    name = it.name,
                    username = it.username,
                    email = it.email,
                    phone = it.phone,
                    state = it.state,
                    company = it.company,
                    country = it.country,
                    photo = it.photo
                )
            }

            Result.success(listOfUsers)

        }catch (e: Exception){
            Result.failure(e)
        }
    }

    override suspend fun getUserDetails(userId: Int): Result<UserItem> {

        return try {
            val response = apiService.getUserDetails(userId)
            val userDetails = UserItem(
                id = response.id,
                address = response.address,
                zip = response.zip,
                name = response.name,
                username = response.username,
                email = response.email,
                phone = response.phone,
                state = response.state,
                company = response.company,
                country = response.country,
                photo = response.photo
            )
            Result.success(userDetails)
        }catch (e: Exception){
            Result.failure(e)
        }
    }


}