package com.example.examen3.data

import android.content.Context
import com.example.examen3.services.AlarmScheduler

interface AppContainer {
    val activityRepository: ActivityRepository
    val userPreferencesRepository: UserPreferencesRepository
    val alarmScheduler: AlarmScheduler
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val activityRepository: ActivityRepository by lazy {
        OfflineActivityRepository(ActivityDatabase.getDatabase(context).activityDao())
    }
    override val userPreferencesRepository: UserPreferencesRepository by lazy {
        UserPreferencesRepository(context)
    }
    override val alarmScheduler: AlarmScheduler by lazy {
        AlarmScheduler(context)
    }
}