package com.example.modul_3.data.repository

import com.example.modul_3.data.model.TodoItemDto
import com.example.modul_3.data.model.toDomain
import com.example.modul_3.domain.model.TodoItem
import com.example.modul_3.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(
    private val loadTodos: () -> List<TodoItemDto>
) : TodoRepository {
    private val mutex = Mutex()
    private var cache: List<TodoItem>? = null

    private suspend fun loadIfNeeded(): List<TodoItem> {
        return cache ?: withContext(Dispatchers.IO) {
            loadTodos().map { it.toDomain() }
        }.also { cache = it }
    }

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock {
        loadIfNeeded().toList()
    }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            cache = loadIfNeeded().map { task ->
                if (task.id == id) task.copy(isCompleted = !task.isCompleted)
                else task
            }
        }
    }
}
