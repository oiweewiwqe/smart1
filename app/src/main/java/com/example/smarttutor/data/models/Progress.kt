package com.example.smarttutor.data.models

data class Progress(
    val id: String = "",
    val userId: String = "",
    val questionsAsked: Int = 0,
    val tasksCompleted: Int = 0,
    val testsPassed: Int = 0,
    val updatedAt: Long = 0L
)