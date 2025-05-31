package com.example.todoappkmp.android // Changed package name

import android.os.Bundle
import androidx.activity.ComponentActivity // Changed superclass
import androidx.activity.compose.setContent
import com.example.todoappkmp.ui.AppTheme // Import AppTheme
import com.example.todoappkmp.ui.AppView // Import AppView

class MainActivity : ComponentActivity() { // Changed superclass
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme { // Apply AppTheme
                AppView() // Set AppView as content
            }
        }
    }
}
