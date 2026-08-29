package com.example.campus.data

import com.google.gson.annotations.SerializedName

data class GpaResponse(
    val success: Boolean,
    val data: GpaData
)

data class GpaData(
    @SerializedName("current_student")
    val currentStudent: CurrentStudent
)

data class CurrentStudent(
    val gpa: Double,
    val rank: Int,
    val login: String,
    @SerializedName("full_name")
    val fullName: String,
    @SerializedName("faculty_name")
    val facultyName: String,
    val password: String
)

data class MeResponse(
    val success: Boolean,
    val data: StudentProfile
)

data class StudentProfile(
    @SerializedName("student_id_number")
    val studentIdNumber: String,
    @SerializedName("full_name")
    val fullName: String,
    val faculty: NameWrapper?,
    val group: NameWrapper?,
    val login: String
)

data class NameWrapper(val name: String)
