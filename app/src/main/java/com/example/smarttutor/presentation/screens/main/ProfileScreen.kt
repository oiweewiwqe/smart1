package com.example.smarttutor.presentation.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth

@Composable
fun ProfileScreen(onLogout: () -> Unit) {
    val currentUser = FirebaseAuth.getInstance().currentUser

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Профиль",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Информация о пользователе
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Имя: ${currentUser?.displayName ?: "Не указано"}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "Email: ${currentUser?.email ?: "Не указан"}",
                    style = MaterialTheme.typography.bodyMedium
                )
                // УБРАЛИ СТРОКУ С ГРУППОЙ
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Статистика обучения
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Статистика обучения",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "• Задано вопросов: 0",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "• Выполнено заданий: 0",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "• Пройдено тестов: 0",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onLogout) {
            Text("Выйти")
        }
    }
}