package com.example.todoappkmp.model

data class TodoItem(
    val id: String,
    val task: String,
    val isCompleted: Boolean = false
)
