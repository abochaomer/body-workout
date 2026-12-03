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
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.qawam.homeworkout.data.exercises.ExerciseRepository
import com.qawam.homeworkout.ui.animation.ExerciseAnimationCard
import com.qawam.homeworkout.ui.theme.BulletRow
import com.qawam.homeworkout.ui.theme.GlassCard
import com.qawam.homeworkout.ui.theme.QawamColors
import com.qawam.homeworkout.ui.theme.StatusPill

@Composable
fun ExerciseDetailScreen(
    exerciseId: String,
    onBack: () -> Unit
) {
    val exercise = ExerciseRepository.getById(exerciseId)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "رجوع"
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = exercise.nameAr,
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = exercise.targetMusclesAr,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatusPill(
                    text = exercise.category.labelAr,
                    containerColor = QawamColors.DeepTeal.copy(alpha = 0.16f),
                    contentColor = MaterialTheme.colorScheme.primary
                )
                StatusPill(
                    text = "المستوى: ${exercise.difficulty.labelAr}",
                    containerColor = QawamColors.EnergyOrange.copy(alpha = 0.16f),
                    contentColor = QawamColors.EnergyOrange
                )
                StatusPill(
                    text = if (exercise.isTimeBased) "${exercise.baseRepsOrSeconds} ثانية" else "${exercise.baseRepsOrSeconds} تكرار",
                    containerColor = QawamColors.VibrantEmerald.copy(alpha = 0.16f),
                    contentColor = QawamColors.VibrantEmerald
                )
            }
        }

        // Star Feature: Interactive Animated Glass Card
        item {
            ExerciseAnimationCard(
                exercise = exercise,
                canvasHeight = 250.dp,
                showControls = true,
                useLowImpactBadge = exercise.hasJump
            )
        }

        // Steps
        item {
            GlassCard {
                Column {
                    Text(
                        text = "خطوات الأداء الصحيح",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    exercise.stepsAr.forEachIndexed { idx, step ->
                        BulletRow(
                            bullet = "${idx + 1}.",
                            text = step,
                            bulletColor = QawamColors.VibrantEmerald
                        )
                    }
                }
            }
        }

        // Common Mistakes
        item {
            GlassCard(accentTint = QawamColors.CoralMistake) {
                Column {
                    Text(
                        text = "أخطاء شائعة يجب تجنبها",
                        style = MaterialTheme.typography.titleMedium,
                        color = QawamColors.CoralMistake
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    exercise.commonMistakesAr.forEach { mistake ->
                        BulletRow(
                            bullet = "✗",
                            text = mistake,
                            bulletColor = QawamColors.CoralMistake
                        )
                    }
                }
            }
        }

        // Low-Impact Alternative (for jumping exercises)
        if (exercise.hasJump && exercise.lowImpactNameAr != null && exercise.lowImpactDescriptionAr != null) {
            item {
                GlassCard(accentTint = QawamColors.VibrantEmerald) {
                    Column {
                        Text(
                            text = "نسخة منخفضة الصدمات (بدون قفز)",
                            style = MaterialTheme.typography.titleMedium,
                            color = QawamColors.VibrantEmerald
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = exercise.lowImpactNameAr,
                            style = MaterialTheme.typography.titleSmall
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = exercise.lowImpactDescriptionAr,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Easier & Harder Variations
        item {
            GlassCard {
                Column {
                    Text(
                        text = "التدرج والبدائل",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "نسخة أسهل:",
                        style = MaterialTheme.typography.labelLarge,
                        color = QawamColors.VibrantEmerald
                    )
                    Text(
                        text = exercise.easierVariationAr,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "نسخة أصعب:",
                        style = MaterialTheme.typography.labelLarge,
                        color = QawamColors.EnergyOrange
                    )
                    Text(
                        text = exercise.harderVariationAr,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        // Safety Stop Warning
        item {
            GlassCard(accentTint = QawamColors.EnergyAmber) {
                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        imageVector = Icons.Rounded.WarningAmber,
                        contentDescription = null,
                        tint = QawamColors.EnergyAmber
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "تنبيه سلامة — متى تتوقف؟",
                            style = MaterialTheme.typography.titleMedium,
                            color = QawamColors.EnergyAmber
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = exercise.safetyWarningAr,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}
