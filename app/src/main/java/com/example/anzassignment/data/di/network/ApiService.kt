package com.example.anzassignment.data.di.network

import com.example.anzassignment.data.model.UserListResponseItem
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("/users")
    suspend fun getUsers() : List<UserListResponseItem>

    @GET("/users/{userId}")
    suspend fun getUserDetails( @Path("userId") userId : Int) : UserListResponseItem

}