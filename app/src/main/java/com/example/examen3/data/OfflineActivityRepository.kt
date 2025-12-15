package com.example.examen3.data

import kotlinx.coroutines.flow.Flow

class OfflineActivityRepository(private val activityDao: ActivityDao) : ActivityRepository {
    override fun getAllActivitiesStream(): Flow<List<Activity>> = activityDao.getAllActivities()

    override suspend fun insertActivity(activity: Activity) = activityDao.insert(activity)

    override suspend fun deleteActivity(activity: Activity) = activityDao.delete(activity)

    override suspend fun updateActivity(activity: Activity) = activityDao.update(activity)
}