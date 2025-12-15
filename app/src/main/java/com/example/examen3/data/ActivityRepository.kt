package com.example.examen3.data

import kotlinx.coroutines.flow.Flow

interface ActivityRepository {
    fun getAllActivitiesStream(): Flow<List<Activity>>

    suspend fun insertActivity(activity: Activity)

    suspend fun deleteActivity(activity: Activity)

    suspend fun updateActivity(activity: Activity)
}