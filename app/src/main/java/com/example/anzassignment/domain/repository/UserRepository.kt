package com.example.anzassignment.domain.repository

import com.example.anzassignment.domain.model.UserItem

interface UserRepository {

    suspend fun getUsers() : Result<List<UserItem>>

    suspend fun getUserDetails(userId : Int) : Result<UserItem>

}