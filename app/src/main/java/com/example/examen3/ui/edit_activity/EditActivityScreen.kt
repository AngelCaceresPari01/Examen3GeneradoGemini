package com.example.examen3.ui.edit_activity

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditActivityScreen(
    modifier: Modifier = Modifier,
    viewModel: EditActivityViewModel = viewModel(factory = EditActivityViewModel.Factory),
    onSave: () -> Unit,
    onDelete: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    var showDatePicker by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Edit Activity", style = androidx.compose.material3.MaterialTheme.typography.headlineSmall)
        OutlinedTextField(
            value = viewModel.activityUiState.title,
            onValueChange = { viewModel.updateUiState(viewModel.activityUiState.copy(title = it)) },
            label = { Text("Title*") },
            modifier = Modifier.fillMaxWidth(),
            isError = viewModel.activityUiState.title.isBlank(),
            singleLine = true
        )
        OutlinedTextField(
            value = viewModel.activityUiState.description,
            onValueChange = { viewModel.updateUiState(viewModel.activityUiState.copy(description = it)) },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = false
        )
        OutlinedTextField(
            value = viewModel.activityUiState.dueDate,
            onValueChange = { viewModel.updateUiState(viewModel.activityUiState.copy(dueDate = it)) },
            label = { Text("Due Date*") },
            modifier = Modifier.fillMaxWidth(),
            isError = viewModel.activityUiState.dueDate.isBlank(),
            readOnly = true,
            trailingIcon = {
                TextButton(onClick = { showDatePicker = true }) {
                    Text("Select Date")
                }
            }
        )
        OutlinedTextField(
            value = viewModel.activityUiState.reminderDays,
            onValueChange = { viewModel.updateUiState(viewModel.activityUiState.copy(reminderDays = it)) },
            label = { Text("Reminder (in days before due date)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Button(
            onClick = { 
                coroutineScope.launch {
                    viewModel.updateActivity()
                    onSave()
                }
            },
            enabled = viewModel.activityUiState.isEntryValid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Update")
        }
        Button(
            onClick = { 
                coroutineScope.launch {
                    viewModel.deleteActivity()
                    onDelete()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Delete")
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let {
                            viewModel.updateUiState(viewModel.activityUiState.copy(dueDate = it.toString()))
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}