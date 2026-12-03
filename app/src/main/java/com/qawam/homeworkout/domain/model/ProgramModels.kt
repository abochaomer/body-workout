package com.qawam.homeworkout.domain.model

enum class FitnessLevel(val labelAr: String, val descAr: String, val baseMultiplier: Float) {
    BEGINNER("مبتدئ", "بداية هادئة لبناء الأساس الصحيح وتقوية المفاصل", 0.85f),
    INTERMEDIATE("متوسط", "تحدٍ متوازن لشد الجسم ورفع التحمل تدريجيًا", 1.0f),
    ADVANCED("متقدم", "حجم تدريبي أعلى للياقة قوية وتحكم عضلي متقن", 1.2f)
}

enum class FitnessGoal(val labelAr: String, val descAr: String) {
    TONE_ABS("شد البطن وتقوية المركز", "تركيز إضافي على عضلات البطن والثبات"),
    TONE_GLUTES("شد المؤخرة وتناسق الأرجل", "تركيز إضافي على الأرداف والفخذين"),
    GENERAL_FITNESS("تناسق الجسم واللياقة العامة", "توازن شامل بين البطن والمؤخرة واللياقة")
}

enum class SessionDifficultyFeedback(val labelAr: String, val delta: Float) {
    EASY("سهل", 0.07f),
    JUST_RIGHT("مناسب", 0.03f),
    HARD("صعب", -0.06f)
}

enum class ThemeMode(val labelAr: String) {
    SYSTEM("تلقائي"),
    LIGHT("فاتح"),
    DARK("ليلي")
}

enum class FontScaleOption(val labelAr: String, val scale: Float) {
    NORMAL("عادي", 1.0f),
    LARGE("كبير", 1.15f),
    EXTRA_LARGE("كبير جدًا", 1.3f)
}

data class UserProfile(
    val disclaimerAccepted: Boolean = false,
    val onboardingCompleted: Boolean = false,
    val level: FitnessLevel = FitnessLevel.BEGINNER,
    val goal: FitnessGoal = FitnessGoal.GENERAL_FITNESS,
    val daysPerWeek: Int = 4,
    val sessionMinutes: Int = 20,
    val preferLowImpact: Boolean = false,
    val currentWeek: Int = 1,
    val completedSessionsCount: Int = 0,
    val progressionMultiplier: Float = 1.0f,
    val lastWeekProgressionBase: Float = 1.0f,
    val lastProgressionWeek: Int = 1,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val fontScale: FontScaleOption = FontScaleOption.NORMAL,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 18,
    val reminderMinute: Int = 0,
    val reminderDays: Set<Int> = setOf(1, 3, 5, 7), // Calendar.SUNDAY=1 .. SATURDAY=7
    val soundEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true
)

data class WorkoutExercisePrescription(
    val exercise: Exercise,
    val sets: Int,
    val targetRepsOrSeconds: Int,
    val restSeconds: Int,
    val useLowImpact: Boolean
)

data class WorkoutDayPlan(
    val weekNumber: Int,
    val dayNumber: Int,
    val titleAr: String,
    val subtitleAr: String,
    val isRestDay: Boolean,
    val isDeloadWeek: Boolean,
    val estimatedMinutes: Int,
    val warmupItems: List<WarmupCooldownItem>,
    val mainExercises: List<WorkoutExercisePrescription>,
    val cooldownItems: List<WarmupCooldownItem>,
    val activeRecoveryTipAr: String? = null
)

data class WeekPlan(
    val weekNumber: Int,
    val titleAr: String,
    val focusAr: String,
    val isDeload: Boolean,
    val days: List<WorkoutDayPlan>
)
