package com.example.campus.Data

data class GpaResponse(
    val success: Boolean,
    val data: GpaData
)

data class GpaData(
    val current_student: CurrentStudent
)

data class CurrentStudent(
    val gpa: Double,
    val rank: Int
)