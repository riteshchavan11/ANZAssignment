package com.example.anzassignment

import com.example.anzassignment.domain.model.UserItem
import com.example.anzassignment.domain.repository.UserRepository

class FakeRepository : UserRepository {

    var shouldReturnError = false

    override suspend fun getUsers(): Result<List<UserItem>> {
        return if(shouldReturnError){
            Result.failure(Exception("API Error"))
        }else{
            Result.success(
                listOf(
                    UserItem(
                        id = 1,
                        name = "Ritesh",
                        username = "ritesh123",
                        email = "test@test.com",
                        phone = "1234567890",
                        address = "Pune",
                        state = "MH",
                        country = "India",
                        zip = "411001",
                        company = "ABC",
                        photo = ""
                    )
                )
            )
        }
    }

    override suspend fun getUserDetails(userId: Int): Result<UserItem> {
        return if(shouldReturnError){
            Result.failure(Exception("API Error"))
        }else{
            Result.success(
                UserItem(
                    id = 1,
                    name = "Ritesh",
                    username = "ritesh123",
                    email = "test@test.com",
                    phone = "1234567890",
                    address = "Pune",
                    state = "MH",
                    country = "India",
                    zip = "411001",
                    company = "ABC",
                    photo = ""
                )
            )
        }
    }
}