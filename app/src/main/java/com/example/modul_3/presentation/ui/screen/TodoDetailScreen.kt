package com.example.modul_3.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.modul_3.domain.model.TodoItem

@Composable
fun TodoDetailScreen(task: TodoItem?, onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(16.dp).testTag("todo_detail_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Детали задачи", style = MaterialTheme.typography.headlineMedium)
        if (task != null) {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(task.title, style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.testTag("todo_detail_title"))
                    Text("Описание", style = MaterialTheme.typography.titleMedium)
                    Text(task.description, style = MaterialTheme.typography.bodyLarge)
                    Text("Статус: ${if (task.isCompleted) "Выполнено" else "Не выполнено"}",
                        color = MaterialTheme.colorScheme.primary)
                }
            }
        } else {
            Text("Задача недоступна")
        }
        Button(onClick = onBack, modifier = Modifier.testTag("todo_back")) {
            Text("Назад")
        }
    }
}
