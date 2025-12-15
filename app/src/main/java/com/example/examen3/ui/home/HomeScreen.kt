package com.example.examen3.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examen3.data.Activity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory = HomeViewModel.Factory),
    onAddActivity: () -> Unit,
    onEditActivity: (Int) -> Unit
) {
    val homeUiState by viewModel.homeUiState.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddActivity) {
                Icon(Icons.Default.Add, contentDescription = "Add Activity")
            }
        }
    ) {
        LazyColumn(modifier = modifier.padding(16.dp)) {
            items(homeUiState.itemList) { activity ->
                ActivityItem(activity = activity, onActivityClick = onEditActivity)
            }
        }
    }
}

@Composable
fun ActivityItem(activity: Activity, onActivityClick: (Int) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onActivityClick(activity.id) }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = activity.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Due: ${activity.dueDate.toDateString()}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

fun Long.toDateString(): String {
    val date = Date(this)
    val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    return format.format(date)
}