package com.carter.robloxcompanion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF0D0D12)
private val Panel = Color(0xFF191921)
private val Accent = Color(0xFFE53945)
private val Muted = Color(0xFF9A9AA6)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CarterApp() }
    }
}

@Composable
private fun CarterApp() {
    var page by remember { mutableStateOf("Главная") }
    MaterialTheme(colorScheme = darkColorScheme(
        primary = Accent,
        background = Bg,
        surface = Panel
    )) {
        Scaffold(
            containerColor = Bg,
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    listOf(
                        Triple("Главная", Icons.Default.Home, "Главная"),
                        Triple("Редактор", Icons.Default.Code, "Редактор"),
                        Triple("Библиотека", Icons.Default.LibraryBooks, "Библиотека"),
                        Triple("Настройки", Icons.Default.Settings, "Настройки")
                    ).forEach { (label, icon, target) ->
                        NavigationBarItem(
                            selected = page == target,
                            onClick = { page = target },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label, fontSize = 10.sp) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(18.dp)) {
                Text("CART3R", color = Accent, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text("ROBLOX TOOL", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black)
                Spacer(Modifier.height(18.dp))
                when (page) {
                    "Главная" -> HomePage(onOpenEditor = { page = "Редактор" })
                    "Редактор" -> EditorPage()
                    "Библиотека" -> LibraryPage()
                    else -> SettingsPage()
                }
            }
        }
    }
}

@Composable
private fun HomePage(onOpenEditor: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
        Column(Modifier.padding(20.dp)) {
            Text("ТВОЯ ROBLOX-МАСТЕРСКАЯ", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Text("Создавай идеи. Пиши Luau.", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text("Инструменты для заметок, изучения Luau и организации собственных проектов Roblox.", color = Muted)
            Spacer(Modifier.height(18.dp))
            Button(onClick = onOpenEditor, colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                Text("Открыть редактор")
            }
        }
    }
    Spacer(Modifier.height(16.dp))
    InfoCard("Редактор Luau", "Пиши и сохраняй текстовые наброски кода.")
    InfoCard("Библиотека", "Смотри учебные примеры и начинай свои проекты.")
    InfoCard("Обновления", "Информация о версиях приложения.")
}

@Composable
private fun InfoCard(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(description, color = Muted, fontSize = 13.sp)
        }
    }
}

@Composable
private fun EditorPage() {
    var code by remember { mutableStateOf("-- CART3R Luau editor\n-- Здесь можно писать и копировать свои заметки.\n\nprint(\"Hello, Roblox!\")") }
    Column {
        Text("Редактор Luau", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Text("Текстовый редактор: код здесь не запускается в Roblox.", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = code,
            onValueChange = { code = it },
            modifier = Modifier.fillMaxWidth().weight(1f, fill = false).heightIn(min = 260.dp),
            textStyle = LocalTextStyle.current.copy(fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace, fontSize = 13.sp),
            label = { Text("Твой Luau-код") },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Accent,
                unfocusedBorderColor = Color(0xFF454550),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )
        Spacer(Modifier.height(10.dp))
        Button(onClick = { /* text remains available for manual copy */ }, colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
            Text("Черновик готов")
        }
    }
}

private data class Sample(val title: String, val body: String)

@Composable
private fun LibraryPage() {
    val samples = listOf(
        Sample("Переменные", "local playerName = \"Player\""),
        Sample("Функция", "local function greet(name)\n    print(\"Hello, \" .. name)\nend"),
        Sample("Условие", "if 2 + 2 == 4 then\n    print(\"It works\")\nend")
    )
    var selected by remember { mutableStateOf<Sample?>(null) }
    Column {
        Text("Учебная библиотека", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        LazyColumn {
            items(samples) { sample ->
                InfoCard(sample.title, sample.body)
                TextButton(onClick = { selected = sample }) { Text("Показать пример", color = Accent) }
            }
        }
        selected?.let {
            Text("Пример: ${it.title}", color = Color.White, fontWeight = FontWeight.Bold)
            Text(it.body, color = Muted)
        }
    }
}

@Composable
private fun SettingsPage() {
    Column {
        Text("Настройки", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        InfoCard("Версия", "CART3R ROBLOX TOOL 1.0.0")
        InfoCard("О приложении", "Неофициальный помощник для обучения и заметок по Roblox и Luau.")
        InfoCard("Безопасность", "Приложение не внедряется в Roblox, не исполняет скрипты в игре и не обходит защиту платформы.")
    }
}
