package com.qawam.homeworkout.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.qawam.homeworkout.domain.model.FontScaleOption
import com.qawam.homeworkout.domain.model.ThemeMode
import com.qawam.homeworkout.domain.model.UserProfile
import com.qawam.homeworkout.ui.theme.GlassCard
import com.qawam.homeworkout.ui.theme.QawamColors
import com.qawam.homeworkout.ui.theme.SectionTitle
import java.util.Calendar

@Composable
fun SettingsScreen(
    profile: UserProfile,
    onUpdateTheme: (ThemeMode) -> Unit,
    onUpdateFontScale: (FontScaleOption) -> Unit,
    onUpdateSoundHaptics: (Boolean, Boolean) -> Unit,
    onUpdateReminder: (enabled: Boolean, hour: Int, minute: Int, days: Set<Int>) -> Unit,
    onEditProgram: () -> Unit
) {
    val context = LocalContext.current
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showSafetyDialog by remember { mutableStateOf(false) }

    // Request POST_NOTIFICATIONS ONLY when the user turns on reminders (Android 13+)
    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onUpdateReminder(true, profile.reminderHour, profile.reminderMinute, profile.reminderDays)
        } else {
            onUpdateReminder(false, profile.reminderHour, profile.reminderMinute, profile.reminderDays)
        }
    }

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = { Text("سياسة الخصوصية") },
            text = {
                Text(
                    "تطبيق قوام يعمل بالكامل بدون اتصال بالإنترنت ولا يطلب إذن الإنترنت.\n\n" +
                        "• لا نجمع ولا نرسل ولا نشارك أي بيانات شخصية أو صحية مع أي خادم أو طرف ثالث.\n" +
                        "• سجل جلساتك، وتفضيلات برنامجك، وقياسات الوزن والخصر الاختيارية تُحفظ محليًا فقط داخل جهازك.\n" +
                        "• يمكنك حذف قياساتك في أي وقت، أو مسح بيانات التطبيق بالكامل من إعدادات الهاتف."
                )
            },
            confirmButton = {
                TextButton(onClick = { showPrivacyDialog = false }) { Text("إغلاق") }
            }
        )
    }

    if (showSafetyDialog) {
        AlertDialog(
            onDismissRequest = { showSafetyDialog = false },
            title = { Text("تنبيه السلامة الصحية") },
            text = {
                Text(
                    "هذا التطبيق مخصّص للياقة البدنية العامة بوزن الجسم وليس بديلًا عن الطبيب أو المختص الصحي.\n\n" +
                        "يرجى استشارة الطبيب قبل التمرين في حالة الحمل، الإصابات، أمراض القلب، أو آلام الظهر.\n\n" +
                        "لا يقدم التطبيق وعودًا طبية أو نتائج رقمية محددة خلال مدة معينة؛ الهدف هو بناء عادة حركة آمنة ومستدامة."
                )
            },
            confirmButton = {
                TextButton(onClick = { showSafetyDialog = false }) { Text("حسنًا") }
            }
        )
    }

    val weekDays = listOf(
        Calendar.SUNDAY to "أحد",
        Calendar.MONDAY to "اثنين",
        Calendar.TUESDAY to "ثلاثاء",
        Calendar.WEDNESDAY to "أربعاء",
        Calendar.THURSDAY to "خميس",
        Calendar.FRIDAY to "جمعة",
        Calendar.SATURDAY to "سبت"
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionTitle(
                title = "الإعدادات والتخصيص",
                subtitle = "المظهر، التذكير اليومي، وتفضيلات البرنامج"
            )
        }

        // Theme Mode
        item {
            GlassCard {
                Column {
                    Text("المظهر (الوضع الليلي)", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ThemeMode.entries.forEach { mode ->
                            SettingChoicePill(
                                text = mode.labelAr,
                                selected = profile.themeMode == mode,
                                onClick = { onUpdateTheme(mode) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Font Scaling
        item {
            GlassCard {
                Column {
                    Text("حجم الخط", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FontScaleOption.entries.forEach { option ->
                            SettingChoicePill(
                                text = option.labelAr,
                                selected = profile.fontScale == option,
                                onClick = { onUpdateFontScale(option) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Daily Reminder (WorkManager, no SCHEDULE_EXACT_ALARM)
        item {
            GlassCard {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("التذكير اليومي بالتمرين", style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = "تذكير لطيف وموفّر للبطارية عبر WorkManager",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = profile.reminderEnabled,
                            onCheckedChange = { wantEnable ->
                                if (!wantEnable) {
                                    onUpdateReminder(false, profile.reminderHour, profile.reminderMinute, profile.reminderDays)
                                } else {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        val granted = ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.POST_NOTIFICATIONS
                                        ) == PackageManager.PERMISSION_GRANTED
                                        if (granted) {
                                            onUpdateReminder(true, profile.reminderHour, profile.reminderMinute, profile.reminderDays)
                                        } else {
                                            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                        }
                                    } else {
                                        onUpdateReminder(true, profile.reminderHour, profile.reminderMinute, profile.reminderDays)
                                    }
                                }
                            }
                        )
                    }

                    if (profile.reminderEnabled) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("أيام التذكير:", style = MaterialTheme.typography.labelLarge)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            weekDays.forEach { (calDay, label) ->
                                val selected = calDay in profile.reminderDays
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            if (selected) QawamColors.EnergyOrange
                                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                                        )
                                        .clickable {
                                            val next = profile.reminderDays.toMutableSet()
                                            if (selected && next.size > 1) next.remove(calDay) else next.add(calDay)
                                            onUpdateReminder(true, profile.reminderHour, profile.reminderMinute, next)
                                        }
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "الوقت: %02d:%02d".format(profile.reminderHour, profile.reminderMinute),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                OutlinedButton(onClick = {
                                    val prevHour = (profile.reminderHour + 23) % 24
                                    onUpdateReminder(true, prevHour, profile.reminderMinute, profile.reminderDays)
                                }) { Text("- ساعة") }
                                OutlinedButton(onClick = {
                                    val nextHour = (profile.reminderHour + 1) % 24
                                    onUpdateReminder(true, nextHour, profile.reminderMinute, profile.reminderDays)
                                }) { Text("+ ساعة") }
                            }
                        }
                    }
                }
            }
        }

        // Audio & Haptics
        item {
            GlassCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("نغمات الانتقال أثناء الجلسة", style = MaterialTheme.typography.titleMedium)
                        Switch(
                            checked = profile.soundEnabled,
                            onCheckedChange = { onUpdateSoundHaptics(it, profile.hapticsEnabled) }
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("اهتزاز لطيف عند الانتقال", style = MaterialTheme.typography.titleMedium)
                        Switch(
                            checked = profile.hapticsEnabled,
                            onCheckedChange = { onUpdateSoundHaptics(profile.soundEnabled, it) }
                        )
                    }
                }
            }
        }

        // Program Preferences
        item {
            GlassCard(onClick = onEditProgram) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("تعديل خطة البرنامج", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "${profile.level.labelAr} • ${profile.daysPerWeek} أيام • ${profile.sessionMinutes} دقيقة • ${if (profile.preferLowImpact) "بدون قفز" else "متنوع"}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text("تعديل ◀", color = MaterialTheme.colorScheme.primary)
                }
            }
        }

        // Privacy & Safety
        item {
            GlassCard {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showSafetyDialog = true }
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("تنبيه السلامة الصحية", style = MaterialTheme.typography.titleMedium)
                        Text("عرض ◀", color = MaterialTheme.colorScheme.primary)
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showPrivacyDialog = true }
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("سياسة الخصوصية (محلي بدون إنترنت)", style = MaterialTheme.typography.titleMedium)
                        Text("عرض ◀", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingChoicePill(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(
                if (selected) QawamColors.EnergyOrange
                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
            )
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
        )
    }
}
