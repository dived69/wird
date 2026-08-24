package com.example.ui.screens.reading

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.FormatPaint
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Ayah
import com.example.data.model.QuranFontType
import com.example.data.model.QuranReaderThemePalettes
import com.example.data.model.ReadingThemeMode
import com.example.data.model.Surah
import com.example.service.AudioPlayerService
import com.example.ui.components.ReaderAppearanceBottomSheet
import com.example.ui.theme.QuranGold
import com.example.ui.viewmodel.ReadingMode
import com.example.ui.viewmodel.ReadingSessionType
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingScreen(
    surah: Surah,
    ayahs: List<Ayah>,
    currentPage: Int,
    readingMode: ReadingMode,
    readingThemeMode: ReadingThemeMode,
    quranFontType: QuranFontType = QuranFontType.UTHMANIC_HAFS,
    sessionType: ReadingSessionType,
    activePlanName: String?,
    audioPlayer: AudioPlayerService,
    fontSizeSp: Int,
    onBack: () -> Unit,
    onReadingModeChange: (ReadingMode) -> Unit,
    onReadingThemeChange: (ReadingThemeMode) -> Unit,
    onFontTypeChange: (QuranFontType) -> Unit = {},
    onFontSizeChange: (Int) -> Unit = {},
    onNextPage: () -> Unit,
    onPreviousPage: () -> Unit,
    onFinishWird: () -> Unit,
    onFinishFreeReading: () -> Unit,
    onSyncPositionWithPlan: () -> Unit,
    onFinishSurah: () -> Unit = {},
    onBookmarkToggle: (Ayah) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var selectedAyahForDetails by remember { mutableStateOf<Ayah?>(null) }
    var showThemeMenu by remember { mutableStateOf(false) }
    var showAppearanceSheet by remember { mutableStateOf(false) }

    val isPlaying by audioPlayer.isPlaying.collectAsState()
    val playingAyahNumber by audioPlayer.currentPlayingAyah.collectAsState()
    val clipboardManager = LocalClipboardManager.current
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val palette = QuranReaderThemePalettes.getPalette(readingThemeMode)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top App Bar
            TopAppBar(
                title = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = surah.nameArabic,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = palette.bismillahColor
                            ),
                            modifier = Modifier.testTag("reading_surah_title"),
                            textAlign = TextAlign.Center
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("reading_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "رجوع",
                            tint = palette.bismillahColor
                        )
                    }
                },
                actions = {
                    // Font & Appearance Customization Button (Trigger Bottom Sheet)
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = palette.headerSurface,
                        border = androidx.compose.foundation.BorderStroke(1.dp, palette.border),
                        modifier = Modifier
                            .clickable { showAppearanceSheet = true }
                            .testTag("reading_font_appearance_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.FormatSize,
                                contentDescription = "تخصيص الخط",
                                tint = palette.bismillahColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "${fontSizeSp}pt",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.primaryText
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Theme Switcher Button with Dropdown
                    Box {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = palette.headerSurface,
                            border = androidx.compose.foundation.BorderStroke(1.dp, palette.border),
                            modifier = Modifier
                                .clickable { showThemeMenu = true }
                                .testTag("reading_theme_toggle")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(text = readingThemeMode.iconEmoji, fontSize = 14.sp)
                                Text(
                                    text = readingThemeMode.titleArabic.substringBefore(" "),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = palette.primaryText
                                )
                            }
                        }

                        DropdownMenu(
                            expanded = showThemeMenu,
                            onDismissRequest = { showThemeMenu = false },
                            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
                        ) {
                            ReadingThemeMode.entries.forEach { mode ->
                                DropdownMenuItem(
                                    text = {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Text(text = mode.iconEmoji, fontSize = 16.sp)
                                            Column {
                                                Text(
                                                    text = mode.titleArabic,
                                                    style = MaterialTheme.typography.bodyMedium.copy(
                                                        fontWeight = if (mode == readingThemeMode) FontWeight.Bold else FontWeight.Normal
                                                    ),
                                                    color = if (mode == readingThemeMode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = mode.description,
                                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    },
                                    onClick = {
                                        onReadingThemeChange(mode)
                                        showThemeMenu = false
                                    },
                                    modifier = Modifier.testTag("theme_option_${mode.name}")
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Mode Switcher: "نص" / "مصحف"
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(palette.headerSurface)
                            .padding(2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Text Mode ("نص")
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(18.dp))
                                .background(
                                    if (readingMode == ReadingMode.TEXT) palette.bismillahColor
                                    else Color.Transparent
                                )
                                .clickable { onReadingModeChange(ReadingMode.TEXT) }
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                                .testTag("toggle_text_mode"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "نص",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (readingMode == ReadingMode.TEXT) Color.White
                                    else palette.secondaryText
                                )
                            )
                        }

                        // Mushaf Mode ("مصحف")
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(18.dp))
                                .background(
                                    if (readingMode == ReadingMode.MUSHAF) palette.bismillahColor
                                    else Color.Transparent
                                )
                                .clickable { onReadingModeChange(ReadingMode.MUSHAF) }
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                                .testTag("toggle_mushaf_mode"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "مصحف",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (readingMode == ReadingMode.MUSHAF) Color.White
                                    else palette.secondaryText
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = palette.background
                )
            )

            // Informative Context Banner: Plan Session vs Free Reading
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                color = if (sessionType == ReadingSessionType.PLAN_WIRD) palette.highlightColor
                else palette.headerSurface,
                border = androidx.compose.foundation.BorderStroke(1.dp, palette.border)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = if (sessionType == ReadingSessionType.PLAN_WIRD) palette.bismillahColor
                            else palette.secondaryText
                        ) {
                            Box(modifier = Modifier.size(8.dp))
                        }

                        Text(
                            text = if (sessionType == ReadingSessionType.PLAN_WIRD) {
                                "جلسة الورد اليومي • ${activePlanName ?: "خطة الختمة الرمضانية"}"
                            } else {
                                "تلاوة وقراءة حرة • تصفح السورة"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = palette.primaryText
                            )
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "الجزء ${surah.startJuz} • الحزب ${surah.startJuz * 2}",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = palette.secondaryText
                        )

                        // If free reading, provide button to sync position to plan
                        if (sessionType == ReadingSessionType.FREE_READING) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = palette.bismillahColor.copy(alpha = 0.15f),
                                modifier = Modifier
                                    .clickable {
                                        onSyncPositionWithPlan()
                                        coroutineScope.launch {
                                            snackbarHostState.showSnackbar("تمت مزامنة موقعك مع الخطة النشطة")
                                        }
                                    }
                                    .testTag("btn_sync_position_plan")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Sync,
                                        contentDescription = "مزامنة",
                                        tint = palette.bismillahColor,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Text(
                                        text = "تثبيت بالخطة",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = palette.bismillahColor
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Audio Player Bar if active
            AnimatedVisibility(
                visible = isPlaying || playingAyahNumber != null,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = palette.headerSurface,
                    border = androidx.compose.foundation.BorderStroke(1.dp, palette.ayaMarkerColor)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = {
                                    audioPlayer.togglePlayPause(surah.number, playingAyahNumber ?: 1)
                                },
                                modifier = Modifier.size(36.dp)
                            ) {
                                Icon(
                                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = "تشغيل/إيقاف",
                                    tint = palette.bismillahColor
                                )
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = "تلاوة بصوت: ${audioPlayer.reciterName.value} (الآية ${playingAyahNumber ?: 1})",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.primaryText
                            )
                        }

                        IconButton(
                            onClick = { audioPlayer.stop() },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Text(
                                text = "✕",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.bismillahColor
                            )
                        }
                    }
                }
            }

            // Main Quran Canvas
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Quran Container Card with Theme Background
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quran_text_container"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = palette.containerSurface
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        width = 1.dp,
                        color = palette.border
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
                                style = TextStyle(
                                    fontFamily = quranFontType.fontFamily,
                                    fontWeight = quranFontType.fontWeight,
                                    fontSize = (fontSizeSp + 2).sp,
                                    lineHeight = ((fontSizeSp + 2) * 1.9).sp,
                                    color = palette.bismillahColor,
                                    letterSpacing = quranFontType.letterSpacingSp.sp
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
                                            if (isCurrentlyPlaying) palette.highlightColor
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
                                                    color = palette.ayaMarkerColor,
                                                    fontSize = (fontSizeSp - 4).sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            ) {
                                                append(" ۝${ayah.ayahNumber} ")
                                            }
                                        },
                                        style = TextStyle(
                                            fontFamily = quranFontType.fontFamily,
                                            fontWeight = quranFontType.fontWeight,
                                            fontSize = fontSizeSp.sp,
                                            lineHeight = (fontSizeSp * 2.1).sp,
                                            color = palette.primaryText,
                                            letterSpacing = quranFontType.letterSpacingSp.sp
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
                                            color = palette.ayaMarkerColor,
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
                                style = TextStyle(
                                    fontFamily = quranFontType.fontFamily,
                                    fontWeight = quranFontType.fontWeight,
                                    fontSize = fontSizeSp.sp,
                                    lineHeight = (fontSizeSp * 2.2).sp,
                                    color = palette.primaryText,
                                    letterSpacing = quranFontType.letterSpacingSp.sp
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
                            tint = palette.bismillahColor
                        )
                    }

                    Text(
                        text = "الصفحة $currentPage",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                        color = palette.secondaryText,
                        modifier = Modifier.testTag("page_number_footer")
                    )

                    IconButton(
                        onClick = onNextPage,
                        modifier = Modifier.testTag("next_page_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChevronLeft,
                            contentDescription = "الصفحة التالية",
                            tint = palette.bismillahColor
                        )
                    }
                }
            }
        }

        // Fixed Bottom Floating Action Button: "إنهاء الورد" vs "إنهاء التلاوة" / "ختم السورة"
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            palette.background.copy(alpha = 0.95f),
                            palette.background
                        )
                    )
                )
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (sessionType == ReadingSessionType.PLAN_WIRD) {
                    // Plan Wird Completion CTA
                    Button(
                        onClick = onFinishWird,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("btn_complete_wird"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = palette.bismillahColor,
                            contentColor = Color.White
                        ),
                        elevation = ButtonDefaults.buttonElevation(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = "إتمام الورد وحفظ التقدم",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            )
                        }
                    }
                } else {
                    // Free Reading Session Complete
                    Button(
                        onClick = onFinishFreeReading,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("btn_finish_free_reading"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = palette.bismillahColor,
                            contentColor = Color.White
                        ),
                        elevation = ButtonDefaults.buttonElevation(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.DoneAll,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "حفظ ومتابعة",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }

                    // Surah Finish & Celebration trigger
                    Button(
                        onClick = {
                            onFinishSurah()
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("بارك الله فيك! تم ختم سورة ${surah.nameArabic} بنجاح 🎉")
                            }
                        },
                        modifier = Modifier
                            .height(52.dp)
                            .testTag("btn_finish_surah"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = QuranGold,
                            contentColor = Color(0xFF2C2214)
                        ),
                        elevation = ButtonDefaults.buttonElevation(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "ختم السورة",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 80.dp)
        )

        // Appearance Bottom Sheet
        if (showAppearanceSheet) {
            ReaderAppearanceBottomSheet(
                currentFontType = quranFontType,
                fontSizeSp = fontSizeSp,
                currentThemeMode = readingThemeMode,
                onFontTypeChange = onFontTypeChange,
                onFontSizeChange = onFontSizeChange,
                onThemeModeChange = onReadingThemeChange,
                onDismiss = { showAppearanceSheet = false }
            )
        }

        // Ayah Details & Tafseer Bottom Sheet
        selectedAyahForDetails?.let { ayah ->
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
                                    coroutineScope.launch {
                                        snackbarHostState.showSnackbar("تم نسخ الآية الكريمة")
                                    }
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
                                onClick = {
                                    onBookmarkToggle(ayah)
                                    coroutineScope.launch {
                                        snackbarHostState.showSnackbar("تم حفظ الآية في العلامات المرجعية")
                                    }
                                }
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

                    // Text with custom font
                    Text(
                        text = ayah.textUthmanic,
                        style = TextStyle(
                            fontFamily = quranFontType.fontFamily,
                            fontWeight = quranFontType.fontWeight,
                            fontSize = 24.sp,
                            lineHeight = 44.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            letterSpacing = quranFontType.letterSpacingSp.sp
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
