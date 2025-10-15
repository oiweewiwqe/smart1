package com.example.smarttutor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.smarttutor.presentation.navigation.SmartTutorNavGraph
import com.example.smarttutor.ui.theme.SmartTutorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartTutorTheme {
                SmartTutorNavGraph()
            }
        }
    }
}