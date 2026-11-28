package com.jarvis.app

import android.app.Application
import android.util.Log

class JarvisApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.i(TAG, "JARVIS application started")
    }

    private companion object {
        const val TAG = "JarvisApplication"
    }
}
