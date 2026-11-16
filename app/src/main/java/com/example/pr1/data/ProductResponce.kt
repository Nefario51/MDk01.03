package com.example.pr1.data

data class ProductsResponse(
    val items: List<ProductRecord> = emptyList(),
    val page: Int = 0,
    val perPage: Int = 0,
    val totalItems: Int = 0,
    val totalPages: Int = 0
)
