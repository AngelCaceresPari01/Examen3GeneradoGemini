package com.example.examen3.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.examen3.ActivityApplication
import com.example.examen3.data.Activity
import com.example.examen3.data.ActivityRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class HomeScreenUiState(
    val itemList: List<Activity> = listOf()
)

class HomeViewModel(activityRepository: ActivityRepository) : ViewModel() {

    val homeUiState: StateFlow<HomeScreenUiState> = activityRepository.getAllActivitiesStream().map { HomeScreenUiState(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = HomeScreenUiState()
        )

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as ActivityApplication)
                HomeViewModel(application.container.activityRepository)
            }
        }
    }
}