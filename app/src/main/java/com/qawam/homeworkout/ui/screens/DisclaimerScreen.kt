package com.qawam.homeworkout.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.qawam.homeworkout.ui.theme.BulletRow
import com.qawam.homeworkout.ui.theme.GlassCard
import com.qawam.homeworkout.ui.theme.PrimaryEnergyButton
import com.qawam.homeworkout.ui.theme.QawamColors

@Composable
fun DisclaimerScreen(
    onAccept: () -> Unit
) {
    var acknowledged by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Spacer(modifier = Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.HealthAndSafety,
                    contentDescription = null,
                    tint = QawamColors.EnergyOrange,
                    modifier = Modifier.size(38.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "مرحبًا بك في قوام",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "تنبيه مهم للسلامة قبل البدء",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            GlassCard {
                Column {
                    Text(
                        text = "إخلاء مسؤولية وتنبيه صحي",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "تطبيق قوام مخصّص لدعم اللياقة البدنية العامة والتمارين المنزلية بوزن الجسم، ولا يُعدّ بديلًا عن الاستشارة الطبية أو العلاج الطبيعي أو التشخيص الطبي.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "يرجى استشارة الطبيب قبل البدء بالتمارين في الحالات التالية:",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    BulletRow("•", "الحمل أو فترة ما بعد الولادة الحديثة.", QawamColors.EnergyOrange)
                    BulletRow("•", "وجود إصابات حالية أو سابقة في المفاصل أو الركبتين أو الكتفين.", QawamColors.EnergyOrange)
                    BulletRow("•", "أمراض القلب، ارتفاع ضغط الدم غير المنتظم، أو ضيق التنفس.", QawamColors.EnergyOrange)
                    BulletRow("•", "آلام الظهر المزمنة أو الانزلاق الغضروفي.", QawamColors.EnergyOrange)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "استمع لجسمك دائمًا، وأوقف أي تمرين فورًا عند الشعور بألم حاد أو دوخة أو إرهاق غير معتاد. جميع بياناتك وقياساتك تُحفظ محليًا على جهازك فقط ولا تغادره أبدًا.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            GlassCard(
                onClick = { acknowledged = !acknowledged }
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Checkbox(
                        checked = acknowledged,
                        onCheckedChange = { acknowledged = it }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "قرأت تنبيه السلامة وأفهم أن التطبيق للياقة العامة وليس بديلًا عن الطبيب.",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Column {
            Spacer(modifier = Modifier.height(20.dp))
            PrimaryEnergyButton(
                text = "متابعة وتخصيص برنامجي",
                onClick = onAccept,
                enabled = acknowledged,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
