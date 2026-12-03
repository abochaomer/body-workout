package com.qawam.homeworkout.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.qawam.homeworkout.domain.model.FitnessGoal
import com.qawam.homeworkout.domain.model.FitnessLevel
import com.qawam.homeworkout.domain.model.FontScaleOption
import com.qawam.homeworkout.domain.model.ThemeMode
import com.qawam.homeworkout.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.qawamDataStore: DataStore<Preferences> by preferencesDataStore(name = "qawam_prefs")

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val DISCLAIMER_ACCEPTED = booleanPreferencesKey("disclaimer_accepted")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val LEVEL = stringPreferencesKey("fitness_level")
        val GOAL = stringPreferencesKey("fitness_goal")
        val DAYS_PER_WEEK = intPreferencesKey("days_per_week")
        val SESSION_MINUTES = intPreferencesKey("session_minutes")
        val PREFER_LOW_IMPACT = booleanPreferencesKey("prefer_low_impact")
        val CURRENT_WEEK = intPreferencesKey("current_week")
        val COMPLETED_SESSIONS = intPreferencesKey("completed_sessions")
        val PROGRESSION_MULTIPLIER = floatPreferencesKey("progression_multiplier")
        val LAST_WEEK_PROGRESSION_BASE = floatPreferencesKey("last_week_progression_base")
        val LAST_PROGRESSION_WEEK = intPreferencesKey("last_progression_week")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val FONT_SCALE = stringPreferencesKey("font_scale")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val REMINDER_DAYS = stringSetPreferencesKey("reminder_days")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
    }

    val userProfileFlow: Flow<UserProfile> = context.qawamDataStore.data.map { prefs ->
        UserProfile(
            disclaimerAccepted = prefs[Keys.DISCLAIMER_ACCEPTED] ?: false,
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
            level = prefs[Keys.LEVEL]?.let { runCatching { FitnessLevel.valueOf(it) }.getOrNull() } ?: FitnessLevel.BEGINNER,
            goal = prefs[Keys.GOAL]?.let { runCatching { FitnessGoal.valueOf(it) }.getOrNull() } ?: FitnessGoal.GENERAL_FITNESS,
            daysPerWeek = prefs[Keys.DAYS_PER_WEEK] ?: 4,
            sessionMinutes = prefs[Keys.SESSION_MINUTES] ?: 20,
            preferLowImpact = prefs[Keys.PREFER_LOW_IMPACT] ?: false,
            currentWeek = prefs[Keys.CURRENT_WEEK] ?: 1,
            completedSessionsCount = prefs[Keys.COMPLETED_SESSIONS] ?: 0,
            progressionMultiplier = prefs[Keys.PROGRESSION_MULTIPLIER] ?: 1.0f,
            lastWeekProgressionBase = prefs[Keys.LAST_WEEK_PROGRESSION_BASE] ?: 1.0f,
            lastProgressionWeek = prefs[Keys.LAST_PROGRESSION_WEEK] ?: 1,
            themeMode = prefs[Keys.THEME_MODE]?.let { runCatching { ThemeMode.valueOf(it) }.getOrNull() } ?: ThemeMode.SYSTEM,
            fontScale = prefs[Keys.FONT_SCALE]?.let { runCatching { FontScaleOption.valueOf(it) }.getOrNull() } ?: FontScaleOption.NORMAL,
            reminderEnabled = prefs[Keys.REMINDER_ENABLED] ?: false,
            reminderHour = prefs[Keys.REMINDER_HOUR] ?: 18,
            reminderMinute = prefs[Keys.REMINDER_MINUTE] ?: 0,
            reminderDays = prefs[Keys.REMINDER_DAYS]?.mapNotNull { it.toIntOrNull() }?.toSet()
                ?.takeIf { it.isNotEmpty() } ?: setOf(1, 3, 5, 7),
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            hapticsEnabled = prefs[Keys.HAPTICS_ENABLED] ?: true
        )
    }

    suspend fun acceptDisclaimer() {
        context.qawamDataStore.edit { it[Keys.DISCLAIMER_ACCEPTED] = true }
    }

    suspend fun saveOnboarding(
        level: FitnessLevel,
        goal: FitnessGoal,
        daysPerWeek: Int,
        sessionMinutes: Int,
        preferLowImpact: Boolean
    ) {
        context.qawamDataStore.edit {
            it[Keys.ONBOARDING_COMPLETED] = true
            it[Keys.LEVEL] = level.name
            it[Keys.GOAL] = goal.name
            it[Keys.DAYS_PER_WEEK] = daysPerWeek
            it[Keys.SESSION_MINUTES] = sessionMinutes
            it[Keys.PREFER_LOW_IMPACT] = preferLowImpact
        }
    }

    suspend fun updateProgression(
        newMultiplier: Float,
        weekBase: Float,
        progressionWeek: Int,
        completedCount: Int,
        newCurrentWeek: Int
    ) {
        context.qawamDataStore.edit {
            it[Keys.PROGRESSION_MULTIPLIER] = newMultiplier
            it[Keys.LAST_WEEK_PROGRESSION_BASE] = weekBase
            it[Keys.LAST_PROGRESSION_WEEK] = progressionWeek
            it[Keys.COMPLETED_SESSIONS] = completedCount
            it[Keys.CURRENT_WEEK] = newCurrentWeek.coerceIn(1, 8)
        }
    }

    suspend fun updateThemeMode(mode: ThemeMode) {
        context.qawamDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun updateFontScale(option: FontScaleOption) {
        context.qawamDataStore.edit { it[Keys.FONT_SCALE] = option.name }
    }

    suspend fun updateSoundHaptics(sound: Boolean, haptics: Boolean) {
        context.qawamDataStore.edit {
            it[Keys.SOUND_ENABLED] = sound
            it[Keys.HAPTICS_ENABLED] = haptics
        }
    }

    suspend fun updateReminderSettings(
        enabled: Boolean,
        hour: Int,
        minute: Int,
        days: Set<Int>
    ) {
        context.qawamDataStore.edit {
            it[Keys.REMINDER_ENABLED] = enabled
            it[Keys.REMINDER_HOUR] = hour
            it[Keys.REMINDER_MINUTE] = minute
            it[Keys.REMINDER_DAYS] = days.map { d -> d.toString() }.toSet()
        }
    }
}
