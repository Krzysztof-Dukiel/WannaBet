package com.wannabet.app.core.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val WannaBetLightColorScheme = lightColorScheme(
    primary = PrimaryColor,
    onPrimary = Color.White,
    secondary = SecondaryColor,
    onSecondary = Color.White,
    secondaryContainer = SecondaryMutedColor,
    onSecondaryContainer = TextPrimaryColor,
    tertiary = AccentColor,
    onTertiary = Color.White,
    background = BgLight,
    onBackground = TextPrimaryColor,
    surface = SurfaceLight,
    onSurface = TextPrimaryColor,
    surfaceVariant = SurfaceElevatedLight,
    onSurfaceVariant = TextSecondaryColor,
    outlineVariant = BorderLightColor,
    error = DangerColor,
    onError = Color.White
)

// Dodatkowe kolory(wygrana, weto, podniesione tło)
@Immutable
data class ExtendedColors(
    val success: Color = SuccessColor,
    val accentVeto: Color = AccentColor,
    val surfaceElevated: Color = SurfaceElevatedLight
)

val LocalExtendedColors = staticCompositionLocalOf { ExtendedColors() }

@Composable
fun WannaBetTheme(
    content: @Composable () -> Unit
) {
    val extendedColors = ExtendedColors()

    CompositionLocalProvider(LocalExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = WannaBetLightColorScheme,
            typography = WannaBetTypography,
            content = content
        )
    }
}

object WannaBetColors {
    val extended: ExtendedColors
        @Composable
        get() = LocalExtendedColors.current
}