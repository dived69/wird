package com.example.data.model

data class KhatmahHistoryItem(
    val id: String,
    val title: String,
    val narration: String,
    val completionDateFormatted: String,
    val hijriDate: String,
    val durationDays: Int,
    val totalPagesRead: Int,
    val completedSurahsCount: Int = 114,
    val ratingNote: String,
    val badgeIconName: String = "khatmah_star"
)

object KhatmahHistoryProvider {
    fun getHistoricalKhatmahs(): List<KhatmahHistoryItem> {
        return listOf(
            KhatmahHistoryItem(
                id = "khatmah_1",
                title = "ختمة شهر رمضان المبارك ١٤٤٦هـ",
                narration = "رواية حفص عن عاصم",
                completionDateFormatted = "29 مارس 2025م",
                hijriDate = "29 رمضان 1446هـ",
                durationDays = 29,
                totalPagesRead = 604,
                completedSurahsCount = 114,
                ratingNote = "ختمة مباركة في ليالي الشهر الفضيل مع دعاء ختم القرآن"
            ),
            KhatmahHistoryItem(
                id = "khatmah_2",
                title = "ختمة عشر ذي الحجة والأضاحي",
                narration = "رواية حفص عن عاصم",
                completionDateFormatted = "18 يونيو 2025م",
                hijriDate = "10 ذو الحجة 1446هـ",
                durationDays = 20,
                totalPagesRead = 604,
                completedSurahsCount = 114,
                ratingNote = "إنجاز 30 صفحة يومياً في الأيام الفاضلة"
            ),
            KhatmahHistoryItem(
                id = "khatmah_3",
                title = "ختمة الإجازة الصيفية والتدبر",
                narration = "رواية ورش عن نافع",
                completionDateFormatted = "15 أغسطس 2025م",
                hijriDate = "20 صفر 1447هـ",
                durationDays = 40,
                totalPagesRead = 604,
                completedSurahsCount = 114,
                ratingNote = "قراءة متأنية مع مراجعة التفسير الميسر وأسباب النزول"
            )
        )
    }
}
