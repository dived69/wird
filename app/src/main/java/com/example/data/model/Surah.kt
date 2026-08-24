package com.example.data.model

data class Surah(
    val number: Int,
    val nameArabic: String,
    val nameEnglish: String,
    val englishTranslation: String,
    val numberOfAyahs: Int,
    val revelationType: RevelationType,
    val startPage: Int,
    val startJuz: Int
)

enum class RevelationType(val arabicName: String) {
    MECCAN("مكية"),
    MEDINAN("مدنية")
}

data class JuzInfo(
    val juzNumber: Int,
    val nameArabic: String,
    val startSurahName: String,
    val startSurahNumber: Int,
    val startAyah: Int,
    val startPage: Int
)

data class Ayah(
    val surahNumber: Int,
    val ayahNumber: Int,
    val textUthmanic: String,
    val pageNumber: Int,
    val juzNumber: Int,
    val tafseer: String = "",
    val translationEn: String = "",
    val audioUrl: String = ""
)
