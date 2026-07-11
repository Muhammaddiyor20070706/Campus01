package com.example.campus.Data

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST


interface AuthService {
    // Hemis login endpoint
    @POST("rest/v1/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}

interface HemisApiService {
    // Get student profile details
    @GET("rest/v1/account/me")
    suspend fun getStudentProfile(): MeResponse

    // Get GPA and performance
    @GET("rest/v1/education/gpa")
    suspend fun getGpa(): GpaResponse
}