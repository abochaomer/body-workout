package com.qawam.homeworkout.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.qawam.homeworkout.data.local.BadgeEntity
import com.qawam.homeworkout.data.local.BadgeEvaluator
import com.qawam.homeworkout.data.local.BodyMeasurementEntity
import com.qawam.homeworkout.data.local.QawamDatabase
import com.qawam.homeworkout.data.local.UserPreferencesRepository
import com.qawam.homeworkout.data.local.WorkoutLogEntity
import com.qawam.homeworkout.data.program.ProgramGenerator
import com.qawam.homeworkout.domain.model.FitnessGoal
import com.qawam.homeworkout.domain.model.FitnessLevel
import com.qawam.homeworkout.domain.model.FontScaleOption
import com.qawam.homeworkout.domain.model.SessionDifficultyFeedback
import com.qawam.homeworkout.domain.model.ThemeMode
import com.qawam.homeworkout.domain.model.UserProfile
import com.qawam.homeworkout.domain.model.WeekPlan
import com.qawam.homeworkout.domain.model.WorkoutDayPlan
import com.qawam.homeworkout.reminders.ReminderScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

data class QawamUiState(
    val isLoaded: Boolean = false,
    val profile: UserProfile = UserProfile(),
    val programWeeks: List<WeekPlan> = emptyList(),
    val workoutLogs: List<WorkoutLogEntity> = emptyList(),
    val measurements: List<BodyMeasurementEntity> = emptyList(),
    val badges: List<BadgeEntity> = emptyList(),
    val streakDays: Int = 0,
    val last7DaysMinutes: List<Pair<String, Int>> = emptyList()
)

class QawamViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = UserPreferencesRepository(application)
    private val dao = QawamDatabase.getInstance(application).dao()

    private val activeSessionFlow = MutableStateFlow<WorkoutDayPlan?>(null)
    val activeSession: StateFlow<WorkoutDayPlan?> = activeSessionFlow

    val uiState: StateFlow<QawamUiState> = combine(
        prefsRepo.userProfileFlow,
        dao.observeWorkoutLogs(),
        dao.observeMeasurements(),
        dao.observeBadges()
    ) { profile, logs, measurements, badges ->
        val weeks = ProgramGenerator.generateEightWeekProgram(profile)
        val streak = BadgeEvaluator.computeStreakDays(logs)
        val last7 = computeLast7DaysMinutes(logs)
        QawamUiState(
            isLoaded = true,
            profile = profile,
            programWeeks = weeks,
            workoutLogs = logs,
            measurements = measurements,
            badges = badges,
            streakDays = streak,
            last7DaysMinutes = last7
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = QawamUiState()
    )

    fun startSession(dayPlan: WorkoutDayPlan) {
        activeSessionFlow.value = dayPlan
    }

    fun clearActiveSession() {
        activeSessionFlow.value = null
    }

    fun acceptDisclaimer() {
        viewModelScope.launch {
            prefsRepo.acceptDisclaimer()
        }
    }

    fun saveOnboarding(
        level: FitnessLevel,
        goal: FitnessGoal,
        daysPerWeek: Int,
        sessionMinutes: Int,
        preferLowImpact: Boolean
    ) {
        viewModelScope.launch {
            prefsRepo.saveOnboarding(level, goal, daysPerWeek, sessionMinutes, preferLowImpact)
        }
    }

    fun completeSession(
        dayPlan: WorkoutDayPlan,
        actualDurationMinutes: Int,
        exercisesCompleted: Int,
        feedback: SessionDifficultyFeedback
    ) {
        viewModelScope.launch {
            val state = uiState.value
            val profile = state.profile
            val now = System.currentTimeMillis()
            val todayEpoch = LocalDate.now().toEpochDay()

            val newLog = WorkoutLogEntity(
                timestampMillis = now,
                dayEpoch = todayEpoch,
                weekNumber = dayPlan.weekNumber,
                dayNumber = dayPlan.dayNumber,
                sessionTitleAr = dayPlan.titleAr,
                durationMinutes = actualDurationMinutes.coerceAtLeast(1),
                exercisesCompleted = exercisesCompleted,
                feedbackCode = feedback.name
            )
            dao.insertWorkoutLog(newLog)

            val (newMultiplier, weekBase, progWeek) = ProgramGenerator.calculateUpdatedProgression(profile, feedback)
            val newCompletedCount = profile.completedSessionsCount + 1
            val computedWeek = ((newCompletedCount / profile.daysPerWeek.coerceAtLeast(1)) + 1).coerceIn(1, 8)

            prefsRepo.updateProgression(
                newMultiplier = newMultiplier,
                weekBase = weekBase,
                progressionWeek = progWeek,
                completedCount = newCompletedCount,
                newCurrentWeek = maxOf(profile.currentWeek, computedWeek)
            )

            val updatedLogs = listOf(newLog) + state.workoutLogs
            val earnedIds = state.badges.map { it.badgeId }.toSet()
            val newlyUnlocked = BadgeEvaluator.evaluateNewBadges(
                logs = updatedLogs,
                measurementsCount = state.measurements.size,
                currentWeek = maxOf(profile.currentWeek, computedWeek),
                alreadyEarnedIds = earnedIds
            )
            newlyUnlocked.forEach { dao.insertBadge(it) }
        }
    }

    fun addMeasurement(weightKg: Float?, waistCm: Float?, noteAr: String) {
        if (weightKg == null && waistCm == null) return
        viewModelScope.launch {
            dao.insertMeasurement(
                BodyMeasurementEntity(
                    timestampMillis = System.currentTimeMillis(),
                    weightKg = weightKg,
                    waistCm = waistCm,
                    noteAr = noteAr.trim()
                )
            )
            val state = uiState.value
            val earnedIds = state.badges.map { it.badgeId }.toSet()
            BadgeEvaluator.evaluateNewBadges(
                logs = state.workoutLogs,
                measurementsCount = state.measurements.size + 1,
                currentWeek = state.profile.currentWeek,
                alreadyEarnedIds = earnedIds
            ).forEach { dao.insertBadge(it) }
        }
    }

    fun deleteMeasurement(id: Long) {
        viewModelScope.launch {
            dao.deleteMeasurement(id)
        }
    }

    fun updateThemeMode(mode: ThemeMode) {
        viewModelScope.launch { prefsRepo.updateThemeMode(mode) }
    }

    fun updateFontScale(option: FontScaleOption) {
        viewModelScope.launch { prefsRepo.updateFontScale(option) }
    }

    fun updateSoundHaptics(sound: Boolean, haptics: Boolean) {
        viewModelScope.launch { prefsRepo.updateSoundHaptics(sound, haptics) }
    }

    fun updateReminder(enabled: Boolean, hour: Int, minute: Int, days: Set<Int>) {
        viewModelScope.launch {
            prefsRepo.updateReminderSettings(enabled, hour, minute, days)
            val ctx = getApplication<Application>()
            if (enabled) {
                ReminderScheduler.scheduleNextReminder(ctx, hour, minute, days)
            } else {
                ReminderScheduler.cancelReminder(ctx)
            }
        }
    }

    private fun computeLast7DaysMinutes(logs: List<WorkoutLogEntity>): List<Pair<String, Int>> {
        val zone = ZoneId.systemDefault()
        val today = LocalDate.now(zone)
        val dayLabels = mapOf(
            java.time.DayOfWeek.SUNDAY to "أحد",
            java.time.DayOfWeek.MONDAY to "اثنين",
            java.time.DayOfWeek.TUESDAY to "ثلاثاء",
            java.time.DayOfWeek.WEDNESDAY to "أربعاء",
            java.time.DayOfWeek.THURSDAY to "خميس",
            java.time.DayOfWeek.FRIDAY to "جمعة",
            java.time.DayOfWeek.SATURDAY to "سبت"
        )
        val totalsByDate = logs.groupBy {
            Instant.ofEpochMilli(it.timestampMillis).atZone(zone).toLocalDate()
        }.mapValues { (_, list) -> list.sumOf { it.durationMinutes } }

        return (6 downTo 0).map { offset ->
            val date = today.minusDays(offset.toLong())
            val label = dayLabels[date.dayOfWeek] ?: ""
            label to (totalsByDate[date] ?: 0)
        }
    }
}
