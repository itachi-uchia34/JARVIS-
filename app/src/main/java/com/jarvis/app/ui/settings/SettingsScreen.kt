package com.jarvis.app.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.jarvis.app.data.Provider
import com.jarvis.app.data.SettingsStore
import com.jarvis.app.ui.theme.JarvisBlack
import com.jarvis.app.ui.theme.JarvisDarkGreen
import com.jarvis.app.ui.theme.JarvisGreen
import com.jarvis.app.ui.theme.JarvisTextMuted
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(settings: SettingsStore, modifier: Modifier = Modifier) {
    val scope = rememberCoroutineScope()
    val active by settings.activeProvider.collectAsState(initial = Provider.DEEPSEEK)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(JarvisBlack)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "ACTIVE PROVIDER",
            style = MaterialTheme.typography.labelMedium,
            color = JarvisTextMuted,
            fontFamily = FontFamily.Monospace
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Provider.entries.forEach { p ->
                Button(
                    onClick = { scope.launch { settings.setActiveProvider(p) } },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (p == active) JarvisDarkGreen else JarvisBlack
                    )
                ) {
                    Text(p.label, color = JarvisGreen, fontFamily = FontFamily.Monospace)
                }
            }
        }

        KeyEditor(provider = Provider.DEEPSEEK, settings = settings)
        KeyEditor(provider = Provider.GEMINI, settings = settings)
    }
}

@Composable
private fun KeyEditor(provider: Provider, settings: SettingsStore) {
    val scope = rememberCoroutineScope()
    val hasKey by settings.hasKey(provider).collectAsState(initial = false)
    var input by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "${provider.label} API KEY  ·  ${if (hasKey) "SAVED (encrypted)" else "NOT SET"}",
            style = MaterialTheme.typography.labelMedium,
            color = JarvisTextMuted,
            fontFamily = FontFamily.Monospace
        )
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            placeholder = { Text("Paste API key", color = JarvisTextMuted) }
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    scope.launch {
                        settings.saveKey(provider, input)
                        input = ""
                    }
                },
                enabled = input.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = JarvisDarkGreen)
            ) {
                Text("SAVE", color = JarvisGreen, fontFamily = FontFamily.Monospace)
            }
            if (hasKey) {
                TextButton(onClick = { scope.launch { settings.clearKey(provider) } }) {
                    Text("REMOVE", color = JarvisTextMuted, fontFamily = FontFamily.Monospace)
                }
            }
        }
    }
}
