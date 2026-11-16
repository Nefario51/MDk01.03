package com.example.pr1.services

import com.example.pr1.data.AuthRequest
import com.example.pr1.data.AuthResponse
import com.example.pr1.data.Product
import com.example.pr1.data.ProductsResponse
import com.example.pr1.data.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ProductInterface {
    @POST("products/add")
    suspend fun addProduct(@Body product: Product): Product

    @POST("users/records")
    suspend fun registerUser(@Body request: RegisterRequest): Any

    @POST("users/auth-with-password")
    suspend fun authUser(@Body request: AuthRequest): AuthResponse

    @GET("products/records")
    suspend fun getProducts(
        @Header("Authorization") token: String? = null
    ): ProductsResponse
}
