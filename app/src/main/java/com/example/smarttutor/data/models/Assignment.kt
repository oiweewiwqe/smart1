package com.example.smarttutor.data.models

data class Assignment(
    val id: String = "",
    val userId: String = "",
    val title: String = "",
    val description: String = "",
    val subject: String = "",
    val status: String = "pending", // pending, in_progress, completed
    val createdAt: Long = 0L,
    val deadline: Long? = null
)