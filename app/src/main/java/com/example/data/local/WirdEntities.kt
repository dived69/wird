package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plans")
data class PlanEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val durationDays: Int,
    val dailyWirds: Int = 1,
    val narration: String = "حفص", // "حفص" or "ورش"
    val startDateMillis: Long = System.currentTimeMillis(),
    val daysCompleted: Int = 8,
    val pagesPerDay: Int = 20,
    val isActive: Boolean = true,
    val isCompleted: Boolean = false,
    val currentSurahId: Int = 2,
    val currentAyahNumber: Int = 142,
    val currentPage: Int = 2
)

@Entity(tableName = "daily_readings")
data class DailyReadingEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val dateString: String, // e.g. "2026-09-07"
    val dayOfMonth: Int,
    val month: Int, // 1..12
    val year: Int,
    val dayOfWeek: Int, // 1..7
    val pagesRead: Int,
    val targetPages: Int,
    val status: String, // "COMPLETED", "PARTIAL", "MISSED"
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val surahNumber: Int,
    val surahName: String,
    val ayahNumber: Int,
    val pageNumber: Int,
    val note: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey
    val id: Int = 1,
    val currentStreak: Int = 7,
    val longestStreak: Int = 45,
    val commitmentRate: Int = 92, // Percentage
    val todayProgressPercent: Int = 65,
    val todayPagesRemaining: Int = 12,
    val todayPagesRead: Int = 8,
    val totalPagesRead: Int = 1240,
    val totalWirdsFinished: Int = 158,
    val khatmahsFinished: Int = 3,
    val completedSurahsCount: Int = 3,
    val currentSurahName: String = "سورة البقرة",
    val currentSurahNumber: Int = 2,
    val currentAyahNumber: Int = 142,
    val currentPageNumber: Int = 2,
    val preferredNarration: String = "حفص",
    val isDarkMode: Boolean = false,
    val readingTheme: String = "PAPER", // "LIGHT", "PAPER", "NIGHT"
    val dailyReminderEnabled: Boolean = true,
    val reminderHour: Int = 17,
    val reminderMinute: Int = 30,
    val fontSizeSp: Int = 26,
    val quranFontType: String = "UTHMANIC_HAFS"
)
