package com.qawam.homeworkout.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.qawam.homeworkout.domain.model.WorkoutDayPlan
import com.qawam.homeworkout.ui.QawamUiState
import com.qawam.homeworkout.ui.theme.GlassCard
import com.qawam.homeworkout.ui.theme.PrimaryEnergyButton
import com.qawam.homeworkout.ui.theme.QawamColors
import com.qawam.homeworkout.ui.theme.SectionTitle
import com.qawam.homeworkout.ui.theme.StatusPill

@Composable
fun HomeScreen(
    state: QawamUiState,
    onStartWorkout: (WorkoutDayPlan) -> Unit,
    onOpenProgram: () -> Unit,
    onOpenExercise: (String) -> Unit
) {
    val currentWeekPlan = state.programWeeks.getOrNull((state.profile.currentWeek - 1).coerceIn(0, 7))
    val nextTrainingDay = currentWeekPlan?.days?.firstOrNull { !it.isRestDay }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "أهلًا بك في قوام",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${state.profile.goal.labelAr} • ${state.profile.level.labelAr}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                StatusPill(
                    text = "الأسبوع ${state.profile.currentWeek} / ٨",
                    containerColor = QawamColors.DeepTeal.copy(alpha = 0.16f),
                    contentColor = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Quick Stats Strip
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                GlassCard(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(14.dp),
                    accentTint = QawamColors.EnergyOrange
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = null,
                            tint = QawamColors.EnergyOrange,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "${state.streakDays} يوم",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold)
                            )
                            Text(
                                text = "أيام متتالية",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                GlassCard(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(14.dp),
                    accentTint = QawamColors.VibrantEmerald
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.CalendarMonth,
                            contentDescription = null,
                            tint = QawamColors.VibrantEmerald,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "${state.workoutLogs.size} جلسة",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold)
                            )
                            Text(
                                text = "إجمالي المنجز",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Hero Today's Session Card
        if (nextTrainingDay != null && currentWeekPlan != null) {
            item {
                GlassCard(
                    accentTint = if (currentWeekPlan.isDeload) QawamColors.VibrantEmerald else QawamColors.EnergyOrange,
                    contentPadding = PaddingValues(18.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StatusPill(
                                text = if (currentWeekPlan.isDeload) "أسبوع تخفيف واستشفاء" else "جلسة اليوم المقترحة",
                                containerColor = if (currentWeekPlan.isDeload) {
                                    QawamColors.VibrantEmerald.copy(alpha = 0.2f)
                                } else {
                                    QawamColors.EnergyOrange.copy(alpha = 0.18f)
                                },
                                contentColor = if (currentWeekPlan.isDeload) QawamColors.VibrantEmerald else QawamColors.EnergyOrange
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.Timer,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${nextTrainingDay.estimatedMinutes} دقيقة",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = nextTrainingDay.titleAr,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = nextTrainingDay.subtitleAr,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "تشمل: إحماء (${nextTrainingDay.warmupItems.size} حركات) + ${nextTrainingDay.mainExercises.size} تمارين أساسية + إطالة وتهدئة",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(14.dp))
                        PrimaryEnergyButton(
                            text = "ابدأ جلسة اليوم",
                            onClick = { onStartWorkout(nextTrainingDay) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }

        // 8-Week Progress Bar Card
        item {
            GlassCard(onClick = onOpenProgram) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "تقدمك في برنامج ٨ أسابيع",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "عرض الخطة ◀",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { state.profile.currentWeek / 8f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50)),
                        color = QawamColors.VibrantEmerald
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = currentWeekPlan?.titleAr ?: "",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Current Week Schedule Preview
        if (currentWeekPlan != null) {
            item {
                SectionTitle(
                    title = "أيام الأسبوع ${currentWeekPlan.weekNumber}",
                    subtitle = currentWeekPlan.focusAr
                )
            }
            items(currentWeekPlan.days) { day ->
                GlassCard(
                    onClick = if (!day.isRestDay) ({ onStartWorkout(day) }) else null,
                    contentPadding = PaddingValues(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "اليوم ${day.dayNumber} • ${day.titleAr}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = if (day.isRestDay) {
                                    day.activeRecoveryTipAr ?: day.subtitleAr
                                } else {
                                    "${day.mainExercises.size} تمارين • ${day.estimatedMinutes} دقيقة"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = if (day.isRestDay) Icons.Rounded.SelfImprovement else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            tint = if (day.isRestDay) QawamColors.VibrantEmerald else QawamColors.EnergyOrange,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
        }

        // Quick preview of exercises in today's session
        if (nextTrainingDay != null) {
            item {
                SectionTitle(
                    title = "تمارين جلسة اليوم",
                    subtitle = "اضغط على أي تمرين لعرض البطاقة المتحركة والشرح"
                )
            }
            items(nextTrainingDay.mainExercises) { prescription ->
                val ex = prescription.exercise
                val displayName = if (prescription.useLowImpact && ex.lowImpactNameAr != null) {
                    ex.lowImpactNameAr
                } else {
                    ex.nameAr
                }
                GlassCard(
                    onClick = { onOpenExercise(ex.id) },
                    contentPadding = PaddingValues(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = displayName,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = ex.targetMusclesAr,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        StatusPill(
                            text = "${prescription.sets} × ${prescription.targetRepsOrSeconds}${if (ex.isTimeBased) " ث" else " تكرار"}",
                            containerColor = QawamColors.DeepTeal.copy(alpha = 0.14f),
                            contentColor = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}
