package com.example.data.model

enum class SurahProgressStatus(val labelArabic: String) {
    COMPLETED("مكتملة"),
    IN_PROGRESS("قيد القراءة"),
    NOT_STARTED("لم تبدأ")
}

data class SurahProgress(
    val surah: Surah,
    val startPage: Int,
    val endPage: Int,
    val totalPages: Int,
    val pagesRead: Int,
    val progressFloat: Float, // 0.0 to 1.0
    val progressPercent: Int, // 0 to 100
    val status: SurahProgressStatus
)

object SurahProgressCalculator {

    fun calculateAllSurahsProgress(currentPage: Int): List<SurahProgress> {
        val surahs = QuranData.surahs
        return surahs.mapIndexed { index, surah ->
            val nextSurah = surahs.getOrNull(index + 1)
            val endPage = if (nextSurah != null) {
                if (nextSurah.startPage > surah.startPage) nextSurah.startPage - 1
                else surah.startPage
            } else {
                604
            }

            val totalPages = (endPage - surah.startPage + 1).coerceAtLeast(1)

            val (pagesRead, progressFloat, status) = when {
                currentPage > endPage -> {
                    Triple(totalPages, 1.0f, SurahProgressStatus.COMPLETED)
                }
                currentPage < surah.startPage -> {
                    Triple(0, 0.0f, SurahProgressStatus.NOT_STARTED)
                }
                else -> {
                    val read = (currentPage - surah.startPage + 1).coerceIn(1, totalPages)
                    val prog = (read.toFloat() / totalPages.toFloat()).coerceIn(0.05f, 0.99f)
                    Triple(read, prog, SurahProgressStatus.IN_PROGRESS)
                }
            }

            SurahProgress(
                surah = surah,
                startPage = surah.startPage,
                endPage = endPage,
                totalPages = totalPages,
                pagesRead = pagesRead,
                progressFloat = progressFloat,
                progressPercent = (progressFloat * 100).toInt(),
                status = status
            )
        }
    }
}
