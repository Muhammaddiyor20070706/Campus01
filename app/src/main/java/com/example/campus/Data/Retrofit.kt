package com.example.campus.Data

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST


interface AuthService {
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}
interface HemisApiService {
    @GET("api/student/gpa")
    suspend fun getGpa(
        @Header("x-student-id") studentId: String
    ): GpaResponse
}