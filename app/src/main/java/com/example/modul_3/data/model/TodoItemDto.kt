package com.example.modul_3.data.model

import com.example.modul_3.domain.model.TodoItem

data class TodoItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)

fun TodoItemDto.toDomain() = TodoItem(id, title, description, isCompleted)
