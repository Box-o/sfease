package com.example.todoappkmp.ios

import androidx.compose.ui.window.ComposeUIViewController
import com.example.todoappkmp.ui.AppTheme
import com.example.todoappkmp.ui.AppView
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController {
    return ComposeUIViewController {
        AppTheme {
            AppView()
        }
    }
}
