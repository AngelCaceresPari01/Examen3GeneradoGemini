package com.example.examen3.services

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class ReminderBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val serviceIntent = Intent(context, NotificationService::class.java).apply {
            putExtra("activity_title", intent.getStringExtra("activity_title"))
            putExtra("activity_id", intent.getIntExtra("activity_id", 0))
        }
        context.startForegroundService(serviceIntent)
    }
}