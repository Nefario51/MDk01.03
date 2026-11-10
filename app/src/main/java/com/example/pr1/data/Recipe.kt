package com.example.pr1.data

import com.google.gson.annotations.SerializedName

data class Recipe(
    val id: Int,
    val name: String,
    val ingredients: List<String>,
    val difficulty: String,
    val caloriesPerServing: Int
)
