package com.example.examen3.ui.add_activity

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.examen3.ActivityApplication
import com.example.examen3.data.Activity
import com.example.examen3.data.ActivityRepository
import com.example.examen3.services.AlarmScheduler

class AddActivityViewModel(
    private val activityRepository: ActivityRepository,
    private val alarmScheduler: AlarmScheduler
    ) : ViewModel() {

    var activityUiState by mutableStateOf(ActivityUiState())
        private set

    fun updateUiState(newActivityUiState: ActivityUiState) {
        activityUiState = newActivityUiState.copy(isEntryValid = newActivityUiState.validate())
    }

    suspend fun saveActivity() {
        if (activityUiState.validate()) {
            val activity = activityUiState.toActivity()
            activityRepository.insertActivity(activity)
            alarmScheduler.schedule(activity)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as ActivityApplication)
                AddActivityViewModel(
                    application.container.activityRepository,
                    application.container.alarmScheduler
                )
            }
        }
    }
}

data class ActivityUiState(
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val dueDate: String = "",
    val reminderDays: String = "",
    val isEntryValid: Boolean = false
) {
    fun validate(): Boolean {
        return title.isNotBlank() && dueDate.isNotBlank()
    }
}

fun ActivityUiState.toActivity(): Activity = Activity(
    id = id,
    title = title,
    description = description,
    dueDate = dueDate.toLongOrNull() ?: 0,
    reminderDays = reminderDays.toIntOrNull() ?: 0
)

fun Activity.toActivityUiState(): ActivityUiState = ActivityUiState(
    id = id,
    title = title,
    description = description,
    dueDate = dueDate.toString(),
    reminderDays = reminderDays.toString()
)