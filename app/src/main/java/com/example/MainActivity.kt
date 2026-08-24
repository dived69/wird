package com.example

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

        setContent {
            val isDarkMode by viewModel.isDarkMode.collectAsState()

            WirdTheme(darkTheme = isDarkMode) {
                WirdApp(viewModel = viewModel)
            }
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
    val showCompletionDialog by viewModel.showCompletionDialog.collectAsState()
    val fontSizeSp by viewModel.fontSizeSp.collectAsState()
    val isDarkMode by viewModel.isDarkMode.collectAsState()
    val selectedNarration by viewModel.selectedNarration.collectAsState()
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
                                viewModel.openSurah(
                                    surah = selectedSurah,
                                    page = currentPage
                                )
                            }
                        )
                    }

                    ScreenDestination.PLANS -> {
                        PlansListScreen(
                            plans = allPlans,
                            onNavigate = { viewModel.navigateTo(it) },
                            onContinuePlan = { plan ->
                                viewModel.openSurah(
                                    surah = selectedSurah,
                                    page = plan.currentPage
                                )
                            }
                        )
                    }

                    ScreenDestination.STATS -> {
                        StatisticsScreen(
                            stats = userStats,
                            readings = monthlyReadings,
                            onNavigate = { viewModel.navigateTo(it) }
                        )
                    }

                    ScreenDestination.SETTINGS -> {
                        SettingsScreen(
                            isDarkMode = isDarkMode,
                            fontSizeSp = fontSizeSp,
                            selectedNarration = selectedNarration,
                            currentReciter = reciterName,
                            onDarkModeToggle = { viewModel.toggleDarkMode(it) },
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
                            audioPlayer = viewModel.audioPlayerService,
                            fontSizeSp = fontSizeSp,
                            onBack = { viewModel.navigateTo(ScreenDestination.HOME) },
                            onReadingModeChange = { viewModel.setReadingMode(it) },
                            onNextPage = { viewModel.nextPage() },
                            onPreviousPage = { viewModel.previousPage() },
                            onFinishWird = { viewModel.onFinishWirdClicked() },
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
                            onSurahClick = { surah, page ->
                                viewModel.openSurah(surah, page)
                            },
                            onBack = { viewModel.navigateTo(ScreenDestination.HOME) }
                        )
                    }
                }
            }

            // Completion Celebration Dialog
            if (showCompletionDialog) {
                CompletionDialog(
                    streakCount = userStats?.currentStreak ?: 8,
                    pagesReadCount = 12,
                    onDismiss = {
                        viewModel.dismissCompletionDialog()
                        viewModel.navigateTo(ScreenDestination.HOME)
                    }
                )
            }
        }
    }
}
