package com.example.data.model

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

enum class QuranFontType(
    val titleArabic: String,
    val subtitle: String,
    val fontFamily: FontFamily,
    val fontWeight: FontWeight,
    val letterSpacingSp: Float,
    val sampleText: String
) {
    UTHMANIC_HAFS(
        titleArabic = "الرسم العثماني المصحفي",
        subtitle = "الخط العثماني الكلاسيكي المعتمد في مجمع الملك فهد",
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Normal,
        letterSpacingSp = 0.5f,
        sampleText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ"
    ),
    NASKH_TRADITIONAL(
        titleArabic = "خط النسخ العربي الأصيل",
        subtitle = "خط واضح وفسيح مريح جداً للقراءة المطولة",
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        letterSpacingSp = 0.2f,
        sampleText = "اهدِنَا الصِّرَاطَ الْمُسْتَقِيمَ"
    ),
    INDOPAK_NASTALIQ(
        titleArabic = "خط المصحف الباكستاني / القراء",
        subtitle = "حروف بارزة وتشكيل عريض للقراءات والضبط",
        fontFamily = FontFamily.Cursive,
        fontWeight = FontWeight.SemiBold,
        letterSpacingSp = 0.8f,
        sampleText = "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ"
    ),
    CLEAN_MODERN(
        titleArabic = "الخط العربي الحديث المبسط",
        subtitle = "مظهر عصري انسيابي عالي الدقة للشاشات",
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        letterSpacingSp = 0f,
        sampleText = "ذَٰلِكَ الْكِتَابُ لَا رَيْبَ ۛ فِيهِ"
    );

    companion object {
        fun fromString(value: String): QuranFontType {
            return entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: UTHMANIC_HAFS
        }
    }
}
