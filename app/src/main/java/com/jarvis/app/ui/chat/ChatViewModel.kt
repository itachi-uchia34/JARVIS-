package com.jarvis.app.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jarvis.app.data.Provider
import com.jarvis.app.data.SettingsStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.UUID

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val fromUser: Boolean,
    val text: String
)

data class ChatThread(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "New chat",
    val messages: List<ChatMessage> = emptyList()
)

class ChatViewModel(private val settings: SettingsStore) : ViewModel() {

    private val initial = ChatThread()
    private val _threads = MutableStateFlow(listOf(initial))
    val threads: StateFlow<List<ChatThread>> = _threads.asStateFlow()

    private val _currentId = MutableStateFlow(initial.id)
    val currentId: StateFlow<String> = _currentId.asStateFlow()

    private val _busy = MutableStateFlow(false)
    val busy: StateFlow<Boolean> = _busy.asStateFlow()

    fun newChat() {
        val thread = ChatThread()
        _threads.value = listOf(thread) + _threads.value
        _currentId.value = thread.id
    }

    fun selectChat(id: String) {
        _currentId.value = id
    }

    fun send(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty() || _busy.value) return

        append(ChatMessage(fromUser = true, text = trimmed))
        _busy.value = true

        viewModelScope.launch {
            val provider = settings.activeProvider.first()
            val hasKey = settings.getKey(provider) != null
            val reply = if (hasKey) {
                "Key save ho gayi hai (${provider.label}). Asli AI jawab Part 3b mein aayega."
            } else {
                "Pehle Settings mein ${provider.label} ki API key save karein."
            }
            append(ChatMessage(fromUser = false, text = reply))
            _busy.value = false
        }
    }

    private fun append(message: ChatMessage) {
        val id = _currentId.value
        _threads.value = _threads.value.map { thread ->
            if (thread.id != id) thread else {
                val title = if (thread.messages.isEmpty() && message.fromUser)
                    message.text.take(30) else thread.title
                thread.copy(title = title, messages = thread.messages + message)
            }
        }
    }
}
