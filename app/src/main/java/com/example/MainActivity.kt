package com.example

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.service.WirdNotificationManager
import com.example.ui.components.BadgeUnlockedDialog
import com.example.ui.components.CompletionDialog
import com.example.ui.components.WirdBottomBar
import com.example.ui.screens.home.HomeScreen
import com.example.ui.screens.plans.CreatePlanScreen
import com.example.ui.screens.plans.PlansListScreen
import com.example.ui.screens.reading.ReadingScreen
import com.example.ui.screens.settings.SettingsScreen
import com.example.ui.screens.stats.StatisticsScreen
import com.example.ui.screens.surahs.SurahIndexScreen
import com.example.ui.theme.WirdTheme
import com.example.ui.viewmodel.ScreenDestination
import com.example.ui.viewmodel.WirdViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: WirdViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        handleNotificationIntent(intent)

        setContent {
            val isDarkMode by viewModel.isDarkMode.collectAsState()

            WirdTheme(darkTheme = isDarkMode) {
                WirdApp(viewModel = viewModel)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleNotificationIntent(intent)
    }

    private fun handleNotificationIntent(intent: Intent?) {
        if (intent?.getBooleanExtra(WirdNotificationManager.EXTRA_OPEN_WIRD, false) == true) {
            viewModel.openWirdSession()
        }
    }
}

@Composable
fun WirdApp(viewModel: WirdViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val userStats by viewModel.userStats.collectAsState()
    val activePlan by viewModel.activePlan.collectAsState()
    val allPlans by viewModel.allPlans.collectAsState()
    val monthlyReadings by viewModel.monthlyReadings.collectAsState()
    val selectedSurah by viewModel.selectedSurah.collectAsState()
    val currentAyahs by viewModel.currentAyahs.collectAsState()
    val currentPage by viewModel.currentPage.collectAsState()
    val readingMode by viewModel.readingMode.collectAsState()
    val readingThemeMode by viewModel.readingThemeMode.collectAsState()
    val quranFontType by viewModel.quranFontType.collectAsState()
    val readingSessionType by viewModel.readingSessionType.collectAsState()
    val showCompletionDialog by viewModel.showCompletionDialog.collectAsState()
    val unlockedBadgeCelebration by viewModel.unlockedBadgeCelebration.collectAsState()
    val fontSizeSp by viewModel.fontSizeSp.collectAsState()
    val isDarkMode by viewModel.isDarkMode.collectAsState()
    val selectedNarration by viewModel.selectedNarration.collectAsState()
    val dailyReminderEnabled by viewModel.dailyReminderEnabled.collectAsState()
    val reminderHour by viewModel.reminderHour.collectAsState()
    val reminderMinute by viewModel.reminderMinute.collectAsState()
    val reciterName by viewModel.audioPlayerService.reciterName.collectAsState()

    // Determine if bottom navigation bar should be shown (hidden on Reading and Create Plan task screens)
    val showBottomBar = currentScreen in listOf(
        ScreenDestination.HOME,
        ScreenDestination.PLANS,
        ScreenDestination.STATS,
        ScreenDestination.SETTINGS
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        bottomBar = {
            if (showBottomBar) {
                WirdBottomBar(
                    currentDestination = currentScreen,
                    onNavigate = { destination ->
                        viewModel.navigateTo(destination)
                    }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = currentScreen,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "screen_transition"
            ) { targetScreen ->
                when (targetScreen) {
                    ScreenDestination.HOME -> {
                        HomeScreen(
                            stats = userStats,
                            activePlan = activePlan,
                            onNavigate = { viewModel.navigateTo(it) },
                            onContinueReading = {
                                viewModel.openWirdSession(
                                    surah = selectedSurah,
                                    page = currentPage
                                )
                            },
                            onUpdateDailyReminder = { enabled, hour, minute ->
                                viewModel.updateDailyReminder(enabled, hour, minute)
                            },
                            onSendTestNotification = {
                                viewModel.sendTestReminderNotification()
                            }
                        )
                    }

                    ScreenDestination.PLANS -> {
                        PlansListScreen(
                            plans = allPlans,
                            currentPage = currentPage,
                            onNavigate = { viewModel.navigateTo(it) },
                            onContinuePlan = { plan ->
                                viewModel.openWirdSession(
                                    surah = selectedSurah,
                                    page = plan.currentPage
                                )
                            },
                            onOpenSurah = { surah, page ->
                                viewModel.openSurah(surah, page)
                            }
                        )
                    }

                    ScreenDestination.STATS -> {
                        StatisticsScreen(
                            stats = userStats,
                            activePlan = activePlan,
                            readings = monthlyReadings,
                            currentPage = currentPage,
                            onNavigate = { viewModel.navigateTo(it) },
                            onOpenJuzReading = { page ->
                                val surah = com.example.data.model.QuranData.getSurahForPage(page)
                                viewModel.openFreeReading(surah = surah, page = page)
                            }
                        )
                    }

                    ScreenDestination.SETTINGS -> {
                        SettingsScreen(
                            isDarkMode = isDarkMode,
                            readingThemeMode = readingThemeMode,
                            fontSizeSp = fontSizeSp,
                            selectedNarration = selectedNarration,
                            currentReciter = reciterName,
                            dailyReminderEnabled = dailyReminderEnabled,
                            reminderHour = reminderHour,
                            reminderMinute = reminderMinute,
                            onDarkModeToggle = { viewModel.toggleDarkMode(it) },
                            onReadingThemeChange = { viewModel.setReadingThemeMode(it) },
                            onDailyReminderToggle = { viewModel.updateDailyReminder(it) },
                            onDailyReminderUpdate = { enabled, hour, minute ->
                                viewModel.updateDailyReminder(enabled, hour, minute)
                            },
                            onSendTestNotification = { viewModel.sendTestReminderNotification() },
                            onFontSizeChange = { viewModel.updateFontSize(it) },
                            onNarrationChange = { viewModel.setNarration(it) },
                            onReciterChange = { viewModel.audioPlayerService.setReciter(it) },
                            onNavigate = { viewModel.navigateTo(it) }
                        )
                    }

                    ScreenDestination.READING -> {
                        ReadingScreen(
                            surah = selectedSurah,
                            ayahs = currentAyahs,
                            currentPage = currentPage,
                            readingMode = readingMode,
                            readingThemeMode = readingThemeMode,
                            quranFontType = quranFontType,
                            sessionType = readingSessionType,
                            activePlanName = activePlan?.name,
                            audioPlayer = viewModel.audioPlayerService,
                            fontSizeSp = fontSizeSp,
                            onBack = { viewModel.navigateTo(ScreenDestination.HOME) },
                            onReadingModeChange = { viewModel.setReadingMode(it) },
                            onReadingThemeChange = { viewModel.setReadingThemeMode(it) },
                            onFontTypeChange = { viewModel.setQuranFontType(it) },
                            onFontSizeChange = { viewModel.updateFontSize(it) },
                            onNextPage = { viewModel.nextPage() },
                            onPreviousPage = { viewModel.previousPage() },
                            onFinishWird = { viewModel.onFinishWirdClicked() },
                            onFinishFreeReading = { viewModel.navigateTo(ScreenDestination.HOME) },
                            onSyncPositionWithPlan = { viewModel.syncCurrentPositionToActivePlan() },
                            onFinishSurah = { viewModel.onFinishSurahCelebration() },
                            onBookmarkToggle = { viewModel.toggleBookmark(it) }
                        )
                    }

                    ScreenDestination.CREATE_PLAN -> {
                        CreatePlanScreen(
                            onBack = { viewModel.navigateTo(ScreenDestination.PLANS) },
                            onCreatePlan = { name, duration, dailyWirds, narration ->
                                viewModel.createNewPlan(name, duration, dailyWirds, narration)
                            }
                        )
                    }

                    ScreenDestination.SURAH_INDEX -> {
                        SurahIndexScreen(
                            onBack = { viewModel.navigateTo(ScreenDestination.HOME) },
                            onSurahClick = { surah, page ->
                                viewModel.openFreeReading(surah = surah, page = page)
                            }
                        )
                    }
                }
            }

            // Wird Completion Celebration Dialog
            if (showCompletionDialog) {
                CompletionDialog(
                    streakCount = userStats?.currentStreak ?: 7,
                    pagesReadCount = userStats?.todayPagesRead ?: 8,
                    onDismiss = { viewModel.dismissCompletionDialog() }
                )
            }

            // Milestone Badge Celebration Dialog
            unlockedBadgeCelebration?.let { badge ->
                BadgeUnlockedDialog(
                    badge = badge,
                    onDismiss = { viewModel.dismissBadgeCelebration() }
                )
            }
        }
    }
}
