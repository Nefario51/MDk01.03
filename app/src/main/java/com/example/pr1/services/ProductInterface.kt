package com.example.pr1.services

import com.example.pr1.data.Product
import com.example.pr1.data.ProductsResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ProductInterface {
    @POST("products/add")
    suspend fun addProduct(@Body product: Product): Product

    @GET("products/records")
    suspend fun getProducts(
        @Header("Authorization") token: String? = null
    ): ProductsResponse
}
