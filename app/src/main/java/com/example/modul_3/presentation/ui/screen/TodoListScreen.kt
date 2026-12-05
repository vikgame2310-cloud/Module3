package com.example.modul_3.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.modul_3.presentation.ui.component.TodoCard
import com.example.modul_3.presentation.viewmodel.TodoUiState

@Composable
fun TodoListScreen(
    state: TodoUiState,
    onOpen: (Int) -> Unit,
    onToggle: (Int) -> Unit,
    onRetry: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(16.dp).testTag("todo_list_screen")) {
        Text("Список задач", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        when (state) {
            TodoUiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is TodoUiState.Error -> {
                Text(state.message, color = MaterialTheme.colorScheme.error)
                Button(onClick = onRetry) { Text("Повторить") }
            }
            is TodoUiState.Content -> {
                Text("Выполнено: ${state.tasks.count { it.isCompleted }} из ${state.tasks.size}")
                Spacer(Modifier.height(16.dp))
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(state.tasks, key = { it.id }) { task ->
                        TodoCard(task, { onOpen(task.id) }, { onToggle(task.id) })
                    }
                }
            }
        }
    }
}
