package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.PlanEntity
import com.example.data.model.JuzInfo
import com.example.data.model.QuranData
import com.example.ui.theme.QuranGold

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KhatmahProgressChart(
    currentPage: Int,
    activePlan: PlanEntity?,
    onOpenJuzReading: (pageNumber: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val totalQuranPages = 604
    val clampedPage = currentPage.coerceIn(1, totalQuranPages)
    val progressPercent = ((clampedPage.toFloat() / totalQuranPages.toFloat()) * 100).toInt()
    val pagesRemaining = totalQuranPages - clampedPage

    // Determine current Juz based on page
    val currentJuz = QuranData.juzList.lastOrNull { it.startPage <= clampedPage } ?: QuranData.juzList.first()

    // Interactive Juz selection dialog or detail sheet
    var selectedJuzDetail by remember { mutableStateOf<JuzInfo?>(null) }

    val animatedProgress by animateFloatAsState(
        targetValue = clampedPage.toFloat() / totalQuranPages.toFloat(),
        animationSpec = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
        label = "khatmah_progress"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("khatmah_progress_chart"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Main Khatmah Visual Progress Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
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
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Stars,
                            contentDescription = null,
                            tint = QuranGold,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "تقدم الختمة المباركة",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                    ) {
                        Text(
                            text = "$progressPercent% منجز",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Detailed Progress Bar with Milestones
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(28.dp)
                ) {
                    val primaryColor = MaterialTheme.colorScheme.primary
                    val trackColor = MaterialTheme.colorScheme.surfaceVariant
                    val milestoneColor = QuranGold

                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp)
                            .align(Alignment.Center)
                    ) {
                        val barHeight = size.height
                        val cornerRadius = androidx.compose.ui.geometry.CornerRadius(barHeight / 2, barHeight / 2)

                        // Background track
                        drawRoundRect(
                            color = trackColor,
                            topLeft = Offset.Zero,
                            size = Size(size.width, barHeight),
                            cornerRadius = cornerRadius
                        )

                        // Filled progress
                        val fillWidth = (size.width * animatedProgress).coerceAtLeast(barHeight)
                        drawRoundRect(
                            color = primaryColor,
                            topLeft = Offset.Zero,
                            size = Size(fillWidth, barHeight),
                            cornerRadius = cornerRadius
                        )

                        // Milestone markers: 1/4 (page 151), 1/2 (page 302), 3/4 (page 453)
                        val quarterOffset = size.width * (151f / 604f)
                        val halfOffset = size.width * (302f / 604f)
                        val threeQuarterOffset = size.width * (453f / 604f)

                        drawCircle(
                            color = if (clampedPage >= 151) milestoneColor else trackColor.copy(alpha = 0.8f),
                            radius = 4.dp.toPx(),
                            center = Offset(quarterOffset, barHeight / 2)
                        )
                        drawCircle(
                            color = if (clampedPage >= 302) milestoneColor else trackColor.copy(alpha = 0.8f),
                            radius = 5.dp.toPx(),
                            center = Offset(halfOffset, barHeight / 2)
                        )
                        drawCircle(
                            color = if (clampedPage >= 453) milestoneColor else trackColor.copy(alpha = 0.8f),
                            radius = 4.dp.toPx(),
                            center = Offset(threeQuarterOffset, barHeight / 2)
                        )
                    }
                }

                // Milestones labels
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "البداية",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "الربع (ص 151)",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = if (clampedPage >= 151) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "النصف (ص 302)",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = if (clampedPage >= 302) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "الختم (ص 604)",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = if (clampedPage >= 604) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Stats breakdown cards in 3 columns
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    KhatmahStatPill(
                        title = "صفحات مقروءة",
                        value = "$clampedPage",
                        subtitle = "من 604 صفحة",
                        modifier = Modifier.weight(1f)
                    )
                    KhatmahStatPill(
                        title = "صفحات متبقية",
                        value = "$pagesRemaining",
                        subtitle = "صفحة للختم",
                        modifier = Modifier.weight(1f)
                    )
                    KhatmahStatPill(
                        title = "الجزء الحالي",
                        value = "الجزء ${currentJuz.juzNumber}",
                        subtitle = currentJuz.startSurahName,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // 2. 30 Ajza' Holy Quran Matrix (مصفوفة الأجزاء الثلاثين)
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "خريطة الأجزاء (30 جزءاً)",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Text(
                            text = "انقر على أي جزء لمعرفة تفاصيله وتلاوته",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Legend
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary)
                        )
                        Text(
                            text = "منجز",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(QuranGold)
                        )
                        Text(
                            text = "حالي",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 30 Ajza' Grid (6 columns x 5 rows)
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    maxItemsInEachRow = 6
                ) {
                    QuranData.juzList.forEach { juz ->
                        val nextJuz = QuranData.juzList.getOrNull(juz.juzNumber)
                        val endPage = nextJuz?.startPage?.minus(1) ?: 604

                        val isCompleted = clampedPage >= endPage
                        val isCurrent = clampedPage in juz.startPage..endPage
                        val isSelected = selectedJuzDetail?.juzNumber == juz.juzNumber

                        val backgroundColor by animateColorAsState(
                            targetValue = when {
                                isSelected -> MaterialTheme.colorScheme.primaryContainer
                                isCompleted -> MaterialTheme.colorScheme.primary.copy(alpha = 0.9f)
                                isCurrent -> QuranGold.copy(alpha = 0.25f)
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                            },
                            label = "juz_bg"
                        )

                        val textColor = when {
                            isSelected -> MaterialTheme.colorScheme.onPrimaryContainer
                            isCompleted -> MaterialTheme.colorScheme.onPrimary
                            isCurrent -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(backgroundColor)
                                .then(
                                    if (isCurrent) Modifier.border(
                                        width = 1.5.dp,
                                        color = QuranGold,
                                        shape = RoundedCornerShape(8.dp)
                                    ) else if (isSelected) Modifier.border(
                                        width = 1.5.dp,
                                        color = MaterialTheme.colorScheme.primary,
                                        shape = RoundedCornerShape(8.dp)
                                    ) else Modifier
                                )
                                .clickable { selectedJuzDetail = juz }
                                .padding(2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    if (isCompleted) {
                                        Icon(
                                            imageVector = Icons.Filled.Check,
                                            contentDescription = null,
                                            tint = textColor,
                                            modifier = Modifier.size(11.dp)
                                        )
                                        Spacer(modifier = Modifier.width(2.dp))
                                    }
                                    Text(
                                        text = "${juz.juzNumber}",
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        ),
                                        color = textColor
                                    )
                                }
                                Text(
                                    text = "ص ${juz.startPage}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 9.sp
                                    ),
                                    color = textColor.copy(alpha = 0.85f)
                                )
                            }
                        }
                    }
                }

                // Selected Juz Details Preview Card
                selectedJuzDetail?.let { juz ->
                    val nextJuz = QuranData.juzList.getOrNull(juz.juzNumber)
                    val endPage = nextJuz?.startPage?.minus(1) ?: 604
                    val juzPagesCount = endPage - juz.startPage + 1
                    val pagesReadInThisJuz = (clampedPage - juz.startPage + 1).coerceIn(0, juzPagesCount)
                    val juzPercent = ((pagesReadInThisJuz.toFloat() / juzPagesCount.toFloat()) * 100).toInt()

                    Spacer(modifier = Modifier.height(12.dp))

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f),
                        border = androidx.compose.foundation.BorderStroke(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${juz.nameArabic} (الصفحات ${juz.startPage} - $endPage)",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                )
                                Text(
                                    text = "يبدأ بسورة ${juz.startSurahName} • الإنجاز: $juzPercent%",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Button(
                                onClick = { onOpenJuzReading(juz.startPage) },
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                ),
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                                    horizontal = 12.dp,
                                    vertical = 6.dp
                                )
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "قراءة",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 3. Khatmah Plan Estimation & Pace
        if (activePlan != null) {
            val pagesPerDay = activePlan.pagesPerDay.coerceAtLeast(1)
            val estimatedDaysLeft = if (pagesRemaining > 0) (pagesRemaining + pagesPerDay - 1) / pagesPerDay else 0

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                ),
                border = androidx.compose.foundation.BorderStroke(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "توقعات إتمام الختمة",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "وفق خطة (${activePlan.name}) بمعدل $pagesPerDay صفحة يومياً",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "باقي $estimatedDaysLeft يوماً",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                        Text(
                            text = "لإتمام الختمة بإذن الله",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun KhatmahStatPill(
    title: String,
    value: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                ),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
