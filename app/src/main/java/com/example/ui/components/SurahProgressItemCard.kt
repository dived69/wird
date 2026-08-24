package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.SurahProgress
import com.example.data.model.SurahProgressStatus
import com.example.ui.theme.QuranGold

@Composable
fun SurahProgressItemCard(
    surahProgress: SurahProgress,
    onReadSurah: (surah: com.example.data.model.Surah, page: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val surah = surahProgress.surah
    val animatedProgress by animateFloatAsState(
        targetValue = surahProgress.progressFloat,
        label = "surah_progress_animation"
    )

    val (statusColor, statusBgColor, statusIcon) = when (surahProgress.status) {
        SurahProgressStatus.COMPLETED -> Triple(
            Color(0xFF2E7D32),
            Color(0xFFE8F5E9),
            Icons.Default.CheckCircle
        )
        SurahProgressStatus.IN_PROGRESS -> Triple(
            QuranGold,
            QuranGold.copy(alpha = 0.15f),
            Icons.Default.AutoStories
        )
        SurahProgressStatus.NOT_STARTED -> Triple(
            MaterialTheme.colorScheme.onSurfaceVariant,
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
            Icons.Default.HourglassEmpty
        )
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onReadSurah(surah, surah.startPage) }
            .testTag("surah_progress_card_${surah.number}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(
            width = if (surahProgress.status == SurahProgressStatus.IN_PROGRESS) 1.5.dp else 1.dp,
            color = if (surahProgress.status == SurahProgressStatus.IN_PROGRESS)
                QuranGold.copy(alpha = 0.6f)
            else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
        ),
        elevation = CardDefaults.cardElevation(if (surahProgress.status == SurahProgressStatus.IN_PROGRESS) 3.dp else 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header Row: Surah Number badge + Names + Status Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Islamic Number Badge
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(
                                if (surahProgress.status == SurahProgressStatus.COMPLETED)
                                    statusBgColor
                                else MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                            )
                            .border(
                                width = 1.dp,
                                color = if (surahProgress.status == SurahProgressStatus.COMPLETED)
                                    statusColor.copy(alpha = 0.5f)
                                else MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${surah.number}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (surahProgress.status == SurahProgressStatus.COMPLETED) statusColor else MaterialTheme.colorScheme.primary
                            )
                        )
                    }

                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "سورة ${surah.nameArabic}",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 17.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "(${surah.revelationType.arabicName})",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Text(
                            text = "${surah.nameEnglish} • ${surah.numberOfAyahs} آية • ص ${surah.startPage}${if (surahProgress.endPage > surah.startPage) " إلى ${surahProgress.endPage}" else ""}",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Status Badge Pill
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = statusBgColor,
                    border = androidx.compose.foundation.BorderStroke(1.dp, statusColor.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = statusIcon,
                            contentDescription = null,
                            tint = statusColor,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = when (surahProgress.status) {
                                SurahProgressStatus.COMPLETED -> "مكتملة 100%"
                                SurahProgressStatus.IN_PROGRESS -> "${surahProgress.progressPercent}%"
                                SurahProgressStatus.NOT_STARTED -> "لم تبدأ"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            ),
                            color = statusColor
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Progress Bar Section
            Column(modifier = Modifier.fillMaxWidth()) {
                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = when (surahProgress.status) {
                        SurahProgressStatus.COMPLETED -> Color(0xFF2E7D32)
                        SurahProgressStatus.IN_PROGRESS -> QuranGold
                        SurahProgressStatus.NOT_STARTED -> MaterialTheme.colorScheme.outlineVariant
                    },
                    trackColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    strokeCap = StrokeCap.Round
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when (surahProgress.status) {
                            SurahProgressStatus.COMPLETED -> "أتممت قراءة سورة ${surah.nameArabic} بالكامل (${surahProgress.totalPages} صفحة)"
                            SurahProgressStatus.IN_PROGRESS -> "تمت قراءة ${surahProgress.pagesRead} من ${surahProgress.totalPages} صفحة"
                            SurahProgressStatus.NOT_STARTED -> "المجموع: ${surahProgress.totalPages} صفحة (${surah.numberOfAyahs} آية)"
                        },
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    // Quick Jump / Read button
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onReadSurah(surah, surah.startPage) }
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = when (surahProgress.status) {
                                SurahProgressStatus.COMPLETED -> "إعادة التلاوة"
                                SurahProgressStatus.IN_PROGRESS -> "متابعة القراءة"
                                SurahProgressStatus.NOT_STARTED -> "بدء القراءة"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                        Icon(
                            imageVector = Icons.Default.ChevronLeft,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
