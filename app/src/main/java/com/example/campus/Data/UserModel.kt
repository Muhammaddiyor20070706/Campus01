package com.example.campus.Data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserModel(
    @PrimaryKey
    var Login: String,
    var FullName: String,
    var Fakultet: String,
    var Guruh: String,
    var Qavat: String="",
    var Xona: String="",
    var password: String,
    var AccesLevel: Int=1
)
