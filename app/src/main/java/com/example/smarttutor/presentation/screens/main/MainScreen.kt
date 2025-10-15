package com.example.smarttutor.presentation.screens.main

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.example.smarttutor.presentation.screens.chat.ChatScreen
import com.example.smarttutor.presentation.screens.notes.NotesScreen
import com.example.smarttutor.presentation.screens.tasks.TasksScreen

@Composable
fun MainScreen(onLogout: () -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }

    val tabs = listOf(
        TabItem("💬", "Чат с ИИ"),
        TabItem("📝", "Заметки"),
        TabItem("📚", "Мои задания"),
        TabItem("👤", "Профиль")
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        icon = { Text(tab.icon) },
                        label = { Text(tab.label) },
                        selected = selectedTab == index,
                        onClick = { selectedTab = index }
                    )
                }
            }
        }
    ) { paddingValues ->   // <- padding от bottomBar
        when (selectedTab) {
            0 -> ChatScreen(paddingValues)
            1 -> NotesScreen()
            2 -> TasksScreen()
            3 -> ProfileScreen(onLogout = onLogout)
        }
    }
}

data class TabItem(val icon: String, val label: String)
