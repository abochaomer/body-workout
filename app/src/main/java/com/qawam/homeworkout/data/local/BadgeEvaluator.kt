package com.qawam.homeworkout.data.local

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

data class BadgeDefinition(
    val id: String,
    val titleAr: String,
    val descriptionAr: String
)

object BadgeEvaluator {

    val allDefinitions = listOf(
        BadgeDefinition("first_session", "بداية قوية", "أتممت أول جلسة تمرين في قوام"),
        BadgeDefinition("streak_3", "التزام ٣ أيام", "تدرّبت ٣ أيام متتالية بنشاط"),
        BadgeDefinition("streak_7", "أسبوع ذهبي", "حافظت على سلسلة ٧ أيام متتالية"),
        BadgeDefinition("sessions_5", "همّة عالية", "أكملت ٥ جلسات تدريبية"),
        BadgeDefinition("sessions_15", "إصرار مستمر", "أكملت ١٥ جلسة تدريبية"),
        BadgeDefinition("deload_smart", "تدريب ذكي", "وصلت إلى أسبوع التخفيف والاستشفاء"),
        BadgeDefinition("program_halfway", "منتصف الطريق", "تجاوزت الأسبوع الرابع من البرنامج"),
        BadgeDefinition("tracker_pro", "متابعة دقيقة", "سجّلت قياسًا شخصيًا لمتابعة تقدمك")
    )

    fun computeStreakDays(logs: List<WorkoutLogEntity>): Int {
        if (logs.isEmpty()) return 0
        val zone = ZoneId.systemDefault()
        val uniqueDays = logs.map {
            Instant.ofEpochMilli(it.timestampMillis).atZone(zone).toLocalDate()
        }.distinct().sortedDescending()

        val today = LocalDate.now(zone)
        var expected = when {
            uniqueDays.first() == today -> today
            uniqueDays.first() == today.minusDays(1) -> today.minusDays(1)
            else -> return 0
        }

        var streak = 0
        for (date in uniqueDays) {
            if (date == expected) {
                streak++
                expected = expected.minusDays(1)
            } else {
                break
            }
        }
        return streak
    }

    fun evaluateNewBadges(
        logs: List<WorkoutLogEntity>,
        measurementsCount: Int,
        currentWeek: Int,
        alreadyEarnedIds: Set<String>
    ): List<BadgeEntity> {
        val now = System.currentTimeMillis()
        val streak = computeStreakDays(logs)
        val total = logs.size

        val unlockedIds = buildList {
            if (total >= 1) add("first_session")
            if (streak >= 3) add("streak_3")
            if (streak >= 7) add("streak_7")
            if (total >= 5) add("sessions_5")
            if (total >= 15) add("sessions_15")
            if (currentWeek >= 4) add("deload_smart")
            if (currentWeek >= 5) add("program_halfway")
            if (measurementsCount >= 1) add("tracker_pro")
        }

        return unlockedIds
            .filter { it !in alreadyEarnedIds }
            .mapNotNull { id ->
                allDefinitions.find { it.id == id }?.let { def ->
                    BadgeEntity(
                        badgeId = def.id,
                        titleAr = def.titleAr,
                        descriptionAr = def.descriptionAr,
                        earnedAtMillis = now
                    )
                }
            }
    }
}
