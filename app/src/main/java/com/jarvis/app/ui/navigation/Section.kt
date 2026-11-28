package com.jarvis.app.ui.navigation

enum class Section(
    val title: String,
    val description: String,
    val phase: String
) {
    BRAIN(
        "Central AI Brain",
        "DeepSeek and Gemini providers, model selection, streaming replies, secure API keys.",
        "Phase 3"
    ),
    VOICE(
        "Voice Assistant",
        "Speech recognition, text-to-speech, English, Urdu and Roman Urdu.",
        "Phase 4"
    ),
    CODING(
        "Coding Engineer",
        "Generate, debug, refactor and export code in Kotlin, Python, JS and more.",
        "Phase 5"
    ),
    AUTOMATION(
        "Android Automation",
        "App launching, accessibility actions, confirmed sensitive actions.",
        "Phase 6"
    ),
    YOUTUBE(
        "YouTube Studio",
        "Channel OAuth, research, scripts, uploads and analytics.",
        "Phase 7"
    ),
    EDITOR(
        "Video Editor",
        "FFmpeg trimming, merging, subtitles, audio mixing and rendering.",
        "Phase 8"
    ),
    CREATIVE(
        "Thumbnails & SEO",
        "Thumbnail generation, SEO metadata, uploads and analytics tools.",
        "Phase 9"
    ),
    MEMORY(
        "Memory & Security",
        "Conversation history, notes, reminders, export and deletion controls.",
        "Phase 10"
    )
}
