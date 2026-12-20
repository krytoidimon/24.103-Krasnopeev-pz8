package com.example.pz8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.pz8.ui.MainScreen
import com.example.pz8.ui.theme.Pz8Theme

/**
 * Единственная Activity приложения.
 * Тема по умолчанию следует системной; переключатель на экране позволяет сменить её вручную.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val systemDark = isSystemInDarkTheme()
            var darkTheme by rememberSaveable { mutableStateOf(systemDark) }
            Pz8Theme(darkTheme = darkTheme) {
                MainScreen(darkTheme = darkTheme, onDarkThemeChange = { darkTheme = it })
            }
        }
    }
}
