package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.BookmarkEntity
import com.example.data.local.DailyReadingEntity
import com.example.data.local.PlanEntity
import com.example.data.local.UserStatsEntity
import com.example.data.local.WirdDatabase
import com.example.data.model.Ayah
import com.example.data.model.Badge
import com.example.data.model.PredefinedBadges
import com.example.data.model.QuranData
import com.example.data.model.QuranFontType
import com.example.data.model.ReadingThemeMode
import com.example.data.model.Surah
import com.example.data.repository.WirdRepository
import com.example.service.AudioPlayerService
import com.example.service.WirdNotificationManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class ScreenDestination {
    HOME,
    PLANS,
    STATS,
    SETTINGS,
    READING,
    CREATE_PLAN,
    SURAH_INDEX
}

enum class ReadingMode {
    TEXT,   // نص
    MUSHAF  // مصحف
}

enum class ReadingSessionType {
    PLAN_WIRD,     // قراءة الورد اليومي الملتزم بالخطة
    FREE_READING   // قراءة حرة / تصفح سورة محددة
}

class WirdViewModel(application: Application) : AndroidViewModel(application) {

    private val database = WirdDatabase.getInstance(application)
    private val repository = WirdRepository(
        planDao = database.planDao(),
        dailyReadingDao = database.dailyReadingDao(),
        bookmarkDao = database.bookmarkDao(),
        userStatsDao = database.userStatsDao()
    )

    val audioPlayerService = AudioPlayerService(application)
    val notificationManager = WirdNotificationManager(application)

    // Navigation State
    private val _currentScreen = MutableStateFlow(ScreenDestination.HOME)
    val currentScreen: StateFlow<ScreenDestination> = _currentScreen.asStateFlow()

    // Room DB Observables
    val allPlans: StateFlow<List<PlanEntity>> = repository.allPlans.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val activePlan: StateFlow<PlanEntity?> = repository.activePlan.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val userStats: StateFlow<UserStatsEntity?> = repository.userStats.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val monthlyReadings: StateFlow<List<DailyReadingEntity>> = repository.getReadingsForMonth(9, 2026).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val bookmarks: StateFlow<List<BookmarkEntity>> = repository.bookmarks.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Reading screen state
    private val _selectedSurah = MutableStateFlow<Surah>(QuranData.surahs[1]) // Default Al-Baqarah
    val selectedSurah: StateFlow<Surah> = _selectedSurah.asStateFlow()

    private val _currentPage = MutableStateFlow(2)
    val currentPage: StateFlow<Int> = _currentPage.asStateFlow()

    private val _readingMode = MutableStateFlow(ReadingMode.TEXT)
    val readingMode: StateFlow<ReadingMode> = _readingMode.asStateFlow()

    private val _readingSessionType = MutableStateFlow(ReadingSessionType.PLAN_WIRD)
    val readingSessionType: StateFlow<ReadingSessionType> = _readingSessionType.asStateFlow()

    private val _currentAyahs = MutableStateFlow<List<Ayah>>(QuranData.initialPage2Ayahs)
    val currentAyahs: StateFlow<List<Ayah>> = _currentAyahs.asStateFlow()

    private val _selectedAyahForTafseer = MutableStateFlow<Ayah?>(null)
    val selectedAyahForTafseer: StateFlow<Ayah?> = _selectedAyahForTafseer.asStateFlow()

    // Wird Completion celebration dialog
    private val _showCompletionDialog = MutableStateFlow(false)
    val showCompletionDialog: StateFlow<Boolean> = _showCompletionDialog.asStateFlow()

    // Badge Unlock Celebration Dialog
    private val _unlockedBadgeCelebration = MutableStateFlow<Badge?>(null)
    val unlockedBadgeCelebration: StateFlow<Badge?> = _unlockedBadgeCelebration.asStateFlow()

    // Reading Theme Mode (Light, Paper/Sepia, Night)
    private val _readingThemeMode = MutableStateFlow(ReadingThemeMode.PAPER)
    val readingThemeMode: StateFlow<ReadingThemeMode> = _readingThemeMode.asStateFlow()

    // Quran Font Type (Uthmanic, Naskh, IndoPak, Clean Modern)
    private val _quranFontType = MutableStateFlow(QuranFontType.UTHMANIC_HAFS)
    val quranFontType: StateFlow<QuranFontType> = _quranFontType.asStateFlow()

    // Dark Mode & Settings
    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    private val _fontSizeSp = MutableStateFlow(26)
    val fontSizeSp: StateFlow<Int> = _fontSizeSp.asStateFlow()

    private val _selectedNarration = MutableStateFlow("حفص")
    val selectedNarration: StateFlow<String> = _selectedNarration.asStateFlow()

    private val _dailyReminderEnabled = MutableStateFlow(true)
    val dailyReminderEnabled: StateFlow<Boolean> = _dailyReminderEnabled.asStateFlow()

    private val _reminderHour = MutableStateFlow(17)
    val reminderHour: StateFlow<Int> = _reminderHour.asStateFlow()

    private val _reminderMinute = MutableStateFlow(30)
    val reminderMinute: StateFlow<Int> = _reminderMinute.asStateFlow()

    init {
        // Observe user stats to update theme & font & reminder settings
        viewModelScope.launch {
            repository.userStats.collect { stats ->
                if (stats != null) {
                    _isDarkMode.value = stats.isDarkMode
                    _fontSizeSp.value = stats.fontSizeSp
                    _selectedNarration.value = stats.preferredNarration
                    _readingThemeMode.value = ReadingThemeMode.fromString(stats.readingTheme)
                    _quranFontType.value = QuranFontType.fromString(stats.quranFontType)
                    _dailyReminderEnabled.value = stats.dailyReminderEnabled
                    _reminderHour.value = stats.reminderHour
                    _reminderMinute.value = stats.reminderMinute

                    if (stats.dailyReminderEnabled) {
                        notificationManager.scheduleDailyReminder(stats.reminderHour, stats.reminderMinute)
                    }
                }
            }
        }
    }

    fun navigateTo(screen: ScreenDestination) {
        _currentScreen.value = screen
        if (screen != ScreenDestination.READING) {
            audioPlayerService.stop()
        }
    }

    /**
     * Opens reading in Daily Wird Mode (الورد اليومي الملتزم بالخطة).
     */
    fun openWirdSession(surah: Surah? = null, page: Int? = null) {
        val targetPage = page ?: _currentPage.value
        val targetSurah = surah ?: QuranData.getSurahForPage(targetPage)

        _readingSessionType.value = ReadingSessionType.PLAN_WIRD
        _selectedSurah.value = targetSurah
        _currentPage.value = targetPage
        _currentAyahs.value = QuranData.getAyahsForSurah(targetSurah.number, targetPage)
        _currentScreen.value = ScreenDestination.READING

        viewModelScope.launch {
            repository.updateReadingProgress(
                surahName = targetSurah.nameArabic,
                surahNumber = targetSurah.number,
                ayahNumber = 1,
                pageNumber = targetPage
            )
        }
    }

    /**
     * Opens reading in Free Reading Mode (قراءة وتلاوة حرة خارج الخطة).
     */
    fun openFreeReading(surah: Surah, page: Int = surah.startPage) {
        _readingSessionType.value = ReadingSessionType.FREE_READING
        _selectedSurah.value = surah
        _currentPage.value = page
        _currentAyahs.value = QuranData.getAyahsForSurah(surah.number, page)
        _currentScreen.value = ScreenDestination.READING
    }

    fun openSurah(surah: Surah, page: Int = surah.startPage) {
        openFreeReading(surah, page)
    }

    fun syncCurrentPositionToActivePlan() {
        val surah = _selectedSurah.value
        val page = _currentPage.value
        viewModelScope.launch {
            repository.syncActivePlanPosition(
                surahNumber = surah.number,
                surahName = surah.nameArabic,
                ayahNumber = 1,
                pageNumber = page
            )
        }
    }

    fun setReadingMode(mode: ReadingMode) {
        _readingMode.value = mode
    }

    fun setReadingThemeMode(mode: ReadingThemeMode) {
        _readingThemeMode.value = mode
        if (mode == ReadingThemeMode.NIGHT) {
            _isDarkMode.value = true
        } else if (_isDarkMode.value && mode != ReadingThemeMode.NIGHT) {
            _isDarkMode.value = false
        }
        viewModelScope.launch {
            repository.updateReadingTheme(mode.name)
            repository.updateDarkMode(mode == ReadingThemeMode.NIGHT)
        }
    }

    fun setQuranFontType(fontType: QuranFontType) {
        _quranFontType.value = fontType
        viewModelScope.launch {
            repository.updateQuranFontType(fontType.name)
        }
    }

    fun nextPage() {
        val next = (_currentPage.value + 1).coerceAtMost(604)
        _currentPage.value = next
        val surahForPage = QuranData.getSurahForPage(next)
        _selectedSurah.value = surahForPage
        _currentAyahs.value = QuranData.getAyahsForSurah(surahForPage.number, next)

        if (_readingSessionType.value == ReadingSessionType.PLAN_WIRD) {
            viewModelScope.launch {
                repository.updateReadingProgress(
                    surahName = surahForPage.nameArabic,
                    surahNumber = surahForPage.number,
                    ayahNumber = 1,
                    pageNumber = next
                )
            }
        }
    }

    fun previousPage() {
        val prev = (_currentPage.value - 1).coerceAtLeast(1)
        _currentPage.value = prev
        val surahForPage = QuranData.getSurahForPage(prev)
        _selectedSurah.value = surahForPage
        _currentAyahs.value = QuranData.getAyahsForSurah(surahForPage.number, prev)

        if (_readingSessionType.value == ReadingSessionType.PLAN_WIRD) {
            viewModelScope.launch {
                repository.updateReadingProgress(
                    surahName = surahForPage.nameArabic,
                    surahNumber = surahForPage.number,
                    ayahNumber = 1,
                    pageNumber = prev
                )
            }
        }
    }

    fun selectAyahForTafseer(ayah: Ayah?) {
        _selectedAyahForTafseer.value = ayah
    }

    fun onFinishWirdClicked() {
        viewModelScope.launch {
            val statsBefore = repository.userStats
            repository.completeWird(pagesReadCount = 12)
            _showCompletionDialog.value = true

            // Check if 7-day streak or first wird or other milestone reached to celebrate badge!
            val updatedStreak = (userStats.value?.currentStreak ?: 7) + 1
            if (updatedStreak == 7 || updatedStreak == 8) {
                val streakBadge = PredefinedBadges.getAllBadges(
                    currentStreak = 7,
                    longestStreak = 7,
                    totalPagesRead = 1252,
                    totalWirdsFinished = 159,
                    khatmahsFinished = 3
                ).firstOrNull { it.id == "streak_7" }
                if (streakBadge != null) {
                    _unlockedBadgeCelebration.value = streakBadge
                }
            }
        }
    }

    fun onFinishSurahCelebration() {
        viewModelScope.launch {
            repository.incrementCompletedSurahs()
            val surahBadge = PredefinedBadges.getAllBadges(
                currentStreak = userStats.value?.currentStreak ?: 7,
                longestStreak = userStats.value?.longestStreak ?: 45,
                totalPagesRead = userStats.value?.totalPagesRead ?: 1240,
                totalWirdsFinished = userStats.value?.totalWirdsFinished ?: 158,
                khatmahsFinished = userStats.value?.khatmahsFinished ?: 3,
                surahsFinishedCount = (userStats.value?.completedSurahsCount ?: 3) + 1
            ).firstOrNull { it.id == "surah_completed" }
            if (surahBadge != null) {
                _unlockedBadgeCelebration.value = surahBadge
            }
        }
    }

    fun dismissCompletionDialog() {
        _showCompletionDialog.value = false
    }

    fun dismissBadgeCelebration() {
        _unlockedBadgeCelebration.value = null
    }

    fun createNewPlan(
        name: String,
        durationDays: Int,
        dailyWirds: Int,
        narration: String
    ) {
        viewModelScope.launch {
            val safeName = if (name.isBlank()) "ختمة جديدة" else name
            repository.createPlan(
                name = safeName,
                durationDays = durationDays,
                dailyWirds = dailyWirds,
                narration = narration
            )
            _currentScreen.value = ScreenDestination.HOME
        }
    }

    fun toggleDarkMode(enableDark: Boolean) {
        _isDarkMode.value = enableDark
        _readingThemeMode.value = if (enableDark) ReadingThemeMode.NIGHT else ReadingThemeMode.PAPER
        viewModelScope.launch {
            repository.updateDarkMode(enableDark)
            repository.updateReadingTheme(if (enableDark) ReadingThemeMode.NIGHT.name else ReadingThemeMode.PAPER.name)
        }
    }

    fun updateDailyReminder(enabled: Boolean, hour: Int = _reminderHour.value, minute: Int = _reminderMinute.value) {
        _dailyReminderEnabled.value = enabled
        _reminderHour.value = hour
        _reminderMinute.value = minute

        if (enabled) {
            notificationManager.scheduleDailyReminder(hour, minute)
        } else {
            notificationManager.cancelDailyReminder()
        }

        viewModelScope.launch {
            repository.updateDailyReminderSettings(enabled, hour, minute)
        }
    }

    fun sendTestReminderNotification() {
        notificationManager.sendImmediateReminder(
            title = "تذكير الورد اليومي المبارك 📖✨",
            message = "حان موعد قراءة وردك اليومي ومتابعة خطتك. بضع دقائق مع كتاب الله تملأ يومك بركة ونوراً."
        )
    }

    fun updateFontSize(newSize: Int) {
        _fontSizeSp.value = newSize
        viewModelScope.launch {
            repository.updateFontSize(newSize)
        }
    }

    fun setNarration(narration: String) {
        _selectedNarration.value = narration
        viewModelScope.launch {
            repository.updateNarration(narration)
        }
    }

    fun toggleBookmark(ayah: Ayah) {
        viewModelScope.launch {
            repository.toggleBookmark(
                surahNumber = ayah.surahNumber,
                surahName = _selectedSurah.value.nameArabic,
                ayahNumber = ayah.ayahNumber,
                pageNumber = ayah.pageNumber
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioPlayerService.stop()
    }
}
