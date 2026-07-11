package com.example.campus.Data
data class LoginRequest(
    val login: String, // Student ID
    val password: String
)

data class LoginResponse(
    val success: Boolean,
    val data: TokenData
)

data class TokenData(val token: String)
