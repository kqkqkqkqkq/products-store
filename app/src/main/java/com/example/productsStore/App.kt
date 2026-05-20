package com.example.productsStore

import android.app.Application
import com.example.productsStore.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            allowOverride(false)
            androidLogger()
            androidContext(this@App)
            modules(appModule)
        }
    }
}
