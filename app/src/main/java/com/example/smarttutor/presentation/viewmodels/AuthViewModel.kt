package com.example.smarttutor.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import com.example.smarttutor.data.repository.FirestoreRepository
import com.example.smarttutor.data.models.User
import com.example.smarttutor.data.models.Progress

class AuthViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    private val firestoreRepository = FirestoreRepository()

    private val _loginState = MutableStateFlow<AuthState>(AuthState.Initial)
    val loginState: StateFlow<AuthState> = _loginState

    init {
        // Диагностика
        println("=== FIREBASE AUTH DIAGNOSTICS ===")
        println("Firebase App: ${auth.app.name}")
        println("Current User: ${auth.currentUser?.email}")

        // Тестируем Firestore соединение
        viewModelScope.launch {
            firestoreRepository.testConnection()
        }

        println("=== END DIAGNOSTICS ===")
    }

    fun loginUser(email: String, password: String) = viewModelScope.launch {
        _loginState.value = AuthState.Loading
        try {
            println("🔄 Attempting login with: $email")
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val userId = result.user?.uid ?: ""
            println("✅ Login successful: ${result.user?.email}")

            // После успешного входа проверяем и создаем прогресс если его нет
            val progress = firestoreRepository.getProgress(userId)
            if (progress == null) {
                println("🔄 Creating progress for new user: $userId")
                val newProgress = Progress(
                    id = userId,
                    userId = userId,
                    questionsAsked = 0,
                    tasksCompleted = 0,
                    testsPassed = 0,
                    updatedAt = System.currentTimeMillis()
                )
                val progressSaved = firestoreRepository.saveProgress(newProgress)
                if (progressSaved) {
                    println("✅ Progress created successfully")
                } else {
                    println("⚠️ Failed to create progress, but login successful")
                }
            } else {
                println("✅ Progress found for user: ${progress.questionsAsked} questions")
            }

            _loginState.value = AuthState.Success
        } catch (e: Exception) {
            println("❌ Login error: ${e.message}")
            _loginState.value = AuthState.Error(e.message ?: "Ошибка входа")
        }
    }

    fun registerUser(email: String, password: String, name: String) = viewModelScope.launch {
        _loginState.value = AuthState.Loading
        try {
            println("🔄 Attempting registration: $email, $name")
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val userId = result.user?.uid ?: ""
            println("✅ Registration successful: $userId")

            // Обновляем профиль с именем в Firebase Auth
            val profileUpdates = UserProfileChangeRequest.Builder()
                .setDisplayName(name)
                .build()
            result.user?.updateProfile(profileUpdates)?.await()
            println("✅ Profile updated with name: $name")

            // СОХРАНЯЕМ ПОЛЬЗОВАТЕЛЯ В FIRESTORE
            val user = User(
                id = userId,
                name = name,
                email = email,
                interests = emptyList(),
                createdAt = System.currentTimeMillis()
            )

            val userSaved = firestoreRepository.saveUser(user)
            if (!userSaved) {
                throw Exception("Failed to save user to database")
            }

            // СОЗДАЕМ ПРОГРЕСС ПОЛЬЗОВАТЕЛЯ
            val progress = Progress(
                id = userId,
                userId = userId,
                questionsAsked = 0,
                tasksCompleted = 0,
                testsPassed = 0,
                updatedAt = System.currentTimeMillis()
            )

            val progressSaved = firestoreRepository.saveProgress(progress)
            if (!progressSaved) {
                throw Exception("Failed to save progress to database")
            }

            println("🎉 User registration completed successfully!")
            _loginState.value = AuthState.Success

        } catch (e: Exception) {
            println("❌ Registration error: ${e.message}")

            // Если регистрация в Firestore не удалась, удаляем пользователя из Auth
            try {
                auth.currentUser?.delete()?.await()
                println("⚠️ Rollback: Deleted user from Auth due to Firestore error")
            } catch (deleteError: Exception) {
                println("⚠️ Could not rollback user deletion: ${deleteError.message}")
            }

            _loginState.value = AuthState.Error(e.message ?: "Ошибка регистрации")
        }
    }

    fun logout() {
        println("🔄 Logging out user: ${auth.currentUser?.email}")
        auth.signOut()
        println("✅ User logged out")
    }

    fun getCurrentUser() = auth.currentUser

    fun resetState() {
        _loginState.value = AuthState.Initial
    }
}

sealed class AuthState {
    object Initial : AuthState()
    object Loading : AuthState()
    object Success : AuthState()
    data class Error(val message: String) : AuthState()
}