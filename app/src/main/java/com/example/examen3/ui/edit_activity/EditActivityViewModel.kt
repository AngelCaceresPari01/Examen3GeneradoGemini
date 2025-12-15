package com.example.examen3.ui.edit_activity

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.examen3.ActivityApplication
import com.example.examen3.data.ActivityRepository
import com.example.examen3.services.AlarmScheduler
import com.example.examen3.ui.add_activity.ActivityUiState
import com.example.examen3.ui.add_activity.toActivity
import com.example.examen3.ui.add_activity.toActivityUiState
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditActivityViewModel(
    savedStateHandle: SavedStateHandle, 
    private val activityRepository: ActivityRepository,
    private val alarmScheduler: AlarmScheduler
    ) : ViewModel() {

    var activityUiState by mutableStateOf(ActivityUiState())
        private set

    private val activityId: Int = checkNotNull(savedStateHandle["activityId"])

    init {
        viewModelScope.launch {
            activityUiState = activityRepository.getAllActivitiesStream()
                .filterNotNull()
                .first().find { it.id == activityId }?.toActivityUiState() ?: ActivityUiState()
        }
    }

    fun updateUiState(newActivityUiState: ActivityUiState) {
        activityUiState = newActivityUiState.copy(isEntryValid = newActivityUiState.validate())
    }

    suspend fun updateActivity() {
        if (activityUiState.validate()) {
            val activity = activityUiState.toActivity()
            activityRepository.updateActivity(activity)
            alarmScheduler.schedule(activity)
        }
    }

    suspend fun deleteActivity() {
        val activity = activityUiState.toActivity()
        activityRepository.deleteActivity(activity)
        alarmScheduler.cancel(activity)
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as ActivityApplication)
                EditActivityViewModel(
                    this.createSavedStateHandle(),
                    application.container.activityRepository,
                    application.container.alarmScheduler
                )
            }
        }
    }
}