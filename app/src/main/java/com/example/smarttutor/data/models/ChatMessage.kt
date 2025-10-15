package com.example.smarttutor.data.models

data class ChatMessage(
    val id: String = "",
    val userId: String = "",
    val message: String = "",
    val response: String = "",
    val subject: String = "",
    val createdAt: Long = 0L
)