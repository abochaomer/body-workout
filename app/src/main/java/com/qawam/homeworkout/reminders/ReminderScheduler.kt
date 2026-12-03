package com.qawam.homeworkout.reminders

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import java.util.Calendar
import java.util.concurrent.TimeUnit

object ReminderScheduler {

    private const val UNIQUE_WORK_NAME = "qawam_daily_workout_reminder"

    fun scheduleNextReminder(
        context: Context,
        hour: Int,
        minute: Int,
        selectedDays: Set<Int>
    ) {
        if (selectedDays.isEmpty()) {
            cancelReminder(context)
            return
        }

        val delayMillis = computeDelayToNextOccurrence(hour, minute, selectedDays)
        val request = OneTimeWorkRequestBuilder<WorkoutReminderWorker>()
            .setInitialDelay(delayMillis, TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(context.applicationContext)
            .enqueueUniqueWork(
                UNIQUE_WORK_NAME,
                ExistingWorkPolicy.REPLACE,
                request
            )
    }

    fun cancelReminder(context: Context) {
        WorkManager.getInstance(context.applicationContext)
            .cancelUniqueWork(UNIQUE_WORK_NAME)
    }

    internal fun computeDelayToNextOccurrence(
        hour: Int,
        minute: Int,
        selectedDays: Set<Int>,
        nowMillis: Long = System.currentTimeMillis()
    ): Long {
        val now = Calendar.getInstance().apply { timeInMillis = nowMillis }
        var bestDiff = Long.MAX_VALUE

        for (dayOfWeek in selectedDays) {
            val candidate = Calendar.getInstance().apply {
                timeInMillis = nowMillis
                set(Calendar.HOUR_OF_DAY, hour.coerceIn(0, 23))
                set(Calendar.MINUTE, minute.coerceIn(0, 59))
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
                set(Calendar.DAY_OF_WEEK, dayOfWeek)
                if (timeInMillis <= nowMillis + 60_000L) {
                    add(Calendar.WEEK_OF_YEAR, 1)
                }
            }
            val diff = candidate.timeInMillis - now.timeInMillis
            if (diff in 1 until bestDiff) {
                bestDiff = diff
            }
        }
        return if (bestDiff == Long.MAX_VALUE) TimeUnit.HOURS.toMillis(24) else bestDiff
    }
}
