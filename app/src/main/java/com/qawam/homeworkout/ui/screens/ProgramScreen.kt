package com.qawam.homeworkout.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.qawam.homeworkout.domain.model.WorkoutDayPlan
import com.qawam.homeworkout.ui.QawamUiState
import com.qawam.homeworkout.ui.theme.GlassCard
import com.qawam.homeworkout.ui.theme.QawamColors
import com.qawam.homeworkout.ui.theme.SectionTitle
import com.qawam.homeworkout.ui.theme.StatusPill

@Composable
fun ProgramScreen(
    state: QawamUiState,
    onStartWorkout: (WorkoutDayPlan) -> Unit
) {
    var selectedWeek by remember(state.profile.currentWeek) {
        mutableIntStateOf(state.profile.currentWeek.coerceIn(1, 8))
    }
    val weekPlan = state.programWeeks.getOrNull(selectedWeek - 1)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionTitle(
                title = "برنامج ٨ أسابيع المتدرج",
                subtitle = "تدرج ذكي ≤ ١٠٪ أسبوعيًا مع أسبوع تخفيف بعد كل ٣ أسابيع"
            )
        }

        // Week selector pills
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items((1..8).toList()) { week ->
                    val isSelected = week == selectedWeek
                    val isDeload = week == 4 || week == 8
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                when {
                                    isSelected -> QawamColors.EnergyOrange
                                    isDeload -> QawamColors.VibrantEmerald.copy(alpha = 0.22f)
                                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                                }
                            )
                            .clickable { selectedWeek = week }
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (isDeload) "أسبوع $week (تخفيف)" else "أسبوع $week",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        if (weekPlan != null) {
            item {
                GlassCard(
                    accentTint = if (weekPlan.isDeload) QawamColors.VibrantEmerald else QawamColors.DeepTeal
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = weekPlan.titleAr,
                                style = MaterialTheme.typography.titleLarge,
                                modifier = Modifier.weight(1f)
                            )
                            if (weekPlan.isDeload) {
                                StatusPill(
                                    text = "تخفيف",
                                    containerColor = QawamColors.VibrantEmerald.copy(alpha = 0.22f),
                                    contentColor = QawamColors.VibrantEmerald
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = weekPlan.focusAr,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            items(weekPlan.days) { day ->
                GlassCard(
                    onClick = if (!day.isRestDay) ({ onStartWorkout(day) }) else null,
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "اليوم ${day.dayNumber}: ${day.titleAr}",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = if (day.isRestDay) {
                                        day.activeRecoveryTipAr ?: day.subtitleAr
                                    } else {
                                        day.subtitleAr
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Icon(
                                imageVector = if (day.isRestDay) Icons.Rounded.SelfImprovement else Icons.Rounded.PlayCircle,
                                contentDescription = null,
                                tint = if (day.isRestDay) QawamColors.VibrantEmerald else QawamColors.EnergyOrange,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                        if (!day.isRestDay) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = day.mainExercises.joinToString(" • ") { it.exercise.nameAr },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}
