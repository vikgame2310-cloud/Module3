package com.example.modul_3

import com.example.modul_3.data.model.TodoItemDto
import com.example.modul_3.data.repository.TodoRepositoryImpl
import com.example.modul_3.domain.usecase.GetTodosUseCase
import com.example.modul_3.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class TodoUnitTest {
    private fun repository() = TodoRepositoryImpl {
        listOf(
            TodoItemDto(1, "Купить молоко", "2 литра, обезжиренное", false),
            TodoItemDto(2, "Позвонить маме", "Спросить про выходные", true),
            TodoItemDto(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
        )
    }

    @Test
    fun getTodos_returnsThreeTasks() = runBlocking {
        val tasks = GetTodosUseCase(repository())()
        assertEquals(3, tasks.size)
        assertEquals(listOf(1, 2, 3), tasks.map { it.id })
    }

    @Test
    fun toggleTodo_changesCompletedStatus() = runBlocking {
        val repository = repository()
        val getTodos = GetTodosUseCase(repository)
        val toggleTodo = ToggleTodoUseCase(repository)

        assertFalse(getTodos().first { it.id == 1 }.isCompleted)
        toggleTodo(1)
        assertTrue(getTodos().first { it.id == 1 }.isCompleted)
        toggleTodo(1)
        assertFalse(getTodos().first { it.id == 1 }.isCompleted)
    }
}
