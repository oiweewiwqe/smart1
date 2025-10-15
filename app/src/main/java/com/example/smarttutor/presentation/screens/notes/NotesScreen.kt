package com.example.smarttutor.presentation.screens.notes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import java.text.SimpleDateFormat
import java.util.*

import androidx.compose.foundation.clickable

@Composable
fun NotesScreen() {
    var notes by remember { mutableStateOf<List<Note>>(emptyList()) }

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
                        text = "Мои заметки",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Сохраняйте важные мысли и конспекты",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                ExtendedFloatingActionButton(  // ЗАМЕНИЛИ FloatingActionButton
                    onClick = {
                        val newNote = Note(
                            id = System.currentTimeMillis(),
                            title = "Новая заметка",
                            content = "Содержание заметки...",
                            createdAt = System.currentTimeMillis()
                        )
                        notes = notes + newNote
                    },
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Добавить заметку")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Добавить")
                }
            }
        }

        if (notes.isEmpty()) {
            // Пустой экран
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "📝",
                    style = MaterialTheme.typography.displayMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Заметок пока нет",
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Создайте свою первую заметку, чтобы сохранять важные мысли и конспекты",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = {
                    val newNote = Note(
                        id = System.currentTimeMillis(),
                        title = "Моя первая заметка",
                        content = "Здесь можно писать конспекты, идеи и важные мысли по учебе",
                        createdAt = System.currentTimeMillis()
                    )
                    notes = notes + newNote
                }) {
                    Text("Создать первую заметку")
                }
            }
        } else {
            // Список заметок
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(notes) { note ->
                    NoteCard(note = note)
                }
            }
        }
    }
}

@Composable
fun NoteCard(note: Note) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* TODO: Открыть редактирование заметки */ }  // ДОБАВИЛИ clickable
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = note.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = note.content,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Создано: ${SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date(note.createdAt))}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

data class Note(
    val id: Long,
    val title: String,
    val content: String,
    val createdAt: Long
)

@Preview
@Composable
fun NotesScreenPreview() {
    NotesScreen()
}