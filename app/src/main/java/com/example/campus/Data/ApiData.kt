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
    val rank: Int,
    var Login: String,
    var FullName: String,
    var Fakultet: String,
    var password: String
)

data class MeResponse(
    val success: Boolean,
    val data: StudentProfile
)

data class StudentProfile(
    val student_id_number: String,
    val full_name: String,
    val faculty: NameWrapper?,
    val group: NameWrapper?,
    val login: String
)

data class NameWrapper(val name: String)
