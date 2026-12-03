package com.qawam.homeworkout.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import com.qawam.homeworkout.domain.model.FontScaleOption
import com.qawam.homeworkout.domain.model.ThemeMode

object QawamColors {
    val DeepTeal = Color(0xFF0E5A58)
    val OceanSlate = Color(0xFF0A3A47)
    val VibrantEmerald = Color(0xFF10B981)
    val MintGlow = Color(0xFF34D399)
    val EnergyOrange = Color(0xFFF97316)
    val EnergyAmber = Color(0xFFF59E0B)
    val CoralMistake = Color(0xFFEF4444)
    val SoftCoral = Color(0xFFFCA5A5)
    val MuscleGlowHot = Color(0xFFFF6B35)
    val MuscleGlowWarm = Color(0xFFFBBF24)

    val LightBgTop = Color(0xFFE6F4EF)
    val LightBgMid = Color(0xFFF2F8F5)
    val LightBgBottom = Color(0xFFFEF6EC)

    val DarkBgTop = Color(0xFF071D26)
    val DarkBgMid = Color(0xFF0B2933)
    val DarkBgBottom = Color(0xFF121C29)
}

private val LightColors = lightColorScheme(
    primary = QawamColors.DeepTeal,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFC8EDE4),
    onPrimaryContainer = Color(0xFF062E2C),
    secondary = QawamColors.EnergyOrange,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE4D1),
    onSecondaryContainer = Color(0xFF4A1B00),
    tertiary = QawamColors.VibrantEmerald,
    onTertiary = Color.White,
    background = QawamColors.LightBgMid,
    onBackground = Color(0xFF0F2626),
    surface = Color(0xCCFFFFFF),
    onSurface = Color(0xFF0F2626),
    surfaceVariant = Color(0x99E0EFEA),
    onSurfaceVariant = Color(0xFF3D5A59),
    error = QawamColors.CoralMistake,
    onError = Color.White,
    outline = Color(0x660E5A58)
)

private val DarkColors = darkColorScheme(
    primary = QawamColors.MintGlow,
    onPrimary = Color(0xFF04261D),
    primaryContainer = Color(0xFF0F4C46),
    onPrimaryContainer = Color(0xFFD1FAE5),
    secondary = QawamColors.EnergyAmber,
    onSecondary = Color(0xFF2B1400),
    secondaryContainer = Color(0xFF5A2B09),
    onSecondaryContainer = Color(0xFFFFE4C4),
    tertiary = QawamColors.VibrantEmerald,
    onTertiary = Color(0xFF032318),
    background = QawamColors.DarkBgMid,
    onBackground = Color(0xFFEDF7F5),
    surface = Color(0x99112A36),
    onSurface = Color(0xFFEDF7F5),
    surfaceVariant = Color(0x881A3847),
    onSurfaceVariant = Color(0xFFB1CED1),
    error = Color(0xFFF87171),
    onError = Color(0xFF3A0808),
    outline = Color(0x557CE8C8)
)

private val QawamTypography = Typography(
    headlineLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 28.sp,
        lineHeight = 36.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 30.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 19.sp,
        lineHeight = 26.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 25.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 23.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 23.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.sp
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

@Composable
fun QawamTheme(
    themeMode: ThemeMode,
    fontScaleOption: FontScaleOption,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val currentDensity = LocalDensity.current
    val scaledDensity = Density(
        density = currentDensity.density,
        fontScale = currentDensity.fontScale * fontScaleOption.scale
    )

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl,
        LocalDensity provides scaledDensity
    ) {
        MaterialTheme(
            colorScheme = if (isDark) DarkColors else LightColors,
            typography = QawamTypography,
            content = content
        )
    }
}
