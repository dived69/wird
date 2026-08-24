package com.example.service

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.MainActivity
import java.util.Calendar

data class ReminderTimeOption(
    val title: String,
    val description: String,
    val hour: Int,
    val minute: Int,
    val iconEmoji: String
)

object PredefinedReminderTimes {
    val options = listOf(
        ReminderTimeOption(
            title = "بعد صلاة الفجر",
            description = "بداية يوم مباركة ونور للقلب",
            hour = 5,
            minute = 30,
            iconEmoji = "🌅"
        ),
        ReminderTimeOption(
            title = "وقت الضحى",
            description = "ساعة هدوء واستراحة إيمانية",
            hour = 9,
            minute = 0,
            iconEmoji = "☀️"
        ),
        ReminderTimeOption(
            title = "بعد صلاة الظهر",
            description = "تجديد النشاط والهمة بالقرآن",
            hour = 13,
            minute = 0,
            iconEmoji = "🌤️"
        ),
        ReminderTimeOption(
            title = "قبل صلاة المغرب",
            description = "وقت إجابة وبركة قبل المغيب",
            hour = 17,
            minute = 30,
            iconEmoji = "🌇"
        ),
        ReminderTimeOption(
            title = "بعد صلاة العشاء",
            description = "ختام مبارك ومريح ليومك",
            hour = 20,
            minute = 30,
            iconEmoji = "🌙"
        ),
        ReminderTimeOption(
            title = "قبل النوم وقيام الليل",
            description = "سكينة النفس وراحة القلب بالآيات",
            hour = 22,
            minute = 30,
            iconEmoji = "🌌"
        )
    )

    val reminderQuotes = listOf(
        "حان موعد وردك اليومي المبارك • بضع دقائق تنير يومك بالبركة 📖✨",
        "﴿أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ﴾ • طمئن قلبك بقراءة ورد اليوم ❤️",
        "واصل مسيرتك في الختمة المباركة • صفحات يسيرة تقربك من الهدف 🌟",
        "لا تهجر القرآن الكريم • اجعل لقلبك نصيباً من نور التنزيل 🌿",
        "رتل وتدبر • موعد لقائك مع كتاب الله تعالى قد حان 🕌"
    )
}

class WirdNotificationManager(private val context: Context) {

    companion object {
        const val CHANNEL_ID = "wird_daily_reminder_channel"
        const val CHANNEL_NAME = "تذكير الورد القرآني اليومي"
        const val CHANNEL_DESC = "تنبيهات يومية مجدولة لتذكيرك بقراءة وردك المبارك ومتابعة خطة الختمة"
        const val NOTIFICATION_ID_DAILY = 1001
        const val NOTIFICATION_ID_TEST = 1002
        const val EXTRA_OPEN_WIRD = "extra_open_wird"

        const val DEFAULT_HOUR = 17
        const val DEFAULT_MINUTE = 30
    }

    init {
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, importance).apply {
                description = CHANNEL_DESC
                enableLights(true)
                enableVibration(true)
                vibrationPattern = longArrayOf(0, 300, 200, 300)
                setShowBadge(true)
                setSound(soundUri, null)
            }
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    /**
     * Schedules daily repeating alarm for exact or approximate time based on Android version
     */
    fun scheduleDailyReminder(hour: Int = DEFAULT_HOUR, minute: Int = DEFAULT_MINUTE) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return

        val intent = Intent(context, WirdReminderReceiver::class.java).apply {
            putExtra(EXTRA_OPEN_WIRD, true)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            NOTIFICATION_ID_DAILY,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val calendar = Calendar.getInstance().apply {
            timeInMillis = System.currentTimeMillis()
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            if (timeInMillis <= System.currentTimeMillis()) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
        }

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    calendar.timeInMillis,
                    pendingIntent
                )
            } else {
                alarmManager.setRepeating(
                    AlarmManager.RTC_WAKEUP,
                    calendar.timeInMillis,
                    AlarmManager.INTERVAL_DAY,
                    pendingIntent
                )
            }
        } catch (e: SecurityException) {
            // Fallback to standard repeating
            alarmManager.set(
                AlarmManager.RTC_WAKEUP,
                calendar.timeInMillis,
                pendingIntent
            )
        }
    }

    /**
     * Cancels any scheduled daily reminder alarm
     */
    fun cancelDailyReminder() {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, WirdReminderReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            NOTIFICATION_ID_DAILY,
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent)
            pendingIntent.cancel()
        }
    }

    /**
     * Sends an immediate rich notification with deep link to start reading the Wird
     */
    fun sendImmediateReminder(
        title: String = "حان موعد وردك اليومي المبارك 📖✨",
        message: String = "خصص بضع دقائق من وقتك لتدبر كتاب الله وإتمام وردك اليومي وفق خطتك المباركة."
    ) {
        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra(EXTRA_OPEN_WIRD, true)
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setSound(soundUri)
            .setVibrate(longArrayOf(0, 300, 200, 300))
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .addAction(
                android.R.drawable.ic_media_play,
                "📖 قراءة الورد الآن",
                pendingIntent
            )
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .build()

        try {
            val notificationManager = NotificationManagerCompat.from(context)
            notificationManager.notify(NOTIFICATION_ID_TEST, notification)
        } catch (e: SecurityException) {
            // Android 13+ permission catch
        }
    }
}
