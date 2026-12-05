package com.example.modul_3.navigation

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.modul_3.presentation.ui.screen.TodoDetailScreen
import com.example.modul_3.presentation.ui.screen.TodoListScreen
import com.example.modul_3.presentation.viewmodel.TodoUiState
import com.example.modul_3.presentation.viewmodel.TodoViewModel

@Composable
fun TodoNavGraph(viewModel: TodoViewModel, modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val state by viewModel.state.collectAsState()

    NavHost(navController, startDestination = "list", modifier = modifier) {
        composable("list") {
            TodoListScreen(
                state = state,
                onOpen = { id -> navController.navigate("detail/$id") },
                onToggle = viewModel::toggle,
                onRetry = viewModel::refresh
            )
        }
        composable("detail/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) { entry ->
            val id = entry.arguments?.getInt("id")
            val task = (state as? TodoUiState.Content)?.tasks?.firstOrNull { it.id == id }
            TodoDetailScreen(task, onBack = { navController.popBackStack() })
        }
    }
}
