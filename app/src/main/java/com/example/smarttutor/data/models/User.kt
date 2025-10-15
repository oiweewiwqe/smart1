package com.example.smarttutor.data.models

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val interests: List<String> = emptyList(),
    val createdAt: Long = 0L
)