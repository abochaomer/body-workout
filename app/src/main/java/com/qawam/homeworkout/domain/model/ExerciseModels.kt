package com.qawam.homeworkout.domain.model

enum class ExerciseCategory(val labelAr: String) {
    ABS("البطن والمركز"),
    GLUTES_LEGS("المؤخرة والأرجل"),
    CARDIO("اللياقة والتحمل")
}

enum class DifficultyLevel(val labelAr: String) {
    BEGINNER("مبتدئ"),
    INTERMEDIATE("متوسط"),
    ADVANCED("متقدم")
}

enum class MuscleGroup(val labelAr: String) {
    ABS("عضلات البطن"),
    OBLIQUES("العضلات المائلة"),
    LOWER_BACK("أسفل الظهر والمركز"),
    GLUTES("المؤخرة والأرداف"),
    QUADS("الأفخاذ الأمامية"),
    HAMSTRINGS("الأفخاذ الخلفية"),
    INNER_THIGHS("الأفخاذ الداخلية"),
    CARDIO_FULL("اللياقة والقلب")
}

data class Exercise(
    val id: String,
    val nameAr: String,
    val category: ExerciseCategory,
    val primaryMuscle: MuscleGroup,
    val targetMusclesAr: String,
    val difficulty: DifficultyLevel,
    val isTimeBased: Boolean,
    val baseRepsOrSeconds: Int,
    val repTempoSeconds: Float,
    val stepsAr: List<String>,
    val commonMistakesAr: List<String>,
    val mistakeCueAr: String,
    val easierVariationAr: String,
    val harderVariationAr: String,
    val safetyWarningAr: String,
    val hasJump: Boolean = false,
    val lowImpactNameAr: String? = null,
    val lowImpactDescriptionAr: String? = null
)

data class WarmupCooldownItem(
    val id: String,
    val nameAr: String,
    val isWarmup: Boolean,
    val durationSeconds: Int,
    val instructionAr: String,
    val animationRefId: String
)
