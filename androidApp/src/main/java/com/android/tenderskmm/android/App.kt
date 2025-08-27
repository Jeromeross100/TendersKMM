package com.android.tenderskmm.android

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

// import your shared Koin module (adjust if your package is different)
import di.sharedModule

// or: import di.sharedModule

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(sharedModule)
        }
    }
}
