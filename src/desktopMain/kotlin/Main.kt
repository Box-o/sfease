package com.example.todoappkmp.desktop // Added package

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.todoappkmp.ui.AppTheme // Import AppTheme
import com.example.todoappkmp.ui.AppView // Import AppView

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Todo App KMP") { // Updated title
        AppTheme { // Apply AppTheme
            AppView() // Set AppView as content
        }
    }
}
