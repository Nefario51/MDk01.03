package com.example.pr1.services

import com.example.pr1.data.AuthRequest
import com.example.pr1.data.AuthResponse
import com.example.pr1.data.RegisterRequest
import com.example.pr1.data.User
import com.example.pr1.data.UsersResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface UserInterface {
    @GET("users")
    suspend fun getAllUsers(): UsersResponse

    @DELETE("users/{id}")
    suspend fun deleteUserBuId(@Path("id") id: Int): User

    @POST("users/records")
    suspend fun registerUser(@Body request: RegisterRequest): Any

    @POST("users/auth-with-password")
    suspend fun authUser(@Body request: AuthRequest): AuthResponse
}
