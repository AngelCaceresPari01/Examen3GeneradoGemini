package com.example.examen3.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Activity::class], version = 1, exportSchema = false)
abstract class ActivityDatabase : RoomDatabase() {

    abstract fun activityDao(): ActivityDao

    companion object {
        @Volatile
        private var Instance: ActivityDatabase? = null

        fun getDatabase(context: Context): ActivityDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, ActivityDatabase::class.java, "activity_database")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}