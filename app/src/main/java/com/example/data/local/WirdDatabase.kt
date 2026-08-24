package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        PlanEntity::class,
        DailyReadingEntity::class,
        BookmarkEntity::class,
        UserStatsEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class WirdDatabase : RoomDatabase() {

    abstract fun planDao(): PlanDao
    abstract fun dailyReadingDao(): DailyReadingDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun userStatsDao(): UserStatsDao

    companion object {
        @Volatile
        private var INSTANCE: WirdDatabase? = null

        fun getInstance(context: Context): WirdDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    WirdDatabase::class.java,
                    "wird_database.db"
                )
                    .addCallback(DatabaseCallback())
                    .fallbackToDestructiveMigration(true)
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        seedDatabase(database)
                    }
                }
            }
        }

        suspend fun seedDatabase(database: WirdDatabase) {
            // Seed initial active plan
            val initialPlan = PlanEntity(
                id = 1,
                name = "خطة الختمة الرمضانية",
                durationDays = 30,
                dailyWirds = 1,
                narration = "حفص",
                startDateMillis = System.currentTimeMillis() - (8L * 24 * 60 * 60 * 1000),
                daysCompleted = 8,
                pagesPerDay = 20,
                isActive = true,
                isCompleted = false,
                currentSurahId = 2,
                currentAyahNumber = 142,
                currentPage = 2
            )
            database.planDao().insertPlan(initialPlan)

            // Seed user stats matching screenshots
            val initialStats = UserStatsEntity(
                id = 1,
                currentStreak = 7,
                longestStreak = 45,
                commitmentRate = 92,
                todayProgressPercent = 65,
                todayPagesRemaining = 12,
                todayPagesRead = 8,
                totalPagesRead = 1240,
                totalWirdsFinished = 158,
                khatmahsFinished = 3,
                completedSurahsCount = 3,
                currentSurahName = "سورة البقرة",
                currentSurahNumber = 2,
                currentAyahNumber = 142,
                currentPageNumber = 2,
                preferredNarration = "حفص",
                isDarkMode = false,
                readingTheme = "PAPER",
                dailyReminderEnabled = true,
                reminderHour = 17,
                reminderMinute = 30,
                fontSizeSp = 26,
                quranFontType = "UTHMANIC_HAFS"
            )
            database.userStatsDao().insertOrUpdateStats(initialStats)

            // Seed September activity calendar matching screenshot
            val sampleReadings = listOf(
                DailyReadingEntity(dateString = "2026-09-01", dayOfMonth = 1, month = 9, year = 2026, dayOfWeek = 3, pagesRead = 10, targetPages = 20, status = "PARTIAL"),
                DailyReadingEntity(dateString = "2026-09-02", dayOfMonth = 2, month = 9, year = 2026, dayOfWeek = 4, pagesRead = 12, targetPages = 20, status = "PARTIAL"),
                DailyReadingEntity(dateString = "2026-09-03", dayOfMonth = 3, month = 9, year = 2026, dayOfWeek = 5, pagesRead = 15, targetPages = 20, status = "PARTIAL"),
                DailyReadingEntity(dateString = "2026-09-04", dayOfMonth = 4, month = 9, year = 2026, dayOfWeek = 6, pagesRead = 18, targetPages = 20, status = "PARTIAL"),
                DailyReadingEntity(dateString = "2026-09-05", dayOfMonth = 5, month = 9, year = 2026, dayOfWeek = 7, pagesRead = 20, targetPages = 20, status = "COMPLETED"),
                DailyReadingEntity(dateString = "2026-09-06", dayOfMonth = 6, month = 9, year = 2026, dayOfWeek = 1, pagesRead = 20, targetPages = 20, status = "COMPLETED"),
                DailyReadingEntity(dateString = "2026-09-07", dayOfMonth = 7, month = 9, year = 2026, dayOfWeek = 2, pagesRead = 20, targetPages = 20, status = "COMPLETED"),
                DailyReadingEntity(dateString = "2026-09-08", dayOfMonth = 8, month = 9, year = 2026, dayOfWeek = 3, pagesRead = 20, targetPages = 20, status = "COMPLETED"),
                DailyReadingEntity(dateString = "2026-09-09", dayOfMonth = 9, month = 9, year = 2026, dayOfWeek = 4, pagesRead = 20, targetPages = 20, status = "COMPLETED"),
                DailyReadingEntity(dateString = "2026-09-10", dayOfMonth = 10, month = 9, year = 2026, dayOfWeek = 5, pagesRead = 0, targetPages = 20, status = "MISSED"),
                DailyReadingEntity(dateString = "2026-09-11", dayOfMonth = 11, month = 9, year = 2026, dayOfWeek = 6, pagesRead = 20, targetPages = 20, status = "COMPLETED"),
                DailyReadingEntity(dateString = "2026-09-12", dayOfMonth = 12, month = 9, year = 2026, dayOfWeek = 7, pagesRead = 20, targetPages = 20, status = "COMPLETED"),
                DailyReadingEntity(dateString = "2026-09-13", dayOfMonth = 13, month = 9, year = 2026, dayOfWeek = 1, pagesRead = 20, targetPages = 20, status = "COMPLETED"),
                DailyReadingEntity(dateString = "2026-09-14", dayOfMonth = 14, month = 9, year = 2026, dayOfWeek = 2, pagesRead = 20, targetPages = 20, status = "COMPLETED")
            )
            database.dailyReadingDao().insertAllReadings(sampleReadings)
        }
    }
}
