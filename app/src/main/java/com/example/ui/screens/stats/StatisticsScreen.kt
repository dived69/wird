package com.example.ui.screens.stats

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.DailyReadingEntity
import com.example.data.local.PlanEntity
import com.example.data.local.UserStatsEntity
import com.example.data.model.Badge
import com.example.data.model.PredefinedBadges
import com.example.ui.components.ActivityCalendar
import com.example.ui.components.BadgeUnlockedDialog
import com.example.ui.components.BadgesShowcaseSection
import com.example.ui.components.KhatmahHistorySection
import com.example.ui.components.KhatmahProgressChart
import com.example.ui.components.PlanCommitmentOverview
import com.example.ui.components.ReadingBarChart
import com.example.ui.viewmodel.ScreenDestination

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(
    stats: UserStatsEntity?,
    activePlan: PlanEntity?,
    readings: List<DailyReadingEntity>,
    currentPage: Int,
    onNavigate: (ScreenDestination) -> Unit,
    onOpenJuzReading: (pageNumber: Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedBadgeForDetails by remember { mutableStateOf<Badge?>(null) }
    val currentStreak = stats?.currentStreak ?: 7
    val longestStreak = stats?.longestStreak ?: 45
    val totalPages = stats?.totalPagesRead ?: 1240
    val totalWirds = stats?.totalWirdsFinished ?: 158
    val khatmahs = stats?.khatmahsFinished ?: 3
    val completedSurahs = stats?.completedSurahsCount ?: 3
    val targetPages = activePlan?.pagesPerDay ?: 20

    val allBadges = remember(stats) {
        PredefinedBadges.getAllBadges(
            currentStreak = currentStreak,
            longestStreak = longestStreak,
            totalPagesRead = totalPages,
            totalWirdsFinished = totalWirds,
            khatmahsFinished = khatmahs,
            surahsFinishedCount = completedSurahs
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top App Bar
        TopAppBar(
            title = {
                Text(
                    text = "الإحصائيات والأوسمة",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier.testTag("stats_screen_title")
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = { onNavigate(ScreenDestination.SURAH_INDEX) },
                    modifier = Modifier.testTag("stats_menu_book_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                        contentDescription = "المصحف",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(28.dp)
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        // Segmented Tabs Header including Historical Khatmahs
        val tabs = listOf("تقدم الختمة", "سجل الختمات 📜", "مؤشرات الالتزام", "الأوسمة والجوائز", "سجل النشاط")
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.primary,
            edgePadding = 16.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 13.sp
                            )
                        )
                    },
                    modifier = Modifier.testTag("stats_tab_$index")
                )
            }
        }

        // Main Content Area
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Quick 4-Grid Key Metrics Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MetricMiniCard(
                    title = "أيام التتابع",
                    value = "$currentStreak",
                    unit = "يوم متواصل",
                    icon = Icons.Filled.LocalFireDepartment,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )

                MetricMiniCard(
                    title = "نسبة الالتزام",
                    value = "${stats?.commitmentRate ?: 92}%",
                    unit = "من الخطة",
                    icon = Icons.Filled.ShowChart,
                    color = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.weight(1f)
                )

                MetricMiniCard(
                    title = "ختمات مكتملة",
                    value = "$khatmahs",
                    unit = "ختمة تامة",
                    icon = Icons.Filled.Star,
                    color = com.example.ui.theme.QuranGold,
                    modifier = Modifier.weight(1f)
                )

                MetricMiniCard(
                    title = "أوسمة مكتسبة",
                    value = "${allBadges.count { it.isUnlocked }}",
                    unit = "من ${allBadges.size}",
                    icon = Icons.Filled.EmojiEvents,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.weight(1f)
                )
            }

            AnimatedContent(
                targetState = selectedTab,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "stats_tab_content"
            ) { tabIndex ->
                when (tabIndex) {
                    0 -> {
                        // TAB 1: Khatmah Progress & 30 Ajza' Matrix
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            KhatmahProgressChart(
                                currentPage = currentPage,
                                activePlan = activePlan,
                                onOpenJuzReading = onOpenJuzReading
                            )
                        }
                    }
                    1 -> {
                        // TAB 2: Historical Khatmah Log with completion dates and New Khatmah trigger
                        KhatmahHistorySection(
                            khatmahsCount = khatmahs,
                            onStartNewKhatmah = { onNavigate(ScreenDestination.CREATE_PLAN) }
                        )
                    }
                    2 -> {
                        // TAB 3: Plan Commitment & Daily Reading Bar Chart
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            PlanCommitmentOverview(
                                stats = stats,
                                activePlan = activePlan
                            )

                            ReadingBarChart(
                                readings = readings,
                                targetPagesPerDay = targetPages
                            )
                        }
                    }
                    3 -> {
                        // TAB 4: Badges & Gamified Rewards
                        BadgesShowcaseSection(
                            badges = allBadges,
                            onBadgeClick = { selectedBadgeForDetails = it }
                        )
                    }
                    4 -> {
                        // TAB 5: Monthly Activity Heatmap & Lifetime Milestones
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            ActivityCalendar(
                                readings = readings,
                                monthName = "سبتمبر",
                                modifier = Modifier.testTag("activity_calendar")
                            )

                            // Lifetime Milestones Card
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                ),
                                border = androidx.compose.foundation.BorderStroke(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                                )
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp)
                                ) {
                                    Text(
                                        text = "إجمالي الإنجازات المباركة",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        ),
                                        modifier = Modifier.padding(bottom = 12.dp)
                                    )

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceAround
                                    ) {
                                        StatItem(
                                            title = "الصفحات",
                                            value = "$totalPages",
                                            icon = Icons.Filled.AutoStories
                                        )
                                        StatItem(
                                            title = "الأوراد",
                                            value = "$totalWirds",
                                            icon = Icons.Filled.CheckCircle
                                        )
                                        StatItem(
                                            title = "الختمات",
                                            value = "$khatmahs",
                                            icon = Icons.Filled.Star
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // Badge Detail Dialog
        selectedBadgeForDetails?.let { badge ->
            BadgeUnlockedDialog(
                badge = badge,
                onDismiss = { selectedBadgeForDetails = null }
            )
        }
    }
}

@Composable
fun MetricMiniCard(
    title: String,
    value: String,
    unit: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.testTag("metric_${title.take(6)}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(20.dp)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                ),
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 9.5.sp,
                    lineHeight = 12.sp
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun StatItem(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
