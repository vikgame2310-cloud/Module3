//
//package com.example.modul_3
//
//import android.os.Bundle
//import android.util.Log
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.annotation.DrawableRes
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.unit.dp
//import com.example.modul_3.ui.theme.Modul_3Theme
//
//data class ListItem(
//    val title: String,
//    val description: String,
//    @param:DrawableRes val imageResource: Int
//)
//
//val itemList = listOf(
//    ListItem("Камера", "Создание фотографий",
//        android.R.drawable.ic_menu_camera),
//    ListItem("Галерея", "Просмотр изображений",
//        android.R.drawable.ic_menu_gallery),
//    ListItem("Карты", "Навигация по городу",
//        android.R.drawable.ic_menu_mapmode),
//    ListItem("Компас", "Определение направления",
//        android.R.drawable.ic_menu_compass),
//    ListItem("Телефон", "Совершение звонков",
//        android.R.drawable.ic_menu_call),
//    ListItem("Календарь", "Планирование событий",
//        android.R.drawable.ic_menu_my_calendar),
//    ListItem("Поиск", "Поиск информации",
//        android.R.drawable.ic_menu_search),
//    ListItem("Настройки", "Управление устройством",
//        android.R.drawable.ic_menu_manage),
//    ListItem("Редактор", "Редактирование данных",
//        android.R.drawable.ic_menu_edit),
//    ListItem("Загрузки", "Загрузка файлов",
//        android.R.drawable.stat_sys_download),
//    ListItem("Информация", "Сведения о приложении",
//        android.R.drawable.ic_menu_info_details),
//    ListItem("Помощь", "Справочная информация",
//        android.R.drawable.ic_menu_help)
//)
//
//class MainActivity : ComponentActivity() {
//
//    private val TAG = "Practice3"
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        Log.d(TAG, "onCreate")
//
//        enableEdgeToEdge()
//
//        setContent {
//            Modul_3Theme {
//                Scaffold(
//                    modifier = Modifier.fillMaxSize()
//                ) { innerPadding ->
//                    ItemListScreen(
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
//    }
//
//    override fun onStart() {
//        super.onStart()
//        Log.d(TAG, "onStart")
//    }
//
//    override fun onResume() {
//        super.onResume()
//        Log.d(TAG, "onResume")
//    }
//
//    override fun onPause() {
//        super.onPause()
//        Log.d(TAG, "onPause")
//    }
//
//    override fun onStop() {
//        super.onStop()
//        Log.d(TAG, "onStop")
//    }
//
//    override fun onDestroy() {
//        super.onDestroy()
//        Log.d(TAG, "onDestroy")
//    }
//}
//
//@Composable
//fun ItemListScreen(modifier: Modifier = Modifier) {
//    Column(
//        modifier = modifier.fillMaxSize()
//    ) {
//        Text(
//            text = "Каталог приложений",
//            style = MaterialTheme.typography.headlineMedium,
//            modifier = Modifier.padding(16.dp)
//        )
//
//        LazyColumn(
//            modifier = Modifier.fillMaxWidth(),
//            contentPadding = PaddingValues(12.dp),
//            verticalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            items(itemList) { item ->
//                ItemCard(item)
//            }
//        }
//    }
//}
//
//@Composable
//fun ItemCard(item: ListItem) {
//    Card(
//        modifier = Modifier.fillMaxWidth(),
//        elevation = CardDefaults.cardElevation(
//            defaultElevation = 3.dp
//        )
//    ) {
//        Row(
//            modifier = Modifier.padding(16.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Image(
//                painter = painterResource(item.imageResource),
//                contentDescription = item.title,
//                modifier = Modifier.size(64.dp)
//            )
//
//            Column(
//                modifier = Modifier
//                    .weight(1f)
//                    .padding(start = 16.dp)
//            ) {
//                Text(
//                    text = item.title,
//                    style = MaterialTheme.typography.titleLarge
//                )
//
//                Text(
//                    text = item.description,
//                    style = MaterialTheme.typography.bodyMedium
//                )
//            }
//        }
//    }
//}
