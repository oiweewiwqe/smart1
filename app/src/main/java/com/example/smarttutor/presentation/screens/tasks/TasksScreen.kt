package com.example.smarttutor.presentation.screens.tasks

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

// ДОБАВЬТЕ эти импорты
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background

@Composable
fun TasksScreen() {
    var tasks by remember { mutableStateOf<List<StudyTask>>(emptyList()) }

    Column(modifier = Modifier.fillMaxSize()) {
        // Заголовок
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Мои задания",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Задания и тесты, сгенерированные ИИ",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Icon(Icons.Default.List, contentDescription = "Задания")
            }
        }

        if (tasks.isEmpty()) {
            // Пустой экран
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "📚",
                    style = MaterialTheme.typography.displayMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Заданий пока нет",
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Попросите ИИ-репетитора сгенерировать для вас задания и тесты по нужной теме",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = {
                    // TODO: Переход в чат для генерации заданий
                }) {
                    Text("Перейти в чат с ИИ")
                }
            }
        } else {
            // Список заданий
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tasks) { task ->
                    TaskCard(task = task)
                }
            }
        }
    }
}

@Composable
fun TaskCard(task: StudyTask) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* TODO: Открыть задание */ }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Простой статус без сложного форматирования
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = when (task.status) {
                        TaskStatus.PENDING -> "🆕 Новое"
                        TaskStatus.IN_PROGRESS -> "🔄 В работе"
                        TaskStatus.COMPLETED -> "✅ Завершено"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = when (task.status) {
                        TaskStatus.PENDING -> MaterialTheme.colorScheme.onSurfaceVariant
                        TaskStatus.IN_PROGRESS -> MaterialTheme.colorScheme.primary
                        TaskStatus.COMPLETED -> MaterialTheme.colorScheme.onPrimary
                    },
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.small)
                        .background(
                            color = when (task.status) {
                                TaskStatus.PENDING -> MaterialTheme.colorScheme.surfaceVariant
                                TaskStatus.IN_PROGRESS -> MaterialTheme.colorScheme.primaryContainer
                                TaskStatus.COMPLETED -> MaterialTheme.colorScheme.primary
                            }
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = task.subject,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = task.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = task.description,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

data class StudyTask(
    val id: Long,
    val title: String,
    val description: String,
    val subject: String,
    val status: TaskStatus,
    val createdAt: Long,
    val deadline: Long? = null
)

enum class TaskStatus {
    PENDING, IN_PROGRESS, COMPLETED
}

@Preview
@Composable
fun TasksScreenPreview() {
    TasksScreen()
}