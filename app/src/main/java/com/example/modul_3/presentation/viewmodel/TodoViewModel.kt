package com.example.modul_3.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.modul_3.domain.model.TodoItem
import com.example.modul_3.domain.usecase.GetTodosUseCase
import com.example.modul_3.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface TodoUiState {
    data object Loading : TodoUiState
    data class Content(val tasks: List<TodoItem>) : TodoUiState
    data class Error(val message: String) : TodoUiState
}

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<TodoUiState>(TodoUiState.Loading)
    val state = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _state.value = TodoUiState.Loading
            try {
                _state.value = TodoUiState.Content(getTodos())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = TodoUiState.Error(e.message ?: "Ошибка загрузки задач")
            }
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            try {
                toggleTodo(id)
                _state.value = TodoUiState.Content(getTodos())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = TodoUiState.Error(e.message ?: "Ошибка изменения статуса")
            }
        }
    }
}
