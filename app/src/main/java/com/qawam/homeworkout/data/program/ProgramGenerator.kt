package com.qawam.homeworkout.data.program

import com.qawam.homeworkout.data.exercises.ExerciseRepository
import com.qawam.homeworkout.domain.model.Exercise
import com.qawam.homeworkout.domain.model.FitnessGoal
import com.qawam.homeworkout.domain.model.FitnessLevel
import com.qawam.homeworkout.domain.model.SessionDifficultyFeedback
import com.qawam.homeworkout.domain.model.UserProfile
import com.qawam.homeworkout.domain.model.WeekPlan
import com.qawam.homeworkout.domain.model.WorkoutDayPlan
import com.qawam.homeworkout.domain.model.WorkoutExercisePrescription
import kotlin.math.roundToInt

object ProgramGenerator {

    private val weekTitles = listOf(
        "الأسبوع ١: التأسيس وإتقان الأداء",
        "الأسبوع ٢: بناء الثبات والتنفس",
        "الأسبوع ٣: رفع التحمل التدريجي",
        "الأسبوع ٤: أسبوع التخفيف والاستشفاء",
        "الأسبوع ٥: تقوية المركز والأرداف",
        "الأسبوع ٦: تناغم القوة واللياقة",
        "الأسبوع ٧: ذروة التحدي المتزن",
        "الأسبوع ٨: أسبوع التخفيف وتثبيت الإنجاز"
    )

    private val weekFocuses = listOf(
        "تعلّم الوضعيات الصحيحة وتنشيط العضلات المستهدفة بلطف",
        "زيادة بسيطة ومتدرجة في التحكم العضلي",
        "تحسين التحمل العام مع الحفاظ على جودة الأداء",
        "تخفيف الحجم التدريبي بنسبة ٢٥٪ لتجديد النشاط ومنع الإجهاد",
        "تطوير قوة البطن العميقة وشد المؤخرة بتمارين متنوعة",
        "رفع كفاءة اللياقة القلبية وتماسك القوام",
        "أقوى أسبوع في البرنامج مع التزام تام بسلامة المفاصل",
        "استشفاء نشط وتثبيت ما اكتسبته من لياقة ومرونة"
    )

    private val activeRecoveryTips = listOf(
        "راحة نشطة: مشي هادئ ٢٠ دقيقة مع إطالة خفيفة للظهر والوركين.",
        "راحة نشطة: تمارين تنفس عميق وحركة لطيفة للمفاصل لمدة ١٥ دقيقة.",
        "راحة نشطة: شرب كمية كافية من الماء ونوم مريح مع إطالة الأرجل."
    )

    fun generateEightWeekProgram(profile: UserProfile): List<WeekPlan> {
        return (1..8).map { week ->
            val isDeload = (week == 4 || week == 8)
            val days = buildWeekDays(week, isDeload, profile)
            WeekPlan(
                weekNumber = week,
                titleAr = weekTitles[week - 1],
                focusAr = weekFocuses[week - 1],
                isDeload = isDeload,
                days = days
            )
        }
    }

    /**
     * Updates progression multiplier after a session based on user's perceived effort.
     * Strictly caps total upward increase within any single week to <= 10%.
     */
    fun calculateUpdatedProgression(
        profile: UserProfile,
        feedback: SessionDifficultyFeedback
    ): Triple<Float, Float, Int> {
        val currentWeek = profile.currentWeek.coerceIn(1, 8)
        val weekBase = if (profile.lastProgressionWeek != currentWeek) {
            profile.progressionMultiplier
        } else {
            profile.lastWeekProgressionBase
        }
        val maxAllowedForWeek = weekBase * 1.10f
        val proposed = (profile.progressionMultiplier + feedback.delta).coerceIn(0.75f, 1.55f)
        val capped = if (feedback.delta > 0f) {
            minOf(proposed, maxAllowedForWeek)
        } else {
            proposed
        }
        return Triple(capped, weekBase, currentWeek)
    }

    private fun buildWeekDays(
        week: Int,
        isDeload: Boolean,
        profile: UserProfile
    ): List<WorkoutDayPlan> {
        // Place active recovery days between training days
        val trainingDayIndices = when (profile.daysPerWeek.coerceIn(3, 5)) {
            3 -> setOf(1, 3, 5)          // Sun, Tue, Thu -> rest in between
            4 -> setOf(1, 2, 4, 6)       // 2 on, 1 rest, 1 on, 1 rest, 1 on, 1 rest
            else -> setOf(1, 2, 4, 5, 6) // active recovery on day 3 & day 7
        }

        val warmupCount = when (profile.sessionMinutes) {
            10 -> 3
            20 -> 4
            else -> 4
        }
        val warmupItems = ExerciseRepository.warmupLibrary.take(warmupCount)
        val cooldownItems = ExerciseRepository.cooldownLibrary

        var sessionSlot = 0
        return (1..7).map { dayNum ->
            if (dayNum !in trainingDayIndices) {
                WorkoutDayPlan(
                    weekNumber = week,
                    dayNumber = dayNum,
                    titleAr = "يوم راحة نشطة",
                    subtitleAr = "استشفاء عضلي وحركة خفيفة",
                    isRestDay = true,
                    isDeloadWeek = isDeload,
                    estimatedMinutes = 15,
                    warmupItems = emptyList(),
                    mainExercises = emptyList(),
                    cooldownItems = cooldownItems,
                    activeRecoveryTipAr = activeRecoveryTips[(week + dayNum) % activeRecoveryTips.size]
                )
            } else {
                sessionSlot++
                val sessionType = resolveSessionType(sessionSlot, profile.goal)
                val exercises = selectExercisesForSession(sessionType, profile.level, week, profile.sessionMinutes)
                val prescriptions = exercises.map { ex ->
                    buildPrescription(ex, week, isDeload, profile)
                }
                WorkoutDayPlan(
                    weekNumber = week,
                    dayNumber = dayNum,
                    titleAr = sessionType.titleAr,
                    subtitleAr = if (isDeload) "جلسة تخفيف لطيفة • ${sessionType.subtitleAr}" else sessionType.subtitleAr,
                    isRestDay = false,
                    isDeloadWeek = isDeload,
                    estimatedMinutes = profile.sessionMinutes,
                    warmupItems = warmupItems,
                    mainExercises = prescriptions,
                    cooldownItems = cooldownItems
                )
            }
        }
    }

    private enum class SessionFocus(val titleAr: String, val subtitleAr: String) {
        ABS_CORE("نحت البطن والمركز", "تركيز على عضلات البطن العميقة والخواصر"),
        GLUTES_LEGS("شد المؤخرة والأرجل", "تفعيل الأرداف والأفخاذ وتناسق الجزء السفلي"),
        FULL_BODY_FITNESS("لياقة شاملة وتنشيط", "مزيج متوازن بين البطن والمؤخرة واللياقة"),
        GLUTES_ABS_SCULPT("تناسق البطن والأرداف", "تركيز مزدوج على البطن والمؤخرة")
    }

    private fun resolveSessionType(slot: Int, goal: FitnessGoal): SessionFocus {
        return when (goal) {
            FitnessGoal.TONE_ABS -> when (slot % 3) {
                1 -> SessionFocus.ABS_CORE
                2 -> SessionFocus.GLUTES_ABS_SCULPT
                else -> SessionFocus.FULL_BODY_FITNESS
            }
            FitnessGoal.TONE_GLUTES -> when (slot % 3) {
                1 -> SessionFocus.GLUTES_LEGS
                2 -> SessionFocus.GLUTES_ABS_SCULPT
                else -> SessionFocus.FULL_BODY_FITNESS
            }
            FitnessGoal.GENERAL_FITNESS -> when (slot % 4) {
                1 -> SessionFocus.GLUTES_LEGS
                2 -> SessionFocus.ABS_CORE
                3 -> SessionFocus.FULL_BODY_FITNESS
                else -> SessionFocus.GLUTES_ABS_SCULPT
            }
        }
    }

    private fun selectExercisesForSession(
        focus: SessionFocus,
        level: FitnessLevel,
        week: Int,
        sessionMinutes: Int
    ): List<Exercise> {
        val count = when (sessionMinutes) {
            10 -> 4
            20 -> 6
            else -> 8
        }

        val absPool = when (level) {
            FitnessLevel.BEGINNER -> listOf("dead_bug", "crunch", "plank", "bird_dog", "russian_twist", "side_plank", "bicycle_crunch", "leg_raises")
            FitnessLevel.INTERMEDIATE -> listOf("plank", "bicycle_crunch", "leg_raises", "side_plank", "russian_twist", "mountain_climbers", "dead_bug", "hollow_hold")
            FitnessLevel.ADVANCED -> listOf("hollow_hold", "mountain_climbers", "leg_raises", "bicycle_crunch", "side_plank", "plank", "russian_twist", "bird_dog")
        }

        val glutePool = when (level) {
            FitnessLevel.BEGINNER -> listOf("glute_bridge", "squat", "donkey_kick", "clamshell", "sumo_squat", "fire_hydrant", "wall_sit", "reverse_lunge")
            FitnessLevel.INTERMEDIATE -> listOf("glute_bridge", "single_leg_bridge", "sumo_squat", "reverse_lunge", "chair_step_up", "fire_hydrant", "donkey_kick", "wall_sit")
            FitnessLevel.ADVANCED -> listOf("single_leg_bridge", "chair_step_up", "reverse_lunge", "sumo_squat", "squat", "wall_sit", "donkey_kick", "clamshell")
        }

        val cardioPool = when (level) {
            FitnessLevel.BEGINNER -> listOf("jumping_jacks", "butt_kicks", "high_knees", "skater_jumps", "mountain_climbers")
            FitnessLevel.INTERMEDIATE -> listOf("jumping_jacks", "high_knees", "skater_jumps", "butt_kicks", "modified_burpee", "jump_squat")
            FitnessLevel.ADVANCED -> listOf("modified_burpee", "jump_squat", "high_knees", "skater_jumps", "mountain_climbers", "jumping_jacks")
        }

        val rotateOffset = (week - 1) % 3
        fun pick(pool: List<String>, n: Int): List<String> {
            val rotated = pool.drop(rotateOffset) + pool.take(rotateOffset)
            return rotated.take(n)
        }

        val ids = when (focus) {
            SessionFocus.ABS_CORE -> pick(absPool, (count - 1).coerceAtLeast(3)) + pick(cardioPool, 1)
            SessionFocus.GLUTES_LEGS -> pick(glutePool, (count - 1).coerceAtLeast(3)) + pick(cardioPool, 1)
            SessionFocus.GLUTES_ABS_SCULPT -> {
                val half = count / 2
                pick(glutePool, half) + pick(absPool, count - half)
            }
            SessionFocus.FULL_BODY_FITNESS -> {
                val g = (count / 3).coerceAtLeast(1)
                val a = (count / 3).coerceAtLeast(1)
                val c = (count - g - a).coerceAtLeast(1)
                pick(glutePool, g) + pick(absPool, a) + pick(cardioPool, c)
            }
        }.distinct()

        return ids.map { ExerciseRepository.getById(it) }
    }

    private fun buildPrescription(
        exercise: Exercise,
        week: Int,
        isDeload: Boolean,
        profile: UserProfile
    ): WorkoutExercisePrescription {
        // Gentle structured weekly factor (<= ~6% per week step, deload drops ~25%)
        val weekFactor = when (week) {
            1 -> 1.00f
            2 -> 1.06f
            3 -> 1.12f
            4 -> 0.80f // deload
            5 -> 1.15f
            6 -> 1.21f
            7 -> 1.27f
            else -> 0.85f // week 8 deload
        }

        val combinedFactor = (profile.level.baseMultiplier * weekFactor * profile.progressionMultiplier)
            .coerceIn(0.65f, 1.65f)

        val baseSets = when {
            isDeload -> 2
            profile.sessionMinutes == 10 -> 2
            profile.sessionMinutes == 20 -> 2
            else -> 3
        }

        val target = (exercise.baseRepsOrSeconds * combinedFactor).roundToInt().let { raw ->
            if (exercise.isTimeBased) {
                raw.coerceIn(15, 60)
            } else {
                raw.coerceIn(6, 28)
            }
        }

        val restSeconds = when (profile.level) {
            FitnessLevel.BEGINNER -> 30
            FitnessLevel.INTERMEDIATE -> 25
            FitnessLevel.ADVANCED -> 20
        }

        return WorkoutExercisePrescription(
            exercise = exercise,
            sets = baseSets,
            targetRepsOrSeconds = target,
            restSeconds = restSeconds,
            useLowImpact = profile.preferLowImpact && exercise.hasJump
        )
    }
}
