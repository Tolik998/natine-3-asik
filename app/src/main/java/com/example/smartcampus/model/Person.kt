package com.example.smartcampus.model

data class Person(
    val id: Int,
    val name: String,
    val role: Role,
    val access: List<Facility> = emptyList()
)
