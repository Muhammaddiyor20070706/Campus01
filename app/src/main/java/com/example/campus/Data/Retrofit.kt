package com.example.campus.data

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthService {
    // Hemis login endpoint
    @POST("rest/v1/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}

interface HemisApiService {
    @GET("rest/v1/student/gpa")
    suspend fun getGpa(): GpaResponse

    @GET("rest/v1/student/me")
    suspend fun getMe(): MeResponse
}
