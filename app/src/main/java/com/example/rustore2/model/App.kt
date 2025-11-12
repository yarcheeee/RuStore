package com.example.rustore2.model

data class App(
    val id: String,
    val name: String,
    val developer: String,
    val description: String,
    val category: String,
    val icon: Int,
    val ageRating: String,
    val fullDescription: String = "",
    val screenshots: List<Int> = emptyList()

)