package ru.practice.compose6

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private const val TAG = "ComposePractice6"

class MainActivity : ComponentActivity() {
    private val clicks = mutableStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var themeOverride by rememberSaveable { mutableStateOf<Boolean?>(null) }
            val darkTheme = themeOverride ?: isSystemInDarkTheme()
            SideEffect {
                WindowCompat.getInsetsController(window, window.decorView).apply {
                    isAppearanceLightStatusBars = !darkTheme
                    isAppearanceLightNavigationBars = !darkTheme
                }
            }
            PracticeTheme(darkTheme) {
                PracticeScreen(clicks, { clicks.value++ }, darkTheme) { themeOverride = it }
            }
        }
    }
}

@Composable
private fun PracticeScreen(
    clicks: State<Int>,
    onClick: () -> Unit,
    darkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { insets ->
        Column(
            modifier = Modifier
                .padding(insets)
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Практика Compose", Modifier.weight(1f), style = MaterialTheme.typography.headlineSmall)
                Column(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .toggleable(
                            value = darkTheme,
                            role = Role.Switch,
                            onValueChange = onThemeChange,
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Switch(checked = darkTheme, onCheckedChange = null)
                    Text("Тёмная тема", style = MaterialTheme.typography.labelSmall)
                }
            }
            CounterCard(clicks, onClick)
            InputCard()
            DetailsCard()
        }
    }
}

@Composable
private fun CounterCard(clicks: State<Int>, onClick: () -> Unit) {
    var uppercase by remember { mutableStateOf(false) }
    val count = clicks.value
    SideEffect { Log.d(TAG, "CounterCard: count=$count") }
    LessonCard("Счётчик") {
        ClickCounter(count, uppercase, onClick)
        InfoText(if (count < 3) "Ещё немного" else "Достаточно")
        CheckRow("Заглавные буквы", uppercase) { uppercase = it }
    }
}

@Composable
private fun ClickCounter(count: Int, uppercase: Boolean, onClick: () -> Unit) {
    val evenOdd = remember(uppercase) { EvenOdd(uppercase) }
    SideEffect { Log.d(TAG, "ClickCounter: count=$count, EvenOdd id=${System.identityHashCode(evenOdd)}") }
    Row(
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            count.toString(),
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(evenOdd.check(count), color = MaterialTheme.colorScheme.tertiary)
    }
    Button(onClick = onClick) {
        Text("Добавить нажатие")
    }
}

@Composable
private fun InfoText(text: String) {
    SideEffect { Log.d(TAG, "InfoText: $text") }
    Text(text, color = MaterialTheme.colorScheme.secondary)
}

private class EvenOdd(private val uppercase: Boolean) {
    fun check(value: Int): String {
        val result = if (value % 2 == 0) "чётное" else "нечётное"
        return if (uppercase) result.uppercase() else result
    }
}

@Composable
private fun InputCard() {
    var name by remember { mutableStateOf("") }
    LessonCard("Поле ввода") {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Имя") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        if (name.isNotBlank()) {
            Text("Привет, ${name.trim()}!", color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
private fun DetailsCard() {
    var showDetails by remember { mutableStateOf(false) }
    LessonCard("Условное отображение") {
        CheckRow("Показать подробности", showDetails) { showDetails = it }
        if (showDetails) {
            Text("Флажок хранит состояние в remember и mutableStateOf.")
        }
    }
}

@Composable
private fun CheckRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .toggleable(value = checked, role = Role.Checkbox, onValueChange = onCheckedChange),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(checked = checked, onCheckedChange = null)
        Text(label)
    }
}

@Composable
private fun LessonCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            content()
        }
    }
}
