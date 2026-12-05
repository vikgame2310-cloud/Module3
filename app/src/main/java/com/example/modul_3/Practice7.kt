//package com.example.modul_3
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Scaffold
//import androidx.compose.ui.Modifier
//import androidx.lifecycle.ViewModelProvider
//import androidx.lifecycle.viewmodel.initializer
//import androidx.lifecycle.viewmodel.viewModelFactory
//import com.example.modul_3.data.local.TodoJsonDataSource
//import com.example.modul_3.data.repository.TodoRepositoryImpl
//import com.example.modul_3.domain.usecase.GetTodosUseCase
//import com.example.modul_3.domain.usecase.ToggleTodoUseCase
//import com.example.modul_3.navigation.TodoNavGraph
//import com.example.modul_3.presentation.viewmodel.TodoViewModel
//import com.example.modul_3.ui.theme.Modul_3Theme
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//
//        val factory = viewModelFactory {
//            initializer {
//                val source = TodoJsonDataSource(applicationContext)
//                val repository = TodoRepositoryImpl(source::getTodos)
//                TodoViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
//            }
//        }
//        val viewModel = ViewModelProvider(this, factory)[TodoViewModel::class.java]
//
//        setContent {
//            Modul_3Theme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    TodoNavGraph(viewModel, Modifier.padding(innerPadding))
//                }
//            }
//        }
//    }
//}
