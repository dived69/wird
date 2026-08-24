package com.example.data.repository

import com.example.data.local.BookmarkDao
import com.example.data.local.BookmarkEntity
import com.example.data.local.DailyReadingDao
import com.example.data.local.DailyReadingEntity
import com.example.data.local.PlanDao
import com.example.data.local.PlanEntity
import com.example.data.local.UserStatsDao
import com.example.data.local.UserStatsEntity
import kotlinx.coroutines.flow.Flow

class WirdRepository(
    private val planDao: PlanDao,
    private val dailyReadingDao: DailyReadingDao,
    private val bookmarkDao: BookmarkDao,
    private val userStatsDao: UserStatsDao
) {
    val allPlans: Flow<List<PlanEntity>> = planDao.getAllPlans()
    val activePlan: Flow<PlanEntity?> = planDao.getActivePlan()
    val userStats: Flow<UserStatsEntity?> = userStatsDao.getUserStatsFlow()
    val bookmarks: Flow<List<BookmarkEntity>> = bookmarkDao.getAllBookmarks()

    fun getReadingsForMonth(month: Int, year: Int): Flow<List<DailyReadingEntity>> =
        dailyReadingDao.getReadingsForMonth(month, year)

    suspend fun createPlan(
        name: String,
        durationDays: Int,
        dailyWirds: Int,
        narration: String
    ): Long {
        val totalPagesInQuran = 604
        val pagesPerDay = (totalPagesInQuran / durationDays.coerceAtLeast(1)).coerceAtLeast(1)
        val newPlan = PlanEntity(
            name = name,
            durationDays = durationDays,
            dailyWirds = dailyWirds,
            narration = narration,
            startDateMillis = System.currentTimeMillis(),
            daysCompleted = 0,
            pagesPerDay = pagesPerDay,
            isActive = true,
            isCompleted = false,
            currentSurahId = 1,
            currentAyahNumber = 1,
            currentPage = 1
        )
        val planId = planDao.insertPlan(newPlan)
        planDao.deactivateOtherPlans(planId)
        return planId
    }

    suspend fun completeWird(pagesReadCount: Int = 12) {
        val stats = userStatsDao.getUserStats() ?: UserStatsEntity()
        val updatedStats = stats.copy(
            currentStreak = stats.currentStreak + 1,
            longestStreak = maxOf(stats.longestStreak, stats.currentStreak + 1),
            todayProgressPercent = 100,
            todayPagesRemaining = 0,
            todayPagesRead = stats.todayPagesRead + pagesReadCount,
            totalPagesRead = stats.totalPagesRead + pagesReadCount,
            totalWirdsFinished = stats.totalWirdsFinished + 1,
            commitmentRate = minOf(100, stats.commitmentRate + 1)
        )
        userStatsDao.insertOrUpdateStats(updatedStats)

        // Update active plan dynamically
        val active = planDao.getActivePlanSync()
        if (active != null) {
            val nextDaysCompleted = minOf(active.durationDays, active.daysCompleted + 1)
            val isFinished = nextDaysCompleted >= active.durationDays
            val nextPage = minOf(604, active.currentPage + active.pagesPerDay)
            planDao.updatePlan(
                active.copy(
                    daysCompleted = nextDaysCompleted,
                    isCompleted = isFinished,
                    currentPage = nextPage
                )
            )
        }

        // Record daily reading in calendar
        val calendar = java.util.Calendar.getInstance()
        val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)
        val month = calendar.get(java.util.Calendar.MONTH) + 1
        val year = calendar.get(java.util.Calendar.YEAR)
        val dayOfWeek = calendar.get(java.util.Calendar.DAY_OF_WEEK)
        val dateString = String.format("%04d-%02d-%02d", year, month, day)

        val targetPages = active?.pagesPerDay ?: 20
        val dailyReading = DailyReadingEntity(
            dateString = dateString,
            dayOfMonth = day,
            month = month,
            year = year,
            dayOfWeek = dayOfWeek,
            pagesRead = pagesReadCount,
            targetPages = targetPages,
            status = "COMPLETED"
        )
        dailyReadingDao.insertOrUpdateReading(dailyReading)
    }

    suspend fun syncActivePlanPosition(surahNumber: Int, surahName: String, ayahNumber: Int, pageNumber: Int) {
        val stats = userStatsDao.getUserStats() ?: UserStatsEntity()
        userStatsDao.insertOrUpdateStats(
            stats.copy(
                currentSurahName = surahName,
                currentSurahNumber = surahNumber,
                currentAyahNumber = ayahNumber,
                currentPageNumber = pageNumber
            )
        )
        val active = planDao.getActivePlanSync()
        if (active != null) {
            planDao.updatePlan(
                active.copy(
                    currentSurahId = surahNumber,
                    currentAyahNumber = ayahNumber,
                    currentPage = pageNumber
                )
            )
        }
    }

    suspend fun updateReadingProgress(surahName: String, surahNumber: Int, ayahNumber: Int, pageNumber: Int) {
        val stats = userStatsDao.getUserStats() ?: UserStatsEntity()
        userStatsDao.insertOrUpdateStats(
            stats.copy(
                currentSurahName = surahName,
                currentSurahNumber = surahNumber,
                currentAyahNumber = ayahNumber,
                currentPageNumber = pageNumber
            )
        )
    }

    suspend fun updateReadingTheme(readingTheme: String) {
        val stats = userStatsDao.getUserStats() ?: UserStatsEntity()
        userStatsDao.insertOrUpdateStats(stats.copy(readingTheme = readingTheme))
    }

    suspend fun updateDailyReminderSettings(enabled: Boolean, hour: Int, minute: Int) {
        val stats = userStatsDao.getUserStats() ?: UserStatsEntity()
        userStatsDao.insertOrUpdateStats(
            stats.copy(
                dailyReminderEnabled = enabled,
                reminderHour = hour,
                reminderMinute = minute
            )
        )
    }

    suspend fun incrementCompletedSurahs() {
        val stats = userStatsDao.getUserStats() ?: UserStatsEntity()
        userStatsDao.insertOrUpdateStats(
            stats.copy(completedSurahsCount = stats.completedSurahsCount + 1)
        )
    }

    suspend fun updateDarkMode(isDark: Boolean) {
        val stats = userStatsDao.getUserStats() ?: UserStatsEntity()
        userStatsDao.insertOrUpdateStats(stats.copy(isDarkMode = isDark))
    }

    suspend fun updateFontSize(fontSizeSp: Int) {
        val stats = userStatsDao.getUserStats() ?: UserStatsEntity()
        userStatsDao.insertOrUpdateStats(stats.copy(fontSizeSp = fontSizeSp))
    }

    suspend fun updateQuranFontType(fontTypeName: String) {
        val stats = userStatsDao.getUserStats() ?: UserStatsEntity()
        userStatsDao.insertOrUpdateStats(stats.copy(quranFontType = fontTypeName))
    }

    suspend fun updateNarration(narration: String) {
        val stats = userStatsDao.getUserStats() ?: UserStatsEntity()
        userStatsDao.insertOrUpdateStats(stats.copy(preferredNarration = narration))
    }

    suspend fun toggleBookmark(surahNumber: Int, surahName: String, ayahNumber: Int, pageNumber: Int) {
        bookmarkDao.insertBookmark(
            BookmarkEntity(
                surahNumber = surahNumber,
                surahName = surahName,
                ayahNumber = ayahNumber,
                pageNumber = pageNumber
            )
        )
    }

    suspend fun removeBookmark(bookmarkId: Long) {
        bookmarkDao.deleteBookmark(bookmarkId)
    }

    suspend fun activatePlan(planId: Long) {
        val plan = planDao.getPlanById(planId)
        if (plan != null) {
            planDao.deactivateOtherPlans(planId)
            planDao.updatePlan(plan.copy(isActive = true))
        }
    }
}
