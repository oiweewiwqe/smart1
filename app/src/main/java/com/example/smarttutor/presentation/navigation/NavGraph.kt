package com.example.smarttutor.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smarttutor.presentation.screens.auth.LoginScreen
import com.example.smarttutor.presentation.screens.auth.RegisterScreen
import com.example.smarttutor.presentation.screens.chat.ChatScreen
import com.example.smarttutor.presentation.screens.main.MainScreen
import com.example.smarttutor.presentation.screens.notes.NotesScreen
import com.example.smarttutor.presentation.screens.tasks.TasksScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun SmartTutorNavGraph() {
    val navController = rememberNavController()
    val auth = FirebaseAuth.getInstance()

    // Всегда стартуем с логина для простоты
    val startDestination = "login"

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("main") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate("register")
                }
            )
        }
        composable("register") {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate("main") {
                        popUpTo("register") { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate("login")
                }
            )
        }
        composable("main") {
            MainScreen(
                onLogout = {
                    FirebaseAuth.getInstance().signOut()
                    navController.navigate("login") {
                        popUpTo("main") { inclusive = true }
                    }
                }
            )
        }
    }
}