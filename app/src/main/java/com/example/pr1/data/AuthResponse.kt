package com.example.pr1.data

class AuthResponse (
    val token: String = ""
)
data class RegisterRequest(
    val firstName: String,
    val lastName: String,
    val email: String,
    val password: String,
    val passwordConfirm: String
)