package com.example.smarttutor.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.tasks.await
import com.example.smarttutor.data.models.User
import com.example.smarttutor.data.models.ChatMessage
import com.example.smarttutor.data.models.Note
import com.example.smarttutor.data.models.Assignment
import com.example.smarttutor.data.models.Progress

class FirestoreRepository {
    private val db: FirebaseFirestore = Firebase.firestore

    // Коллекции Firestore
    private val usersCollection = db.collection("users")
    private val chatsCollection = db.collection("chats")
    private val notesCollection = db.collection("notes")
    private val assignmentsCollection = db.collection("assignments")
    private val progressCollection = db.collection("progress")

    // === USERS ===
    suspend fun saveUser(user: User): Boolean {
        try {
            println("🔄 Saving user to Firestore: ${user.email}")
            usersCollection.document(user.id).set(user).await()
            println("✅ User saved successfully: ${user.id}")
            return true
        } catch (e: Exception) {
            println("❌ Error saving user: ${e.message}")
            return false
        }
    }

    suspend fun getUser(userId: String): User? {
        return try {
            println("🔄 Getting user from Firestore: $userId")
            val user = usersCollection.document(userId).get().await().toObject(User::class.java)
            if (user != null) {
                println("✅ User found: ${user.name}")
            } else {
                println("❌ User not found: $userId")
            }
            user
        } catch (e: Exception) {
            println("❌ Error getting user: ${e.message}")
            null
        }
    }

    // === CHAT MESSAGES ===
    suspend fun saveChatMessage(chatMessage: ChatMessage): Boolean {
        try {
            println("🔄 Saving chat message to Firestore")
            chatsCollection.document(chatMessage.id).set(chatMessage).await()
            println("✅ Chat message saved successfully: ${chatMessage.id}")
            return true
        } catch (e: Exception) {
            println("❌ Error saving chat message: ${e.message}")
            return false
        }
    }

    suspend fun getChatHistory(userId: String): List<ChatMessage> {
        return try {
            println("🔄 Getting chat history for user: $userId")
            val messages = chatsCollection
                .whereEqualTo("userId", userId)
                .get()
                .await()
                .toObjects(ChatMessage::class.java)
            println("✅ Chat history loaded: ${messages.size} messages")
            messages
        } catch (e: Exception) {
            println("❌ Error getting chat history: ${e.message}")
            emptyList()
        }
    }

    // === NOTES ===
    suspend fun saveNote(note: Note): Boolean {
        try {
            println("🔄 Saving note to Firestore: ${note.title}")
            notesCollection.document(note.id).set(note).await()
            println("✅ Note saved successfully: ${note.id}")
            return true
        } catch (e: Exception) {
            println("❌ Error saving note: ${e.message}")
            return false
        }
    }

    suspend fun getNotes(userId: String): List<Note> {
        return try {
            println("🔄 Getting notes for user: $userId")
            val notes = notesCollection
                .whereEqualTo("userId", userId)
                .get()
                .await()
                .toObjects(Note::class.java)
            println("✅ Notes loaded: ${notes.size} notes")
            notes
        } catch (e: Exception) {
            println("❌ Error getting notes: ${e.message}")
            emptyList()
        }
    }

    suspend fun deleteNote(noteId: String): Boolean {
        try {
            println("🔄 Deleting note: $noteId")
            notesCollection.document(noteId).delete().await()
            println("✅ Note deleted successfully: $noteId")
            return true
        } catch (e: Exception) {
            println("❌ Error deleting note: ${e.message}")
            return false
        }
    }

    // === ASSIGNMENTS ===
    suspend fun saveAssignment(assignment: Assignment): Boolean {
        try {
            println("🔄 Saving assignment to Firestore: ${assignment.title}")
            assignmentsCollection.document(assignment.id).set(assignment).await()
            println("✅ Assignment saved successfully: ${assignment.id}")
            return true
        } catch (e: Exception) {
            println("❌ Error saving assignment: ${e.message}")
            return false
        }
    }

    suspend fun getAssignments(userId: String): List<Assignment> {
        return try {
            println("🔄 Getting assignments for user: $userId")
            val assignments = assignmentsCollection
                .whereEqualTo("userId", userId)
                .get()
                .await()
                .toObjects(Assignment::class.java)
            println("✅ Assignments loaded: ${assignments.size} assignments")
            assignments
        } catch (e: Exception) {
            println("❌ Error getting assignments: ${e.message}")
            emptyList()
        }
    }

    // === PROGRESS ===
    suspend fun saveProgress(progress: Progress): Boolean {
        try {
            println("🔄 Saving progress to Firestore for user: ${progress.userId}")
            progressCollection.document(progress.id).set(progress).await()
            println("✅ Progress saved successfully: ${progress.id}")
            return true
        } catch (e: Exception) {
            println("❌ Error saving progress: ${e.message}")
            return false
        }
    }

    suspend fun getProgress(userId: String): Progress? {
        return try {
            println("🔄 Getting progress for user: $userId")
            val progress = progressCollection
                .whereEqualTo("userId", userId)
                .get()
                .await()
                .documents
                .firstOrNull()
                ?.toObject(Progress::class.java)
            if (progress != null) {
                println("✅ Progress found: ${progress.questionsAsked} questions asked")
            } else {
                println("❌ Progress not found for user: $userId")
            }
            progress
        } catch (e: Exception) {
            println("❌ Error getting progress: ${e.message}")
            null
        }
    }

    // === TEST CONNECTION ===
    suspend fun testConnection() {
        try {
            println("=== FIRESTORE CONNECTION TEST ===")
            println("Firestore instance: $db")
            println("App name: ${db.app.name}")
            println("=== END TEST ===")
        } catch (e: Exception) {
            println("Firestore connection error: ${e.message}")
        }
    }
}