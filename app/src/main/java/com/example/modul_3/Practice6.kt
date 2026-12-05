//
//package com.example.modul_3
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.*
//import androidx.compose.material3.windowsizeclass.*
//import androidx.compose.runtime.*
//import androidx.compose.runtime.saveable.rememberSaveable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//import com.example.modul_3.ui.theme.Modul_3Theme
//
//data class Device(
//    val name: String,
//    val description: String
//)
//
//val devices = listOf(
//    Device("Смартфон", "Компактное мобильное устройство для повседневных задач."),
//    Device("Планшет", "Устройство с большим экраном для работы и развлечений."),
//    Device("Ноутбук", "Портативный компьютер для учёбы и программирования."),
//    Device("Компьютер", "Стационарное устройство для выполнения сложных задач.")
//)
//
//class MainActivity : ComponentActivity() {
//
//    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//
//        setContent {
//            Modul_3Theme {
//
//                val windowSize = calculateWindowSizeClass(this)
//
//                Scaffold(
//                    modifier = Modifier.fillMaxSize()
//                ) { innerPadding ->
//                    AdaptiveScreen(
//                        windowSize = windowSize.widthSizeClass,
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun AdaptiveScreen(
//    windowSize: WindowWidthSizeClass,
//    modifier: Modifier = Modifier
//) {
//    var selectedIndex by rememberSaveable {
//        mutableIntStateOf(0)
//    }
//
//    val sizeName = when (windowSize) {
//        WindowWidthSizeClass.Compact -> "Compact"
//        WindowWidthSizeClass.Medium -> "Medium"
//        WindowWidthSizeClass.Expanded -> "Expanded"
//        else -> "Unknown"
//    }
//
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .padding(16.dp)
//    ) {
//        Text(
//            text = "Каталог устройств",
//            style = MaterialTheme.typography.headlineMedium
//        )
//
//        Text(
//            text = "Размер окна: $sizeName",
//            color = MaterialTheme.colorScheme.primary
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        when (windowSize) {
//
//            WindowWidthSizeClass.Compact -> {
//                Column(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .weight(1f)
//                        .verticalScroll(rememberScrollState()),
//                    verticalArrangement = Arrangement.spacedBy(16.dp)
//                ) {
//                    DeviceList(
//                        selectedIndex = selectedIndex,
//                        onSelect = { selectedIndex = it }
//                    )
//
//                    DeviceDetails(devices[selectedIndex])
//                }
//            }
//
//            WindowWidthSizeClass.Medium,
//            WindowWidthSizeClass.Expanded -> {
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .weight(1f),
//                    horizontalArrangement = Arrangement.spacedBy(16.dp)
//                ) {
//                    Column(
//                        modifier = Modifier
//                            .weight(1f)
//                            .verticalScroll(rememberScrollState())
//                    ) {
//                        DeviceList(
//                            selectedIndex = selectedIndex,
//                            onSelect = { selectedIndex = it }
//                        )
//                    }
//
//                    Column(
//                        modifier = Modifier
//                            .weight(1f)
//                            .verticalScroll(rememberScrollState())
//                    ) {
//                        DeviceDetails(devices[selectedIndex])
//                    }
//                }
//            }
//
//            else -> {
//                DeviceDetails(devices[selectedIndex])
//            }
//        }
//    }
//}
//
//@Composable
//fun DeviceList(
//    selectedIndex: Int,
//    onSelect: (Int) -> Unit
//) {
//    Column(
//        verticalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        Text(
//            text = "Список устройств",
//            style = MaterialTheme.typography.titleLarge
//        )
//
//        devices.forEachIndexed { index, device ->
//
//            Card(
//                onClick = { onSelect(index) },
//                modifier = Modifier.fillMaxWidth(),
//                colors = CardDefaults.cardColors(
//                    containerColor = if (index == selectedIndex)
//                        MaterialTheme.colorScheme.primaryContainer
//                    else
//                        MaterialTheme.colorScheme.surfaceVariant
//                )
//            ) {
//                Text(
//                    text = device.name,
//                    modifier = Modifier.padding(16.dp),
//                    style = MaterialTheme.typography.titleMedium
//                )
//            }
//        }
//    }
//}
//
//@Composable
//fun DeviceDetails(device: Device) {
//
//    Card(
//        modifier = Modifier.fillMaxWidth(),
//        colors = CardDefaults.cardColors(
//            containerColor =
//                MaterialTheme.colorScheme.secondaryContainer
//        )
//    ) {
//        Column(
//            modifier = Modifier.padding(16.dp),
//            verticalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            Text(
//                text = "Информация",
//                style = MaterialTheme.typography.titleLarge
//            )
//
//            Text(
//                text = device.name,
//                style = MaterialTheme.typography.headlineMedium
//            )
//
//            Text(
//                text = device.description,
//                style = MaterialTheme.typography.bodyLarge
//            )
//        }
//    }
//}
