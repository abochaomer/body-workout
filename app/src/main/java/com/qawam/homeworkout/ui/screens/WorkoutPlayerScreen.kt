package com.qawam.homeworkout.ui.screens

import android.app.Activity
import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.WindowManager
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qawam.homeworkout.data.exercises.ExerciseRepository
import com.qawam.homeworkout.domain.model.Exercise
import com.qawam.homeworkout.domain.model.SessionDifficultyFeedback
import com.qawam.homeworkout.domain.model.WorkoutDayPlan
import com.qawam.homeworkout.ui.animation.ExerciseAnimationCard
import com.qawam.homeworkout.ui.theme.GlassCard
import com.qawam.homeworkout.ui.theme.PrimaryEnergyButton
import com.qawam.homeworkout.ui.theme.QawamColors
import com.qawam.homeworkout.ui.theme.StatusPill
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

private enum class PlayerPhase(val labelAr: String) {
    WARMUP("إحماء وتنشيط"),
    EXERCISE("التمرين الأساسي"),
    REST("استراحة قصيرة"),
    COOLDOWN("إطالة وتهدئة")
}

private data class PlayerStep(
    val phase: PlayerPhase,
    val titleAr: String,
    val subtitleAr: String,
    val exercise: Exercise,
    val durationSeconds: Int,
    val isRepBased: Boolean = false,
    val targetReps: Int = 0,
    val setLabel: String = "",
    val useLowImpact: Boolean = false
)

@Composable
fun WorkoutPlayerScreen(
    dayPlan: WorkoutDayPlan,
    soundEnabledInitial: Boolean,
    hapticsEnabled: Boolean,
    onComplete: (durationMinutes: Int, exercisesCompleted: Int, feedback: SessionDifficultyFeedback) -> Unit,
    onExit: () -> Unit
) {
    val context = LocalContext.current

    // Keep screen awake during the workout session
    DisposableEffect(Unit) {
        val window = (context as? Activity)?.window
        window?.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        onDispose {
            window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }

    val steps = remember(dayPlan) { buildSessionSteps(dayPlan) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var isPaused by remember { mutableStateOf(false) }
    var soundEnabled by remember { mutableStateOf(soundEnabledInitial) }
    var showFeedbackDialog by remember { mutableStateOf(false) }
    val sessionStartMillis = remember { System.currentTimeMillis() }

    val currentStep = steps.getOrNull(currentIndex)
    var remainingSeconds by remember(currentIndex) {
        mutableIntStateOf(currentStep?.durationSeconds ?: 0)
    }

    // Countdown tick
    LaunchedEffect(currentIndex, isPaused, showFeedbackDialog) {
        if (currentStep == null || showFeedbackDialog) return@LaunchedEffect
        while (!isPaused && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds--
            if (remainingSeconds in 1..3) {
                triggerCue(context, soundEnabled, hapticsEnabled, isFinal = false)
            }
        }
        if (!isPaused && remainingSeconds <= 0) {
            triggerCue(context, soundEnabled, hapticsEnabled, isFinal = true)
            if (currentIndex < steps.lastIndex) {
                currentIndex++
            } else {
                showFeedbackDialog = true
            }
        }
    }

    if (showFeedbackDialog) {
        SessionFeedbackDialog(
            sessionTitle = dayPlan.titleAr,
            onSelectFeedback = { feedback ->
                val elapsedMinutes = ((System.currentTimeMillis() - sessionStartMillis) / 60_000L)
                    .toInt()
                    .coerceAtLeast(1)
                onComplete(elapsedMinutes, dayPlan.mainExercises.size, feedback)
            }
        )
    }

    if (currentStep == null) return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(horizontal = 18.dp, vertical = 12.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onExit) {
                    Icon(Icons.Rounded.Close, contentDescription = "إنهاء")
                }
                StatusPill(
                    text = currentStep.phase.labelAr,
                    containerColor = when (currentStep.phase) {
                        PlayerPhase.WARMUP -> QawamColors.EnergyAmber.copy(alpha = 0.2f)
                        PlayerPhase.EXERCISE -> QawamColors.EnergyOrange.copy(alpha = 0.2f)
                        PlayerPhase.REST -> QawamColors.VibrantEmerald.copy(alpha = 0.2f)
                        PlayerPhase.COOLDOWN -> QawamColors.DeepTeal.copy(alpha = 0.2f)
                    },
                    contentColor = MaterialTheme.colorScheme.onBackground
                )
                IconButton(onClick = { soundEnabled = !soundEnabled }) {
                    Icon(
                        imageVector = if (soundEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                        contentDescription = "الصوت"
                    )
                }
            }

            LinearProgressIndicator(
                progress = { (currentIndex + 1) / steps.size.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(50)),
                color = QawamColors.EnergyOrange
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "الخطوة ${currentIndex + 1} من ${steps.size} ${if (currentStep.setLabel.isNotBlank()) "• ${currentStep.setLabel}" else ""}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Exercise Title
            Text(
                text = currentStep.titleAr,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = currentStep.subtitleAr,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Live animated glass card
            ExerciseAnimationCard(
                exercise = currentStep.exercise,
                canvasHeight = 225.dp,
                showControls = currentStep.phase == PlayerPhase.EXERCISE,
                useLowImpactBadge = currentStep.useLowImpact
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Timer & Reps glass readout
            GlassCard(
                contentPadding = PaddingValues(18.dp),
                accentTint = if (currentStep.phase == PlayerPhase.REST) QawamColors.VibrantEmerald else QawamColors.EnergyOrange
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (currentStep.isRepBased) {
                        Text(
                            text = "الهدف: ${currentStep.targetReps} تكرار",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                    }
                    Text(
                        text = formatSeconds(remainingSeconds),
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontSize = 46.sp,
                            fontWeight = FontWeight.ExtraBold
                        ),
                        color = if (currentStep.phase == PlayerPhase.REST) QawamColors.VibrantEmerald else QawamColors.EnergyOrange,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = when {
                            currentStep.phase == PlayerPhase.REST -> "تنفّس بعمق واستعد للتمرين التالي"
                            currentStep.isRepBased -> "اتبع إيقاع الحركة أو اضغط تخطي فور إتمام التكرارات"
                            else -> "حافظ على التنفس المنتظم وثبات الوضعية"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Column {
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { isPaused = !isPaused },
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Icon(
                        imageVector = if (isPaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (isPaused) "استمرار" else "إيقاف مؤقت")
                }
                PrimaryEnergyButton(
                    text = if (currentIndex == steps.lastIndex) "إنهاء الجلسة" else "تخطي ◀",
                    onClick = {
                        if (currentIndex < steps.lastIndex) {
                            currentIndex++
                        } else {
                            showFeedbackDialog = true
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun SessionFeedbackDialog(
    sessionTitle: String,
    onSelectFeedback: (SessionDifficultyFeedback) -> Unit
) {
    AlertDialog(
        onDismissRequest = {},
        title = {
            Text(
                text = "أحسنت! أتممت الجلسة",
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Column {
                Text(
                    text = "كيف شعرت بصعوبة جلسة «$sessionTitle» اليوم؟ سنضبط لك شدة الجلسات القادمة تلقائيًا بناءً على إجابتك.",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(14.dp))
                SessionDifficultyFeedback.entries.forEach { option ->
                    val btnColor = when (option) {
                        SessionDifficultyFeedback.EASY -> QawamColors.VibrantEmerald
                        SessionDifficultyFeedback.JUST_RIGHT -> QawamColors.DeepTeal
                        SessionDifficultyFeedback.HARD -> QawamColors.EnergyOrange
                    }
                    val desc = when (option) {
                        SessionDifficultyFeedback.EASY -> "سهل — زِد التحدي قليلًا (ضمن حد ١٠٪ أسبوعيًا)"
                        SessionDifficultyFeedback.JUST_RIGHT -> "مناسب — حافظ على هذا التدرج المتوازن"
                        SessionDifficultyFeedback.HARD -> "صعب — خفّف الشدة قليلًا لحماية الأداء"
                    }
                    Button(
                        onClick = { onSelectFeedback(option) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = btnColor)
                    ) {
                        Text(desc, color = Color.White, textAlign = TextAlign.Center)
                    }
                }
            }
        },
        confirmButton = {}
    )
}

private fun buildSessionSteps(dayPlan: WorkoutDayPlan): List<PlayerStep> {
    val result = mutableListOf<PlayerStep>()

    // 1. Warmup (3-5 min)
    dayPlan.warmupItems.forEach { w ->
        result += PlayerStep(
            phase = PlayerPhase.WARMUP,
            titleAr = w.nameAr,
            subtitleAr = w.instructionAr,
            exercise = ExerciseRepository.getById(w.animationRefId),
            durationSeconds = w.durationSeconds
        )
    }

    // 2. Main Exercises + Rests
    dayPlan.mainExercises.forEachIndexed { exIdx, presc ->
        val ex = presc.exercise
        val name = if (presc.useLowImpact && ex.lowImpactNameAr != null) ex.lowImpactNameAr else ex.nameAr
        val subtitle = if (presc.useLowImpact && ex.lowImpactDescriptionAr != null) {
            ex.lowImpactDescriptionAr
        } else {
            ex.stepsAr.firstOrNull() ?: ex.targetMusclesAr
        }
        val estimatedSeconds = if (ex.isTimeBased) {
            presc.targetRepsOrSeconds
        } else {
            (presc.targetRepsOrSeconds * ex.repTempoSeconds).roundToInt().coerceIn(20, 75)
        }

        for (setNum in 1..presc.sets) {
            result += PlayerStep(
                phase = PlayerPhase.EXERCISE,
                titleAr = name,
                subtitleAr = subtitle,
                exercise = ex,
                durationSeconds = estimatedSeconds,
                isRepBased = !ex.isTimeBased,
                targetReps = presc.targetRepsOrSeconds,
                setLabel = "المجموعة $setNum من ${presc.sets}",
                useLowImpact = presc.useLowImpact
            )
            val isLastSetOfLastExercise = (exIdx == dayPlan.mainExercises.lastIndex && setNum == presc.sets)
            if (!isLastSetOfLastExercise) {
                val nextEx = if (setNum < presc.sets) ex else dayPlan.mainExercises[exIdx + 1].exercise
                result += PlayerStep(
                    phase = PlayerPhase.REST,
                    titleAr = "استراحة واستعداد",
                    subtitleAr = "التالي: ${nextEx.nameAr}",
                    exercise = nextEx,
                    durationSeconds = presc.restSeconds
                )
            }
        }
    }

    // 3. Cooldown (3 min)
    dayPlan.cooldownItems.forEach { c ->
        result += PlayerStep(
            phase = PlayerPhase.COOLDOWN,
            titleAr = c.nameAr,
            subtitleAr = c.instructionAr,
            exercise = ExerciseRepository.getById(c.animationRefId),
            durationSeconds = c.durationSeconds
        )
    }

    return result
}

private fun formatSeconds(totalSec: Int): String {
    val safe = totalSec.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return "%02d:%02d".format(mins, secs)
}

private fun triggerCue(context: Context, sound: Boolean, haptics: Boolean, isFinal: Boolean) {
    if (sound) {
        runCatching {
            val tone = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 75)
            tone.startTone(
                if (isFinal) ToneGenerator.TONE_PROP_ACK else ToneGenerator.TONE_PROP_BEEP,
                if (isFinal) 220 else 100
            )
        }
    }
    if (haptics) {
        runCatching {
            val duration = if (isFinal) 180L else 60L
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vm = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
                vm.defaultVibrator.vibrate(VibrationEffect.createOneShot(duration, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                val v = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
                v.vibrate(VibrationEffect.createOneShot(duration, VibrationEffect.DEFAULT_AMPLITUDE))
            }
        }
    }
}
