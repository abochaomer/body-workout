package com.qawam.homeworkout.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.qawam.homeworkout.domain.model.FitnessGoal
import com.qawam.homeworkout.domain.model.FitnessLevel
import com.qawam.homeworkout.domain.model.UserProfile
import com.qawam.homeworkout.ui.theme.GlassCard
import com.qawam.homeworkout.ui.theme.PrimaryEnergyButton
import com.qawam.homeworkout.ui.theme.QawamColors

@Composable
fun OnboardingScreen(
    initialProfile: UserProfile,
    onComplete: (
        level: FitnessLevel,
        goal: FitnessGoal,
        daysPerWeek: Int,
        sessionMinutes: Int,
        preferLowImpact: Boolean
    ) -> Unit
) {
    var step by remember { mutableIntStateOf(0) }
    var level by remember { mutableStateOf(initialProfile.level) }
    var goal by remember { mutableStateOf(initialProfile.goal) }
    var daysPerWeek by remember { mutableIntStateOf(initialProfile.daysPerWeek) }
    var sessionMinutes by remember { mutableIntStateOf(initialProfile.sessionMinutes) }
    var preferLowImpact by remember { mutableStateOf(initialProfile.preferLowImpact) }

    val totalSteps = 4

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(20.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "خطوة ${step + 1} من $totalSteps",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                if (step > 0) {
                    TextButton(onClick = { step-- }) {
                        Text("السابق")
                    }
                }
            }
            LinearProgressIndicator(
                progress = { (step + 1) / totalSteps.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50)),
                color = QawamColors.EnergyOrange
            )
            Spacer(modifier = Modifier.height(22.dp))

            when (step) {
                0 -> {
                    Text(
                        text = "ما مستواك الحالي في التمارين؟",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "سنبني لك برنامج ٨ أسابيع يتدرج معك بأمان ودون إجهاد.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    FitnessLevel.entries.forEach { option ->
                        SelectableOptionCard(
                            title = option.labelAr,
                            subtitle = option.descAr,
                            selected = level == option,
                            onClick = { level = option }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                    }
                }

                1 -> {
                    Text(
                        text = "ما هدفك الأساسي؟",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "جميع البرامج تشمل توازنًا للبطن والمؤخرة واللياقة مع أولوية لهدفك.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    FitnessGoal.entries.forEach { option ->
                        SelectableOptionCard(
                            title = option.labelAr,
                            subtitle = option.descAr,
                            selected = goal == option,
                            onClick = { goal = option }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                    }
                }

                2 -> {
                    Text(
                        text = "كم يومًا في الأسبوع وكم وقتك المتاح؟",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    GlassCard {
                        Column {
                            Text(
                                text = "عدد أيام التمرين أسبوعيًا",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                listOf(3, 4, 5).forEach { days ->
                                    ChoiceChipBox(
                                        label = "$days أيام",
                                        selected = daysPerWeek == days,
                                        onClick = { daysPerWeek = days },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(18.dp))
                            Text(
                                text = "مدة الجلسة المناسبة لك",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                listOf(10, 20, 30).forEach { mins ->
                                    ChoiceChipBox(
                                        label = "$mins دقيقة",
                                        selected = sessionMinutes == mins,
                                        onClick = { sessionMinutes = mins },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                }

                3 -> {
                    Text(
                        text = "تفضيل حماية المفاصل",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "هل تفضّل تمارين منخفضة الصدمات بدون قفز؟ (مثالية للركبتين أو الشقق السكنية)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    GlassCard(onClick = { preferLowImpact = !preferLowImpact }) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "وضع بدون قفز (منخفض الصدمات)",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "يستبدل تلقائيًا كل تمرين يحتوي على قفز ببديل سلس وآمن على المفاصل.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Switch(
                                checked = preferLowImpact,
                                onCheckedChange = { preferLowImpact = it }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    GlassCard(accentTint = QawamColors.VibrantEmerald) {
                        Column {
                            Text(
                                text = "ملخص خطتك الذكية (٨ أسابيع)",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("• المستوى: ${level.labelAr}", style = MaterialTheme.typography.bodyMedium)
                            Text("• الهدف: ${goal.labelAr}", style = MaterialTheme.typography.bodyMedium)
                            Text("• الجدول: $daysPerWeek أيام أسبوعيًا • $sessionMinutes دقيقة/جلسة", style = MaterialTheme.typography.bodyMedium)
                            Text(
                                "• نوع الحركة: ${if (preferLowImpact) "منخفض الصدمات بدون قفز" else "متنوع مع خيار بديل بدون قفز"}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text("• يتضمن إحماءً وإطالة وأسبوع تخفيف كل ٣ أسابيع.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }

        Column {
            Spacer(modifier = Modifier.height(14.dp))
            PrimaryEnergyButton(
                text = if (step < totalSteps - 1) "التالي" else "ابدأ برنامجي الآن",
                onClick = {
                    if (step < totalSteps - 1) {
                        step++
                    } else {
                        onComplete(level, goal, daysPerWeek, sessionMinutes, preferLowImpact)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun SelectableOptionCard(
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    GlassCard(
        onClick = onClick,
        accentTint = if (selected) QawamColors.EnergyOrange else null,
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (selected) {
                    Modifier.border(2.dp, QawamColors.EnergyOrange, RoundedCornerShape(24.dp))
                } else Modifier
            )
    ) {
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = if (selected) QawamColors.EnergyOrange else MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ChoiceChipBox(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (selected) QawamColors.EnergyOrange
                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
            )
            .clickable(onClick = onClick)
            .padding(vertical = 14.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
        )
    }
}
