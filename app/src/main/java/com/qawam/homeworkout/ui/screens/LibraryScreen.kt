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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.qawam.homeworkout.data.exercises.ExerciseRepository
import com.qawam.homeworkout.domain.model.ExerciseCategory
import com.qawam.homeworkout.ui.animation.MiniExercisePreviewCanvas
import com.qawam.homeworkout.ui.theme.GlassCard
import com.qawam.homeworkout.ui.theme.QawamColors
import com.qawam.homeworkout.ui.theme.SectionTitle
import com.qawam.homeworkout.ui.theme.StatusPill

private enum class LibraryFilter(val labelAr: String) {
    ALL("الكل (٢٦)"),
    ABS("البطن"),
    GLUTES_LEGS("المؤخرة والأرجل"),
    CARDIO("اللياقة"),
    LOW_IMPACT("بدائل بدون قفز")
}

@Composable
fun LibraryScreen(
    onSelectExercise: (String) -> Unit
) {
    var selectedFilter by remember { mutableStateOf(LibraryFilter.ALL) }

    val filtered = remember(selectedFilter) {
        when (selectedFilter) {
            LibraryFilter.ALL -> ExerciseRepository.allExercises
            LibraryFilter.ABS -> ExerciseRepository.allExercises.filter { it.category == ExerciseCategory.ABS }
            LibraryFilter.GLUTES_LEGS -> ExerciseRepository.allExercises.filter { it.category == ExerciseCategory.GLUTES_LEGS }
            LibraryFilter.CARDIO -> ExerciseRepository.allExercises.filter { it.category == ExerciseCategory.CARDIO }
            LibraryFilter.LOW_IMPACT -> ExerciseRepository.allExercises.filter { it.hasJump }
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionTitle(
                title = "مكتبة التمارين المتحركة",
                subtitle = "اضغط على أي تمرين لعرض البطاقة التفاعلية والأخطاء الشائعة"
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LibraryFilter.entries) { filter ->
                    val active = filter == selectedFilter
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                if (active) QawamColors.EnergyOrange
                                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                            )
                            .clickable { selectedFilter = filter }
                            .padding(horizontal = 14.dp, vertical = 9.dp)
                    ) {
                        Text(
                            text = filter.labelAr,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (active) Color.White else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        items(filtered, key = { it.id }) { exercise ->
            GlassCard(
                onClick = { onSelectExercise(exercise.id) },
                contentPadding = PaddingValues(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(width = 92.dp, height = 82.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
                    ) {
                        MiniExercisePreviewCanvas(
                            exerciseId = exercise.id,
                            tempoSeconds = exercise.repTempoSeconds,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = exercise.nameAr,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = exercise.targetMusclesAr,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            StatusPill(
                                text = exercise.difficulty.labelAr,
                                containerColor = QawamColors.DeepTeal.copy(alpha = 0.14f),
                                contentColor = MaterialTheme.colorScheme.primary
                            )
                            if (exercise.hasJump) {
                                StatusPill(
                                    text = "له بديل بدون قفز",
                                    containerColor = QawamColors.VibrantEmerald.copy(alpha = 0.16f),
                                    contentColor = QawamColors.VibrantEmerald
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
