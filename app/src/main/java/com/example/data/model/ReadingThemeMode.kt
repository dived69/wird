package com.example.data.model

import androidx.compose.ui.graphics.Color

enum class ReadingThemeMode(
    val titleArabic: String,
    val iconEmoji: String,
    val description: String
) {
    LIGHT(
        titleArabic = "فاتح ناصع",
        iconEmoji = "☀️",
        description = "مظهر فاتح ناصع وواضح للقراءة النهارية"
    ),
    PAPER(
        titleArabic = "ورقي مريح للعين",
        iconEmoji = "📜",
        description = "مظهر ورقي دافئ مريح للبصر ومقلل لإجهاد العين"
    ),
    NIGHT(
        titleArabic = "ليلي داكن",
        iconEmoji = "🌙",
        description = "مظهر هادئ داكن مخصص للقراءة الليلية والسكينة"
    );

    companion object {
        fun fromString(value: String): ReadingThemeMode {
            return entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: PAPER
        }
    }
}

/**
 * Color palettes specific to Quran Reading screen
 */
data class QuranReaderPalette(
    val background: Color,
    val containerSurface: Color,
    val border: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val bismillahColor: Color,
    val ayaMarkerColor: Color,
    val verseNumberColor: Color,
    val highlightColor: Color,
    val headerSurface: Color
)

object QuranReaderThemePalettes {
    val Light = QuranReaderPalette(
        background = Color(0xFFFBF9F4),
        containerSurface = Color(0xFFFFFFFF),
        border = Color(0xFFE6E3DC),
        primaryText = Color(0xFF1B1C19),
        secondaryText = Color(0xFF5E6560),
        bismillahColor = Color(0xFF006A43),
        ayaMarkerColor = Color(0xFFC59B27),
        verseNumberColor = Color(0xFF9E7714),
        highlightColor = Color(0xFFE8F5E9),
        headerSurface = Color(0xFFF0EEE9)
    )

    val Paper = QuranReaderPalette(
        background = Color(0xFFF6F1E3),
        containerSurface = Color(0xFFFAF6EB),
        border = Color(0xFFE2D6C0),
        primaryText = Color(0xFF2C2214),
        secondaryText = Color(0xFF6B583E),
        bismillahColor = Color(0xFF165D39),
        ayaMarkerColor = Color(0xFFB8861B),
        verseNumberColor = Color(0xFF8B640F),
        highlightColor = Color(0xFFEDE4CE),
        headerSurface = Color(0xFFEFE7D5)
    )

    val Night = QuranReaderPalette(
        background = Color(0xFF0D1411),
        containerSurface = Color(0xFF141E1A),
        border = Color(0xFF24362E),
        primaryText = Color(0xFFE8E5DC),
        secondaryText = Color(0xFFA1ABA4),
        bismillahColor = Color(0xFF4AC48B),
        ayaMarkerColor = Color(0xFFE0BB6E),
        verseNumberColor = Color(0xFFD4A648),
        highlightColor = Color(0xFF1E3328),
        headerSurface = Color(0xFF182420)
    )

    fun getPalette(mode: ReadingThemeMode): QuranReaderPalette = when (mode) {
        ReadingThemeMode.LIGHT -> Light
        ReadingThemeMode.PAPER -> Paper
        ReadingThemeMode.NIGHT -> Night
    }
}
