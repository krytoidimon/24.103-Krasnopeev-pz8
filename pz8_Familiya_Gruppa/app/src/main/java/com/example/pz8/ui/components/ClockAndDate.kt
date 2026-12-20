package com.example.pz8.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

private val dateFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru"))

/**
 * Возвращает состояние с текущими датой и временем, обновляемое в реальном времени (раз в секунду,
 * с выравниванием на границу секунды, чтобы часы не «отставали»).
 */
@Composable
fun rememberCurrentDateTime(): State<LocalDateTime> {
    val state = remember { mutableStateOf(LocalDateTime.now()) }
    LaunchedEffect(Unit) {
        while (true) {
            state.value = LocalDateTime.now()
            delay(1000L - System.currentTimeMillis() % 1000L)
        }
    }
    return state
}

/**
 * Цифровые часы: два знака для часов, два для минут и два для секунд, разделённые двоеточиями.
 * @param now состояние с текущим временем
 */
@Composable
fun DigitalClock(now: State<LocalDateTime>, modifier: Modifier = Modifier) {
    val time = now.value
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        ClockPart("%02d".format(time.hour))
        ClockSeparator()
        ClockPart("%02d".format(time.minute))
        ClockSeparator()
        ClockPart("%02d".format(time.second))
    }
}

@Composable
private fun ClockPart(text: String) {
    Text(text = text, style = MaterialTheme.typography.displayLarge, color = MaterialTheme.colorScheme.primary)
}

@Composable
private fun ClockSeparator() {
    Text(text = ":", style = MaterialTheme.typography.displayLarge, color = MaterialTheme.colorScheme.tertiary)
}

/**
 * Текущая дата: день, название месяца словом полностью и год из четырёх цифр (например, «21 декабря 2026»).
 * @param now состояние с текущей датой
 */
@Composable
fun CurrentDate(now: State<LocalDateTime>, modifier: Modifier = Modifier) {
    Text(
        text = now.value.format(dateFormatter),
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center,
        modifier = modifier
    )
}
