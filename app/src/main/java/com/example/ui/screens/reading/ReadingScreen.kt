package com.example.ui.screens.reading

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Ayah
import com.example.data.model.Surah
import com.example.service.AudioPlayerService
import com.example.ui.theme.QuranDisplayTextStyle
import com.example.ui.theme.QuranGold
import com.example.ui.viewmodel.ReadingMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingScreen(
    surah: Surah,
    ayahs: List<Ayah>,
    currentPage: Int,
    readingMode: ReadingMode,
    audioPlayer: AudioPlayerService,
    fontSizeSp: Int,
    onBack: () -> Unit,
    onReadingModeChange: (ReadingMode) -> Unit,
    onNextPage: () -> Unit,
    onPreviousPage: () -> Unit,
    onFinishWird: () -> Unit,
    onBookmarkToggle: (Ayah) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var selectedAyahForDetails by remember { mutableStateOf<Ayah?>(null) }
    val isPlaying by audioPlayer.isPlaying.collectAsState()
    val playingAyahNumber by audioPlayer.currentPlayingAyah.collectAsState()
    val clipboardManager = LocalClipboardManager.current
    var copiedAyahMessage by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top App Bar
            TopAppBar(
                title = {
                    Text(
                        text = surah.nameArabic,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("reading_surah_title"),
                        textAlign = TextAlign.Center
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("reading_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "رجوع",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                actions = {
                    // Mode Switcher: "نص" / "مصحف"
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
                            .padding(2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Text Mode ("نص")
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(18.dp))
                                .background(
                                    if (readingMode == ReadingMode.TEXT) MaterialTheme.colorScheme.primary
                                    else Color.Transparent
                                )
                                .clickable { onReadingModeChange(ReadingMode.TEXT) }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                                .testTag("toggle_text_mode"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "نص",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (readingMode == ReadingMode.TEXT) MaterialTheme.colorScheme.onPrimary
                                    else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }

                        // Mushaf Mode ("مصحف")
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(18.dp))
                                .background(
                                    if (readingMode == ReadingMode.MUSHAF) MaterialTheme.colorScheme.primary
                                    else Color.Transparent
                                )
                                .clickable { onReadingModeChange(ReadingMode.MUSHAF) }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                                .testTag("toggle_mushaf_mode"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "مصحف",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (readingMode == ReadingMode.MUSHAF) MaterialTheme.colorScheme.onPrimary
                                    else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )

            // Main Quran Canvas
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Quran Container Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quran_text_container"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    ),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Bismillah (Except At-Tawbah)
                        if (surah.number != 9) {
                            Text(
                                text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                style = QuranDisplayTextStyle.copy(
                                    fontSize = (fontSizeSp + 2).sp,
                                    fontWeight = FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.onSurface
                                ),
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .padding(vertical = 16.dp)
                                    .testTag("bismillah_text")
                            )
                        }

                        if (readingMode == ReadingMode.TEXT) {
                            // Render Ayahs in flow with verse end symbols
                            ayahs.forEach { ayah ->
                                val isCurrentlyPlaying = isPlaying && playingAyahNumber == ayah.ayahNumber
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(
                                            if (isCurrentlyPlaying) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
                                            else Color.Transparent
                                        )
                                        .clickable { selectedAyahForDetails = ayah }
                                        .padding(8.dp)
                                ) {
                                    Text(
                                        text = buildAnnotatedString {
                                            append(ayah.textUthmanic)
                                            append(" ")
                                            withStyle(
                                                SpanStyle(
                                                    color = QuranGold,
                                                    fontSize = (fontSizeSp - 4).sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            ) {
                                                append(" ۝${ayah.ayahNumber} ")
                                            }
                                        },
                                        style = QuranDisplayTextStyle.copy(
                                            fontSize = fontSizeSp.sp,
                                            lineHeight = (fontSizeSp * 2.1).sp,
                                            color = MaterialTheme.colorScheme.onSurface
                                        ),
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        } else {
                            // Mushaf Continuous Page View
                            val fullPageText = buildAnnotatedString {
                                ayahs.forEach { ayah ->
                                    append(ayah.textUthmanic)
                                    append(" ")
                                    withStyle(
                                        SpanStyle(
                                            color = QuranGold,
                                            fontSize = (fontSizeSp - 4).sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    ) {
                                        append(" ۝${ayah.ayahNumber} ")
                                    }
                                }
                            }

                            Text(
                                text = fullPageText,
                                style = QuranDisplayTextStyle.copy(
                                    fontSize = fontSizeSp.sp,
                                    lineHeight = (fontSizeSp * 2.2).sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                ),
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                            )
                        }
                    }
                }

                // Page Footer & Navigation
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp, bottom = 90.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onPreviousPage,
                        modifier = Modifier.testTag("prev_page_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = "الصفحة السابقة",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    Text(
                        text = "الصفحة $currentPage",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.testTag("page_number_footer")
                    )

                    IconButton(
                        onClick = onNextPage,
                        modifier = Modifier.testTag("next_page_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChevronLeft,
                            contentDescription = "الصفحة التالية",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        // Fixed Bottom Floating Action Button: "إنهاء الورد"
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(bottom = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = onFinishWird,
                modifier = Modifier
                    .shadow(
                        elevation = 10.dp,
                        shape = RoundedCornerShape(28.dp),
                        ambientColor = MaterialTheme.colorScheme.primary,
                        spotColor = MaterialTheme.colorScheme.primary
                    )
                    .height(52.dp)
                    .testTag("finish_wird_button"),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 32.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.DoneAll,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "إنهاء الورد",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }

        // Ayah Details & Tafseer Bottom Sheet
        if (selectedAyahForDetails != null) {
            val ayah = selectedAyahForDetails!!
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

            ModalBottomSheet(
                onDismissRequest = { selectedAyahForDetails = null },
                sheetState = sheetState,
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${surah.nameArabic} - الآية ${ayah.ayahNumber}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )

                        Row {
                            // Audio recitation button
                            IconButton(
                                onClick = {
                                    audioPlayer.togglePlayPause(ayah.surahNumber, ayah.ayahNumber)
                                }
                            ) {
                                Icon(
                                    imageVector = if (isPlaying && playingAyahNumber == ayah.ayahNumber) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = "استماع",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }

                            // Copy ayah button
                            IconButton(
                                onClick = {
                                    clipboardManager.setText(AnnotatedString("${ayah.textUthmanic} [${surah.nameArabic}: ${ayah.ayahNumber}]"))
                                    copiedAyahMessage = "تم نسخ الآية الكريمة"
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ContentCopy,
                                    contentDescription = "نسخ",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            // Bookmark button
                            IconButton(
                                onClick = { onBookmarkToggle(ayah) }
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.BookmarkBorder,
                                    contentDescription = "حفظ علامة",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Uthmanic Text
                    Text(
                        text = ayah.textUthmanic,
                        style = QuranDisplayTextStyle.copy(
                            fontSize = 24.sp,
                            lineHeight = 44.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                            .padding(16.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Tafseer section
                    Text(
                        text = "التفسير الميسر:",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )

                    Text(
                        text = ayah.tafseer.ifEmpty { "تفسير وبيان لمعاني الآية الكريمة وتدبر أسرارها." },
                        style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(top = 4.dp)
                    )

                    if (ayah.translationEn.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "English Translation:",
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.outline
                            )
                        )
                        Text(
                            text = ayah.translationEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}
