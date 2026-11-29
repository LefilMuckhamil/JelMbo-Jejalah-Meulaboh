package com.kelompok4.jelmbo_jelajahmeulaboh

import android.app.Application
import com.kelompok4.jelmbo_jelajahmeulaboh.di.AppContainer
import com.kelompok4.jelmbo_jelajahmeulaboh.di.DefaultAppContainer

class JelMboApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}
