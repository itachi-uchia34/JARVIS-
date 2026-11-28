package com.jarvis.app.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.jarvis.app.ui.theme.JarvisBlack
import com.jarvis.app.ui.theme.JarvisDarkGreen
import com.jarvis.app.ui.theme.JarvisGreen
import com.jarvis.app.ui.theme.JarvisTextMuted

@Composable
fun ChatScreen(viewModel: ChatViewModel, modifier: Modifier = Modifier) {
    val threads by viewModel.threads.collectAsState()
    val currentId by viewModel.currentId.collectAsState()
    val busy by viewModel.busy.collectAsState()
    val current = threads.firstOrNull { it.id == currentId }

    var input by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(JarvisBlack)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(current?.messages ?: emptyList(), key = { it.id }) { msg ->
                MessageBubble(msg)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("JARVIS se baat karein...", color = JarvisTextMuted) },
                enabled = !busy
            )
            Button(
                onClick = {
                    viewModel.send(input)
                    input = ""
                },
                enabled = !busy && input.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = JarvisDarkGreen)
            ) {
                Text("SEND", color = JarvisGreen, fontFamily = FontFamily.Monospace)
            }
        }
    }
}

@Composable
private fun MessageBubble(message: ChatMessage) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, JarvisGreen.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
            .background(
                if (message.fromUser) JarvisBlack else JarvisDarkGreen,
                RoundedCornerShape(10.dp)
            )
            .padding(10.dp)
    ) {
        Column {
            Text(
                text = if (message.fromUser) "YOU" else "JARVIS",
                style = MaterialTheme.typography.labelSmall,
                color = JarvisTextMuted,
                fontFamily = FontFamily.Monospace
            )
            Text(
                text = message.text,
                style = MaterialTheme.typography.bodyMedium,
                color = JarvisGreen
            )
        }
    }
}
