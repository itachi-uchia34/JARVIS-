package com.jarvis.app.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.jarvis.app.security.SecureKeyStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.jarvisDataStore by preferencesDataStore(name = "jarvis_settings")

enum class Provider(val label: String) {
    DEEPSEEK("DeepSeek"),
    GEMINI("Gemini")
}

/** Saves API keys encrypted. Plain text is never written to disk. */
class SettingsStore(private val context: Context) {

    private val deepseekKey = stringPreferencesKey("deepseek_key_enc")
    private val geminiKey = stringPreferencesKey("gemini_key_enc")
    private val activeProviderKey = stringPreferencesKey("active_provider")

    private val store get() = context.jarvisDataStore

    val activeProvider: Flow<Provider> = store.data.map { prefs ->
        val name = prefs[activeProviderKey] ?: Provider.DEEPSEEK.name
        Provider.entries.firstOrNull { it.name == name } ?: Provider.DEEPSEEK
    }

    suspend fun setActiveProvider(provider: Provider) {
        store.edit { it[activeProviderKey] = provider.name }
    }

    suspend fun saveKey(provider: Provider, apiKey: String) {
        val encrypted = SecureKeyStore.encrypt(apiKey.trim())
        store.edit { it[keyFor(provider)] = encrypted }
    }

    /** Returns the decrypted key, or null if none is saved or decryption fails. */
    suspend fun getKey(provider: Provider): String? {
        val encrypted = store.data.map { it[keyFor(provider)] }.first() ?: return null
        return SecureKeyStore.decrypt(encrypted)
    }

    fun hasKey(provider: Provider): Flow<Boolean> =
        store.data.map { it[keyFor(provider)] != null }

    suspend fun clearKey(provider: Provider) {
        store.edit { it.remove(keyFor(provider)) }
    }

    private fun keyFor(provider: Provider) = when (provider) {
        Provider.DEEPSEEK -> deepseekKey
        Provider.GEMINI -> geminiKey
    }
}
