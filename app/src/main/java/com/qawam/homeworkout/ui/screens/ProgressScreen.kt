package com.qawam.homeworkout.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.qawam.homeworkout.data.local.BadgeEvaluator
import com.qawam.homeworkout.ui.QawamUiState
import com.qawam.homeworkout.ui.theme.GlassCard
import com.qawam.homeworkout.ui.theme.QawamColors
import com.qawam.homeworkout.ui.theme.SectionTitle
import com.qawam.homeworkout.ui.theme.StatusPill
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun ProgressScreen(
    state: QawamUiState,
    onAddMeasurement: (weightKg: Float?, waistCm: Float?, note: String) -> Unit,
    onDeleteMeasurement: (Long) -> Unit
) {
    var showMeasureDialog by remember { mutableStateOf(false) }
    val dateFormatter = remember { DateTimeFormatter.ofPattern("yyyy/MM/dd").withZone(ZoneId.systemDefault()) }
    val earnedIds = remember(state.badges) { state.badges.map { it.badgeId }.toSet() }

    if (showMeasureDialog) {
        AddMeasurementDialog(
            onDismiss = { showMeasureDialog = false },
            onSave = { w, waist, note ->
                onAddMeasurement(w, waist, note)
                showMeasureDialog = false
            }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionTitle(
                title = "تقدمك وإنجازاتك",
                subtitle = "جميع سجلاتك وقياساتك محفوظة محليًا على جهازك فقط"
            )
        }

        // Streak & Total Summary
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                GlassCard(
                    modifier = Modifier.weight(1f),
                    accentTint = QawamColors.EnergyOrange
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = null,
                            tint = QawamColors.EnergyOrange,
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${state.streakDays}",
                            style = MaterialTheme.typography.headlineMedium,
                            color = QawamColors.EnergyOrange
                        )
                        Text("أيام متتالية", style = MaterialTheme.typography.bodySmall)
                    }
                }
                GlassCard(
                    modifier = Modifier.weight(1f),
                    accentTint = QawamColors.VibrantEmerald
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = QawamColors.VibrantEmerald,
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${state.workoutLogs.sumOf { it.durationMinutes }} د",
                            style = MaterialTheme.typography.headlineMedium,
                            color = QawamColors.VibrantEmerald
                        )
                        Text("إجمالي الدقائق", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        // Weekly Progress Bar Chart
        item {
            GlassCard {
                Column {
                    Text(
                        text = "النشاط الأسبوعي (آخر ٧ أيام)",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "عدد دقائق التمرين اليومية",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    WeeklyMinutesChart(
                        data = state.last7DaysMinutes,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(145.dp)
                    )
                }
            }
        }

        // Badges
        item {
            SectionTitle(
                title = "شارات الإنجاز (${state.badges.size}/${BadgeEvaluator.allDefinitions.size})",
                subtitle = "تحفيز بسيط للاستمرار على عادتك الصحية"
            )
        }
        item {
            GlassCard {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    BadgeEvaluator.allDefinitions.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { def ->
                                val unlocked = def.id in earnedIds
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(
                                            if (unlocked) QawamColors.EnergyAmber.copy(alpha = 0.22f)
                                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                        )
                                        .padding(12.dp)
                                ) {
                                    Column {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Rounded.EmojiEvents,
                                                contentDescription = null,
                                                tint = if (unlocked) QawamColors.EnergyAmber else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = def.titleAr,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = if (unlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = def.descriptionAr,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                            if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        // Optional Body Measurements (Local only)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SectionTitle(
                    title = "القياسات الشخصية (اختياري)",
                    subtitle = "الوزن ومحيط الخصر — محفوظة محليًا فقط",
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { showMeasureDialog = true }) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = "إضافة قياس",
                        tint = QawamColors.EnergyOrange
                    )
                }
            }
        }

        if (state.measurements.isEmpty()) {
            item {
                GlassCard(onClick = { showMeasureDialog = true }) {
                    Text(
                        text = "اضغط هنا لتسجيل أول قياس (اختياري: الوزن أو محيط الخصر) لمتابعة تطورك بهدوء.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            items(state.measurements.take(10), key = { it.id }) { m ->
                GlassCard(contentPadding = PaddingValues(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = dateFormatter.format(Instant.ofEpochMilli(m.timestampMillis)),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            val parts = buildList {
                                m.weightKg?.let { add("الوزن: %.1f كجم".format(it)) }
                                m.waistCm?.let { add("الخصر: %.1f سم".format(it)) }
                            }
                            Text(
                                text = parts.joinToString("  •  "),
                                style = MaterialTheme.typography.titleMedium
                            )
                            if (m.noteAr.isNotBlank()) {
                                Text(
                                    text = m.noteAr,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        IconButton(onClick = { onDeleteMeasurement(m.id) }) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = "حذف",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Session History
        item {
            SectionTitle(
                title = "سجل الجلسات الأخيرة",
                subtitle = "أحدث الجلسات المكتملة"
            )
        }

        if (state.workoutLogs.isEmpty()) {
            item {
                GlassCard {
                    Text(
                        text = "لم تسجّل أي جلسة بعد. ابدأ جلستك الأولى من الشاشة الرئيسية!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            items(state.workoutLogs.take(15), key = { it.id }) { log ->
                GlassCard(contentPadding = PaddingValues(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = log.sessionTitleAr,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "الأسبوع ${log.weekNumber} • اليوم ${log.dayNumber} • ${dateFormatter.format(Instant.ofEpochMilli(log.timestampMillis))}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        StatusPill(
                            text = "${log.durationMinutes} دقيقة",
                            containerColor = QawamColors.VibrantEmerald.copy(alpha = 0.16f),
                            contentColor = QawamColors.VibrantEmerald
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WeeklyMinutesChart(
    data: List<Pair<String, Int>>,
    modifier: Modifier = Modifier
) {
    val maxVal = (data.maxOfOrNull { it.second } ?: 20).coerceAtLeast(20)
    Column(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            if (data.isEmpty()) return@Canvas
            val barSlot = size.width / data.size
            val barWidth = (barSlot * 0.48f).coerceAtMost(36f)
            val baseY = size.height - 6f

            data.forEachIndexed { idx, (_, mins) ->
                val centerX = barSlot * idx + barSlot * 0.5f
                // Track
                drawRoundRect(
                    color = Color.Gray.copy(alpha = 0.15f),
                    topLeft = Offset(centerX - barWidth / 2f, 8f),
                    size = Size(barWidth, baseY - 8f),
                    cornerRadius = CornerRadius(12f, 12f)
                )
                val barHeight = ((mins / maxVal.toFloat()) * (baseY - 12f)).coerceAtLeast(if (mins > 0) 14f else 0f)
                if (barHeight > 0f) {
                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(QawamColors.EnergyOrange, QawamColors.VibrantEmerald)
                        ),
                        topLeft = Offset(centerX - barWidth / 2f, baseY - barHeight),
                        size = Size(barWidth, barHeight),
                        cornerRadius = CornerRadius(12f, 12f)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            data.forEach { (label, mins) ->
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (mins > 0) "${mins}د" else "-",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                        color = if (mins > 0) QawamColors.EnergyOrange else MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = label,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun AddMeasurementDialog(
    onDismiss: () -> Unit,
    onSave: (weightKg: Float?, waistCm: Float?, note: String) -> Unit
) {
    var weightText by remember { mutableStateOf("") }
    var waistText by remember { mutableStateOf("") }
    var noteText by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("تسجيل قياس جديد") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "اختياري بالكامل ويُحفظ محليًا على جهازك فقط.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = weightText,
                    onValueChange = { weightText = it },
                    label = { Text("الوزن (كجم)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = waistText,
                    onValueChange = { waistText = it },
                    label = { Text("محيط الخصر (سم)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    label = { Text("ملاحظة قصيرة (اختياري)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val w = weightText.replace(',', '.').toFloatOrNull()
                    val waist = waistText.replace(',', '.').toFloatOrNull()
                    if (w != null || waist != null) {
                        onSave(w, waist, noteText)
                    }
                }
            ) {
                Text("حفظ محليًا")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("إلغاء")
            }
        }
    )
}
