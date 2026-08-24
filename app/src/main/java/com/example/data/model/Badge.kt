package com.example.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class Badge(
    val id: String,
    val titleArabic: String,
    val subtitleArabic: String,
    val descriptionArabic: String,
    val iconEmoji: String,
    val iconVector: ImageVector,
    val badgeColor: Color,
    val isUnlocked: Boolean = false,
    val progressCurrent: Int = 0,
    val progressTarget: Int = 1,
    val unlockedDate: String? = null,
    val category: BadgeCategory = BadgeCategory.STREAK
)

enum class BadgeCategory(val titleArabic: String) {
    STREAK("الاستمرارية والتتابع"),
    COMPLETION("الختمات والسور"),
    READING("صفحات التلاوة"),
    SPECIAL("محطات مباركة")
}

object PredefinedBadges {
    fun getAllBadges(
        currentStreak: Int,
        longestStreak: Int,
        totalPagesRead: Int,
        totalWirdsFinished: Int,
        khatmahsFinished: Int,
        surahsFinishedCount: Int = 3
    ): List<Badge> {
        val streak7Unlocked = longestStreak >= 7 || currentStreak >= 7
        val streak30Unlocked = longestStreak >= 30 || currentStreak >= 30
        val surahCompletedUnlocked = surahsFinishedCount >= 1
        val firstWirdUnlocked = totalWirdsFinished >= 1
        val quarterQuranUnlocked = totalPagesRead >= 150
        val halfQuranUnlocked = totalPagesRead >= 300
        val khatmahUnlocked = khatmahsFinished >= 1

        return listOf(
            Badge(
                id = "streak_7",
                titleArabic = "أسبوع الاستمرارية",
                subtitleArabic = "7 أيام متتالية من الورد",
                descriptionArabic = "حافظت على قراءة الورد اليومي لمدة 7 أيام متتالية دون انقطاع. هنيئاً لك هذا الثبات المبارك!",
                iconEmoji = "🔥",
                iconVector = Icons.Filled.LocalFireDepartment,
                badgeColor = Color(0xFFE57A18),
                isUnlocked = streak7Unlocked,
                progressCurrent = currentStreak.coerceAtMost(7),
                progressTarget = 7,
                unlockedDate = if (streak7Unlocked) "تم الإنجاز" else null,
                category = BadgeCategory.STREAK
            ),
            Badge(
                id = "surah_completed",
                titleArabic = "ختم السورة الكريمة",
                subtitleArabic = "إتمام تلاوة سورة كاملة",
                descriptionArabic = "أتممت قراءة وتدبر سورة كريمة كاملة بنجاح، وكتبت لك حسنات كل حرف فيها بإذن الله.",
                iconEmoji = "📜",
                iconVector = Icons.Filled.AutoStories,
                badgeColor = Color(0xFF008955),
                isUnlocked = surahCompletedUnlocked,
                progressCurrent = surahsFinishedCount.coerceAtMost(1),
                progressTarget = 1,
                unlockedDate = if (surahCompletedUnlocked) "تم الإنجاز" else null,
                category = BadgeCategory.COMPLETION
            ),
            Badge(
                id = "first_wird",
                titleArabic = "بداية مباركة",
                subtitleArabic = "إتمام أول ورد يومي",
                descriptionArabic = "خطوت أولى خطواتك في رحلة القرآن العظيم بإتمام وردك اليومي الأول.",
                iconEmoji = "🌱",
                iconVector = Icons.Filled.CheckCircle,
                badgeColor = Color(0xFF2E7D32),
                isUnlocked = firstWirdUnlocked,
                progressCurrent = totalWirdsFinished.coerceAtMost(1),
                progressTarget = 1,
                unlockedDate = if (firstWirdUnlocked) "تم الإنجاز" else null,
                category = BadgeCategory.SPECIAL
            ),
            Badge(
                id = "streak_30",
                titleArabic = "همة الشهر الفضيل",
                subtitleArabic = "30 يوماً من التتابع",
                descriptionArabic = "واظبت على تلاوة كتاب الله لمدة 30 يوماً متواصلة، محققاً عادة إيمانية راسخة.",
                iconEmoji = "👑",
                iconVector = Icons.Filled.EmojiEvents,
                badgeColor = Color(0xFFC59B27),
                isUnlocked = streak30Unlocked,
                progressCurrent = currentStreak.coerceAtMost(30),
                progressTarget = 30,
                unlockedDate = if (streak30Unlocked) "تم الإنجاز" else null,
                category = BadgeCategory.STREAK
            ),
            Badge(
                id = "pages_150",
                titleArabic = "ربع القرآن العظيم",
                subtitleArabic = "قراءة أكثر من 150 صفحة",
                descriptionArabic = "بلغت ربع المصحف الشريف بتلاوة وتدبر أكثر من 150 صفحة من الذكر الحكيم.",
                iconEmoji = "💎",
                iconVector = Icons.Filled.Diamond,
                badgeColor = Color(0xFF0288D1),
                isUnlocked = quarterQuranUnlocked,
                progressCurrent = totalPagesRead.coerceAtMost(150),
                progressTarget = 150,
                unlockedDate = if (quarterQuranUnlocked) "تم الإنجاز" else null,
                category = BadgeCategory.READING
            ),
            Badge(
                id = "pages_300",
                titleArabic = "نصف القرآن المبارك",
                subtitleArabic = "قراءة أكثر من 300 صفحة",
                descriptionArabic = "بلغت نصف كتاب الله متجاوزاً 300 صفحة من نور القرآن الكريم.",
                iconEmoji = "⭐",
                iconVector = Icons.Filled.Star,
                badgeColor = Color(0xFF7B1FA2),
                isUnlocked = halfQuranUnlocked,
                progressCurrent = totalPagesRead.coerceAtMost(300),
                progressTarget = 300,
                unlockedDate = if (halfQuranUnlocked) "تم الإنجاز" else null,
                category = BadgeCategory.READING
            ),
            Badge(
                id = "khatmah_completed",
                titleArabic = "تاج الختام المبارك",
                subtitleArabic = "ختم القرآن الكريم كاملاً",
                descriptionArabic = "هنيئاً لك إتمام الختمة المباركة لكتاب الله عز وجل، جعلها الله شفيعة ونوراً لك في الدنيا والآخرة.",
                iconEmoji = "🕋",
                iconVector = Icons.Filled.Mosque,
                badgeColor = Color(0xFFD4AF37),
                isUnlocked = khatmahUnlocked,
                progressCurrent = khatmahsFinished.coerceAtMost(1),
                progressTarget = 1,
                unlockedDate = if (khatmahUnlocked) "تم الإنجاز" else null,
                category = BadgeCategory.COMPLETION
            )
        )
    }
}
