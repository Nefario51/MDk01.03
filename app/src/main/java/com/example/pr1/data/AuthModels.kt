package com.example.pr1.data

data class RegisterRequest(
    val firstName: String,
    val lastName: String,
    val email: String,
    val password: String,
    val passwordConfirm: String
)

data class AuthRequest(
    val identity: String,
    val password: String
)

data class AuthResponse(
    val token: String = ""
)
