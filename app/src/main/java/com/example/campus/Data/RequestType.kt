package com.example.campus.Data
data class LoginRequest(val username: String, val password: String)
data class LoginResponse(val token: String, val message: String)

