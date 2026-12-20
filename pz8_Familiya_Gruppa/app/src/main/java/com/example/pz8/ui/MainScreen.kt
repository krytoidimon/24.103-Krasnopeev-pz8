package com.example.pz8.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pz8.ui.components.CurrentDate
import com.example.pz8.ui.components.DigitalClock
import com.example.pz8.ui.components.rememberCurrentDateTime

/**
 * Главный экран: часы в реальном времени, текущая дата и переключатель тёмной темы.
 * @param darkTheme включена ли тёмная тема
 * @param onDarkThemeChange вызывается при переключении темы
 */
@Composable
fun MainScreen(darkTheme: Boolean, onDarkThemeChange: (Boolean) -> Unit) {
    // Одно состояние «сейчас» на оба элемента: обновляется каждую секунду
    val now = rememberCurrentDateTime()

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            DigitalClock(now)
            Spacer(Modifier.height(16.dp))
            CurrentDate(now)
            Spacer(Modifier.height(48.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (darkTheme) "Тёмная тема" else "Светлая тема",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(end = 16.dp)
                )
                Switch(checked = darkTheme, onCheckedChange = onDarkThemeChange)
            }
        }
    }
}
