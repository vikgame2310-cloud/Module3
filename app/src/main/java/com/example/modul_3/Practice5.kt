//
//package com.example.modul_3
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import androidx.navigation.compose.rememberNavController
//import com.example.modul_3.ui.theme.Modul_3Theme
//
//class MainActivity : ComponentActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//
//        setContent {
//            Modul_3Theme {
//                Scaffold(
//                    modifier = Modifier.fillMaxSize()
//                ) { innerPadding ->
//                    NavigationApp(
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun NavigationApp(modifier: Modifier = Modifier) {
//
//    val navController = rememberNavController()
//
//    NavHost(
//        navController = navController,
//        startDestination = "Home",
//        modifier = modifier
//    ) {
//        composable("Home") {
//            HomeScreen(
//                onNavigate = {
//                    navController.navigate("Details")
//                }
//            )
//        }
//
//        composable("Details") {
//            DetailsScreen(
//                onBack = {
//                    navController.popBackStack()
//                }
//            )
//        }
//    }
//}
//
//@Composable
//fun HomeScreen(onNavigate: () -> Unit) {
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(24.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        Text(
//            text = "Главный экран",
//            style = MaterialTheme.typography.headlineMedium
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text("Home")
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Button(onClick = onNavigate) {
//            Text("Перейти к деталям")
//        }
//    }
//}
//
//@Composable
//fun DetailsScreen(onBack: () -> Unit) {
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(24.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        Text(
//            text = "Детальный экран",
//            style = MaterialTheme.typography.headlineMedium
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text("Details")
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text("Навигация успешно выполнена!")
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Button(onClick = onBack) {
//            Text("Назад")
//        }
//    }
//}
