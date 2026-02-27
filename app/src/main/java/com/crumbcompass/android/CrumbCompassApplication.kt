package com.crumbcompass.android

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class CrumbCompassApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        // Initialize app-level components here
    }
}
