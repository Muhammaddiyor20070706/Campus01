package com.example.campus.Data

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST


interface AuthService {
    // Hemis login endpoint
    @POST("/rest/v1/auth/my-hemis-login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}

interface HemisApiService {
    // Get student profile details
    @GET("/dashboard")
    suspend fun getStudentProfile(): MeResponse

    // Get GPA and performance
    @GET("/dashboard/eduplan?active-tab=gpa")
    suspend fun getGpa(): GpaResponse
}