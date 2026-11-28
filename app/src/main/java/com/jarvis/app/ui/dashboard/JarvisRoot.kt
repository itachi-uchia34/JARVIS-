package com.jarvis.app.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jarvis.app.data.SettingsStore
import com.jarvis.app.ui.chat.ChatScreen
import com.jarvis.app.ui.chat.ChatViewModel
import com.jarvis.app.ui.settings.SettingsScreen
import com.jarvis.app.ui.theme.JarvisBlack
import com.jarvis.app.ui.theme.JarvisDarkGreen
import com.jarvis.app.ui.theme.JarvisGreen

private enum class Screen { CHAT, SETTINGS }

@Composable
fun JarvisRoot() {
    val context = LocalContext.current
    val settings = remember { SettingsStore(context.applicationContext) }
    val chatViewModel: ChatViewModel = viewModel(
        factory = viewModelFactory {
            initializer { ChatViewModel(settings) }
        }
    )

    var screenName by rememberSaveable { mutableStateOf(Screen.CHAT.name) }
    val screen = Screen.valueOf(screenName)
    var drawerOpen by rememberSaveable { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(JarvisBlack)
            .statusBarsPadding()
    ) {
        if (drawerOpen) {
            ChatDrawer(
                chatViewModel = chatViewModel,
                onNewChat = {
                    chatViewModel.newChat()
                    screenName = Screen.CHAT.name
                    drawerOpen = false
                },
                onOpenChat = { id ->
                    chatViewModel.selectChat(id)
                    screenName = Screen.CHAT.name
                    drawerOpen = false
                },
                onSettings = {
                    screenName = Screen.SETTINGS.name
                    drawerOpen = false
                }
            )
        }

        Column(modifier = Modifier.weight(1f).fillMaxSize()) {
            TopBar(
                title = if (screen == Screen.CHAT) "JARVIS" else "SETTINGS",
                onMenu = { drawerOpen = !drawerOpen }
            )
            when (screen) {
                Screen.CHAT -> ChatScreen(
                    viewModel = chatViewModel,
                    modifier = Modifier.weight(1f)
                )
                Screen.SETTINGS -> SettingsScreen(
                    settings = settings,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun TopBar(title: String, onMenu: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(
            onClick = onMenu,
            colors = ButtonDefaults.buttonColors(containerColor = JarvisDarkGreen)
        ) {
            Text("MENU", color = JarvisGreen, fontFamily = FontFamily.Monospace)
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = JarvisGreen,
            fontFamily = FontFamily.Monospace
        )
    }
}

@Composable
private fun ChatDrawer(
    chatViewModel: ChatViewModel,
    onNewChat: () -> Unit,
    onOpenChat: (String) -> Unit,
    onSettings: () -> Unit
) {
    val threads by chatViewModel.threads.collectAsState()
    Column(
        modifier = Modifier
            .width(240.dp)
            .fillMaxSize()
            .background(JarvisDarkGreen)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(
            onClick = onNewChat,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = JarvisBlack)
        ) {
            Text("+ NEW CHAT", color = JarvisGreen, fontFamily = FontFamily.Monospace)
        }
        threads.forEach { thread ->
            Text(
                text = thread.title,
                color = JarvisGreen,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenChat(thread.id) }
                    .padding(8.dp)
            )
        }
        Button(
            onClick = onSettings,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = JarvisBlack)
        ) {
            Text("SETTINGS / API KEY", color = JarvisGreen, fontFamily = FontFamily.Monospace)
        }
    }
}
