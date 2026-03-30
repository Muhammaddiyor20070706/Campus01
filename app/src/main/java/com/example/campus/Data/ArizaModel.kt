package com.example.campus.Data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "arizalar",
    foreignKeys = [
        ForeignKey(
            entity = UserModel::class,
            parentColumns = ["Login"],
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
    val Destination: String,
    val Reason: String,
    val Departure: String,
    val ReturnDate: String,
    val Contact: String = "+998 ",
    val Time: String,
    val state: String
)
