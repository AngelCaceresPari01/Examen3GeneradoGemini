package com.example.examen3

import android.app.Application
import com.example.examen3.data.AppContainer
import com.example.examen3.data.AppDataContainer

class ActivityApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}