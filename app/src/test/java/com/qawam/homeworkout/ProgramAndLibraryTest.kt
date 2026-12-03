package com.qawam.homeworkout

import com.qawam.homeworkout.data.exercises.ExerciseRepository
import com.qawam.homeworkout.data.program.ProgramGenerator
import com.qawam.homeworkout.domain.model.SessionDifficultyFeedback
import com.qawam.homeworkout.domain.model.UserProfile
import com.qawam.homeworkout.ui.animation.ExerciseKeyframes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgramAndLibraryTest {

    @Test
    fun libraryHasAtLeast25CompleteExercises() {
        val exercises = ExerciseRepository.allExercises
        assertTrue("Expected at least 25 exercises, found ${exercises.size}", exercises.size >= 25)
        exercises.forEach { ex ->
            assertTrue("${ex.id} must have 3..5 steps", ex.stepsAr.size in 3..5)
            assertTrue("${ex.id} must have common mistakes", ex.commonMistakesAr.isNotEmpty())
            assertTrue("${ex.id} must have easier variation", ex.easierVariationAr.isNotBlank())
            assertTrue("${ex.id} must have harder variation", ex.harderVariationAr.isNotBlank())
            assertTrue("${ex.id} must have safety warning", ex.safetyWarningAr.isNotBlank())
            if (ex.hasJump) {
                assertNotNull("${ex.id} has jump so needs lowImpactNameAr", ex.lowImpactNameAr)
                assertNotNull("${ex.id} has jump so needs lowImpactDescriptionAr", ex.lowImpactDescriptionAr)
            }
            val anim = ExerciseKeyframes.specFor(ex.id)
            assertTrue("${ex.id} needs >=2 correct keyframes", anim.correctKeyframes.size >= 2)
            assertTrue("${ex.id} needs >=2 mistake keyframes", anim.mistakeKeyframes.size >= 2)
        }
    }

    @Test
    fun eightWeekProgramIncludesDeloadAndWarmupCooldown() {
        val profile = UserProfile(daysPerWeek = 4, sessionMinutes = 20, preferLowImpact = true)
        val weeks = ProgramGenerator.generateEightWeekProgram(profile)
        assertEquals(8, weeks.size)
        assertTrue("Week 4 must be deload", weeks[3].isDeload)
        assertTrue("Week 8 must be deload", weeks[7].isDeload)
        assertFalse("Week 1 must not be deload", weeks[0].isDeload)

        weeks.forEach { week ->
            val trainingDays = week.days.filter { !it.isRestDay }
            val restDays = week.days.filter { it.isRestDay }
            assertEquals(4, trainingDays.size)
            assertEquals(3, restDays.size)
            trainingDays.forEach { day ->
                assertTrue(day.warmupItems.size >= 3)
                assertTrue(day.cooldownItems.isNotEmpty())
                assertTrue(day.mainExercises.isNotEmpty())
                day.mainExercises.filter { it.exercise.hasJump }.forEach {
                    assertTrue("Low-impact preference must be applied", it.useLowImpact)
                }
            }
        }
    }

    @Test
    fun progressionIncreaseIsStrictlyCappedAt10PercentPerWeek() {
        var profile = UserProfile(
            currentWeek = 2,
            progressionMultiplier = 1.0f,
            lastWeekProgressionBase = 1.0f,
            lastProgressionWeek = 2
        )
        // Simulate 5 consecutive "EASY" ratings in the same week
        repeat(5) {
            val (nextMult, weekBase, progWeek) = ProgramGenerator.calculateUpdatedProgression(
                profile,
                SessionDifficultyFeedback.EASY
            )
            profile = profile.copy(
                progressionMultiplier = nextMult,
                lastWeekProgressionBase = weekBase,
                lastProgressionWeek = progWeek
            )
        }
        assertTrue(
            "Weekly progression must never exceed 1.10x base, got ${profile.progressionMultiplier}",
            profile.progressionMultiplier <= 1.1001f
        )
    }
}
