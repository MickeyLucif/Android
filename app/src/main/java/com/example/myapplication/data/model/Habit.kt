package com.example.myapplication.data.model


data class Habit(
    val id: Int = 0,
    val title: String,
    val description: String = "",
    val category: String
)
