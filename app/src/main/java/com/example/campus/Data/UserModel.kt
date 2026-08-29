package com.example.campus.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserModel(
    @PrimaryKey
    var login: String,
    var fullName: String,
    var faculty: String,
    var group: String,
    var floor: String = "",
    var room: String = "",
    var password: String,
    var accessLevel: Int = 1
)
