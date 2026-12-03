package com.qawam.homeworkout.ui.theme

import android.os.Build
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Calm nature-inspired gradient backdrop with soft organic aurora/sunlight blobs
 * designed to showcase frosted glass cards cleanly in both light and dark modes.
 */
@Composable
fun NatureBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.35f
    Box(modifier = modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val bgGradient = if (isDark) {
                Brush.verticalGradient(
                    colors = listOf(
                        QawamColors.DarkBgTop,
                        QawamColors.DarkBgMid,
                        QawamColors.DarkBgBottom
                    )
                )
            } else {
                Brush.verticalGradient(
                    colors = listOf(
                        QawamColors.LightBgTop,
                        QawamColors.LightBgMid,
                        QawamColors.LightBgBottom
                    )
                )
            }
            drawRect(brush = bgGradient)

            // Soft nature orbs (sage/mint & warm sunrise amber)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = if (isDark) {
                        listOf(Color(0x5510B981), Color.Transparent)
                    } else {
                        listOf(Color(0x6634D399), Color.Transparent)
                    },
                    center = Offset(size.width * 0.15f, size.height * 0.12f),
                    radius = size.width * 0.65f
                ),
                radius = size.width * 0.65f,
                center = Offset(size.width * 0.15f, size.height * 0.12f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = if (isDark) {
                        listOf(Color(0x44F97316), Color.Transparent)
                    } else {
                        listOf(Color(0x55FDBA74), Color.Transparent)
                    },
                    center = Offset(size.width * 0.88f, size.height * 0.28f),
                    radius = size.width * 0.55f
                ),
                radius = size.width * 0.55f,
                center = Offset(size.width * 0.88f, size.height * 0.28f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = if (isDark) {
                        listOf(Color(0x440E7490), Color.Transparent)
                    } else {
                        listOf(Color(0x5567E8F9), Color.Transparent)
                    },
                    center = Offset(size.width * 0.45f, size.height * 0.85f),
                    radius = size.width * 0.7f
                ),
                radius = size.width * 0.7f,
                center = Offset(size.width * 0.45f, size.height * 0.85f)
            )
        }
        content()
    }
}

/**
 * True frosted glassmorphic card: applies real Modifier.blur on Android 12+ (API 31+)
 * to the glass background layer while keeping foreground content razor sharp.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    accentTint: Color? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.35f
    val shape = RoundedCornerShape(cornerRadius)

    val fillGradient = if (isDark) {
        Brush.linearGradient(
            colors = listOf(
                (accentTint ?: Color(0xFF173A4A)).copy(alpha = 0.58f),
                Color(0xFF0E2430).copy(alpha = 0.72f)
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.78f),
                (accentTint ?: Color(0xFFEAF7F3)).copy(alpha = 0.62f)
            )
        )
    }

    val borderGradient = if (isDark) {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.26f),
                Color.White.copy(alpha = 0.08f)
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.92f),
                Color(0xFF0E5A58).copy(alpha = 0.14f)
            )
        )
    }

    val clickableMod = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier

    Box(
        modifier = modifier
            .clip(shape)
            .then(clickableMod)
            .border(width = 1.dp, brush = borderGradient, shape = shape)
    ) {
        // Blurred translucent backdrop layer (API 31+ real blur, graceful frost on API 26-30)
        val blurModifier = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            Modifier.blur(18.dp, edgeTreatment = BlurredEdgeTreatment.Unbounded)
        } else {
            Modifier
        }
        Box(
            modifier = Modifier
                .matchParentSize()
                .then(blurModifier)
                .background(fillGradient)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(contentPadding),
            content = content
        )
    }
}

@Composable
fun PrimaryEnergyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(54.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = QawamColors.EnergyOrange,
            contentColor = Color.White,
            disabledContainerColor = QawamColors.EnergyOrange.copy(alpha = 0.35f)
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )
    }
}

@Composable
fun StatusPill(
    text: String,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(containerColor)
            .padding(horizontal = 12.dp, vertical = 5.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = contentColor
        )
    }
}

@Composable
fun SectionTitle(
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        if (!subtitle.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun BulletRow(
    bullet: String,
    text: String,
    bulletColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = bullet,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = bulletColor
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
    }
}
