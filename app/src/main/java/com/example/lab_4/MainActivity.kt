package com.example.lab_4


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.lab_4.ui.AttendanceRoute
import com.example.lab_4.ui.theme.Lab_4Theme

// Student: Zainab Al Abbas

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Lab_4Theme {
                AttendanceRoute()
            }
        }
    }
}