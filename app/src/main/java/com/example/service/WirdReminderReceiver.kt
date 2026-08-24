package com.example.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.data.local.WirdDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class WirdReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action

        if (action == Intent.ACTION_BOOT_COMPLETED || action == Intent.ACTION_MY_PACKAGE_REPLACED) {
            // Restore scheduled alarm on boot
            val database = WirdDatabase.getInstance(context)
            CoroutineScope(Dispatchers.IO).launch {
                val stats = database.userStatsDao().getUserStats()
                if (stats != null && stats.dailyReminderEnabled) {
                    val notificationManager = WirdNotificationManager(context)
                    notificationManager.scheduleDailyReminder(stats.reminderHour, stats.reminderMinute)
                }
            }
            return
        }

        // Send daily reminder notification with random/inspirational quote
        val notificationManager = WirdNotificationManager(context)
        val quotes = PredefinedReminderTimes.reminderQuotes
        val quoteIndex = (System.currentTimeMillis() / (1000 * 60 * 60 * 24)).toInt() % quotes.size
        val dailyMessage = quotes[quoteIndex]

        notificationManager.sendImmediateReminder(
            title = "تذكير الورد القرآني اليومي 📖✨",
            message = dailyMessage
        )

        // Reschedule for next day (for exact alarms)
        val database = WirdDatabase.getInstance(context)
        CoroutineScope(Dispatchers.IO).launch {
            val stats = database.userStatsDao().getUserStats()
            if (stats != null && stats.dailyReminderEnabled) {
                notificationManager.scheduleDailyReminder(stats.reminderHour, stats.reminderMinute)
            }
        }
    }
}
