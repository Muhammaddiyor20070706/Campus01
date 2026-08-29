package com.example.campus.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "arizalar",
    foreignKeys = [
        ForeignKey(
            entity = UserModel::class,
            parentColumns = ["login"],
            childColumns = ["userLogin"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["userLogin"])]
)
data class ArizaModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userLogin: String,
    val destination: String,
    val reason: String,
    val departureDate: String,
    val returnDate: String,
    val contact: String = "+998 ",
    val time: String,
    val state: String
)
