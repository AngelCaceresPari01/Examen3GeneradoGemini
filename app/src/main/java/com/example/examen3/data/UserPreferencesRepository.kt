package com.example.examen3.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "user_preferences"
)

data class UserPreferences(
    val defaultReminderDays: Int
)

class UserPreferencesRepository(private val context: Context) {

    private object PreferencesKeys {
        val DEFAULT_REMINDER_DAYS = intPreferencesKey("default_reminder_days")
    }

    val userPreferencesFlow: Flow<UserPreferences> = context.dataStore.data
        .map { preferences ->
            val defaultReminderDays = preferences[PreferencesKeys.DEFAULT_REMINDER_DAYS] ?: 1
            UserPreferences(defaultReminderDays)
        }

    suspend fun updateDefaultReminderDays(defaultReminderDays: Int) {
        context.dataStore.edit {
            it[PreferencesKeys.DEFAULT_REMINDER_DAYS] = defaultReminderDays
        }
    }
}