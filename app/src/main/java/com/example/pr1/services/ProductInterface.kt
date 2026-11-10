package com.example.pr1.services

import com.example.pr1.data.Product
import retrofit2.http.Body
import retrofit2.http.POST

interface ProductInterface {
    @POST("products/add")
    suspend fun addProduct(@Body product: Product): Product
}