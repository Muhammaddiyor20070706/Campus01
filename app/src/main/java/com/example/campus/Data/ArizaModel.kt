package com.example.campus.Data

import androidx.compose.runtime.MutableState


data class ArizaModel(
    val User: UserModel,
    val Destination: String,
    val Reason: String,
    val Departure: String,
    val ReturnDate: String,
    val Contact: String = "+998 ",
    val Time: String,

    val state: MutableState<String>
)
enum class State{
    Waiting,
    Approved,
    Rejected
}
