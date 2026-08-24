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
import com.example.data.model.QuranData
import com.example.data.model.Surah
import com.example.data.repository.WirdRepository
import com.example.service.AudioPlayerService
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

class WirdViewModel(application: Application) : AndroidViewModel(application) {

    private val database = WirdDatabase.getInstance(application)
    private val repository = WirdRepository(
        planDao = database.planDao(),
        dailyReadingDao = database.dailyReadingDao(),
        bookmarkDao = database.bookmarkDao(),
        userStatsDao = database.userStatsDao()
    )

    val audioPlayerService = AudioPlayerService(application)

    // Navigation State
    private val _currentScreen = MutableStateFlow(ScreenDestination.HOME)
    val currentScreen: StateFlow<ScreenDestination> = _currentScreen.asStateFlow()

    // Active Plan & Plans list
    val activePlan: StateFlow<PlanEntity?> = repository.activePlan
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val allPlans: StateFlow<List<PlanEntity>> = repository.allPlans
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val userStats: StateFlow<UserStatsEntity?> = repository.userStats
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val bookmarks: StateFlow<List<BookmarkEntity>> = repository.bookmarks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val monthlyReadings: StateFlow<List<DailyReadingEntity>> = repository.getReadingsForMonth(9, 2026)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Reading screen state
    private val _selectedSurah = MutableStateFlow<Surah>(QuranData.surahs[1]) // Default Al-Baqarah
    val selectedSurah: StateFlow<Surah> = _selectedSurah.asStateFlow()

    private val _currentPage = MutableStateFlow(2)
    val currentPage: StateFlow<Int> = _currentPage.asStateFlow()

    private val _readingMode = MutableStateFlow(ReadingMode.TEXT)
    val readingMode: StateFlow<ReadingMode> = _readingMode.asStateFlow()

    private val _currentAyahs = MutableStateFlow<List<Ayah>>(QuranData.initialPage2Ayahs)
    val currentAyahs: StateFlow<List<Ayah>> = _currentAyahs.asStateFlow()

    private val _selectedAyahForTafseer = MutableStateFlow<Ayah?>(null)
    val selectedAyahForTafseer: StateFlow<Ayah?> = _selectedAyahForTafseer.asStateFlow()

    // Wird Completion celebration dialog
    private val _showCompletionDialog = MutableStateFlow(false)
    val showCompletionDialog: StateFlow<Boolean> = _showCompletionDialog.asStateFlow()

    // Dark Mode & Settings
    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    private val _fontSizeSp = MutableStateFlow(26)
    val fontSizeSp: StateFlow<Int> = _fontSizeSp.asStateFlow()

    private val _selectedNarration = MutableStateFlow("حفص")
    val selectedNarration: StateFlow<String> = _selectedNarration.asStateFlow()

    init {
        // Observe user stats to update theme & font settings
        viewModelScope.launch {
            repository.userStats.collect { stats ->
                if (stats != null) {
                    _isDarkMode.value = stats.isDarkMode
                    _fontSizeSp.value = stats.fontSizeSp
                    _selectedNarration.value = stats.preferredNarration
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

    fun openSurah(surah: Surah, page: Int = surah.startPage) {
        _selectedSurah.value = surah
        _currentPage.value = page
        _currentAyahs.value = QuranData.getAyahsForSurah(surah.number, page)
        _currentScreen.value = ScreenDestination.READING

        viewModelScope.launch {
            repository.updateReadingProgress(
                surahName = surah.nameArabic,
                surahNumber = surah.number,
                ayahNumber = 1,
                pageNumber = page
            )
        }
    }

    fun setReadingMode(mode: ReadingMode) {
        _readingMode.value = mode
    }

    fun nextPage() {
        val next = (_currentPage.value + 1).coerceAtMost(604)
        _currentPage.value = next
        _currentAyahs.value = QuranData.getAyahsForSurah(_selectedSurah.value.number, next)
    }

    fun previousPage() {
        val prev = (_currentPage.value - 1).coerceAtLeast(1)
        _currentPage.value = prev
        _currentAyahs.value = QuranData.getAyahsForSurah(_selectedSurah.value.number, prev)
    }

    fun selectAyahForTafseer(ayah: Ayah?) {
        _selectedAyahForTafseer.value = ayah
    }

    fun onFinishWirdClicked() {
        viewModelScope.launch {
            repository.completeWird(pagesReadCount = 12)
            _showCompletionDialog.value = true
        }
    }

    fun dismissCompletionDialog() {
        _showCompletionDialog.value = false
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
        viewModelScope.launch {
            repository.updateDarkMode(enableDark)
        }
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
