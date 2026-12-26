package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class ExtendedColors(
    val skyTint: Color,
    val skyText: Color,
    val berryTint: Color,
    val berryText: Color,
    val safeGreen: Color,
    val safeGreenBg: Color,
    val cautionAmber: Color,
    val cautionAmberBg: Color,
)

val LocalExtendedColors = staticCompositionLocalOf {
    ExtendedColors(
        skyTint = SoftSkyTint,
        skyText = SoftSkyText,
        berryTint = SoftBerryTint,
        berryText = SoftBerryText,
        safeGreen = SagePrimary,
        safeGreenBg = SageContainer,
        cautionAmber = HoneyTertiary,
        cautionAmberBg = HoneyContainer,
    )
}

private val LightColorScheme = lightColorScheme(
    primary = SagePrimary,
    onPrimary = SageOnPrimary,
    primaryContainer = SageContainer,
    onPrimaryContainer = SageOnContainer,
    secondary = TerracottaSecondary,
    onSecondary = TerracottaOnSecondary,
    secondaryContainer = TerracottaContainer,
    onSecondaryContainer = TerracottaOnContainer,
    tertiary = HoneyTertiary,
    onTertiary = HoneyOnTertiary,
    tertiaryContainer = HoneyContainer,
    onTertiaryContainer = HoneyOnContainer,
    error = AlertRed,
    onError = AlertOnRed,
    errorContainer = AlertContainer,
    onErrorContainer = AlertOnContainer,
    background = LinenBackground,
    onBackground = LinenOnBackground,
    surface = WarmSurface,
    onSurface = LinenOnBackground,
    surfaceVariant = WarmSurfaceVariant,
    onSurfaceVariant = WarmOnSurfaceVariant,
    surfaceContainerLowest = WarmSurfaceContainerLowest,
    surfaceContainerLow = WarmSurfaceContainerLow,
    surfaceContainer = WarmSurfaceContainer,
    surfaceContainerHigh = WarmSurfaceContainerHigh,
    outline = WarmOutline,
    outlineVariant = WarmOutlineVariant,
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkSagePrimary,
    onPrimary = DarkSageOnPrimary,
    primaryContainer = DarkSageContainer,
    onPrimaryContainer = DarkSageOnContainer,
    secondary = DarkTerracottaSecondary,
    onSecondary = DarkTerracottaOnSecondary,
    secondaryContainer = DarkTerracottaContainer,
    onSecondaryContainer = DarkTerracottaOnContainer,
    tertiary = DarkHoneyTertiary,
    onTertiary = DarkHoneyOnTertiary,
    tertiaryContainer = DarkHoneyContainer,
    onTertiaryContainer = DarkHoneyOnContainer,
    error = DarkAlertRed,
    errorContainer = DarkAlertContainer,
    onErrorContainer = DarkAlertOnContainer,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnBackground,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainerLowest = DarkSurfaceContainerLowest,
    surfaceContainerLow = DarkSurfaceContainerLow,
    surfaceContainer = DarkSurfaceContainer,
    surfaceContainerHigh = DarkSurfaceContainerHigh,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
)

val LittleSproutShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp),
)

@Composable
fun LittleSproutTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) {
        ExtendedColors(
            skyTint = DarkSoftSkyTint,
            skyText = DarkSoftSkyText,
            berryTint = DarkSoftBerryTint,
            berryText = DarkSoftBerryText,
            safeGreen = DarkSagePrimary,
            safeGreenBg = DarkSageContainer,
            cautionAmber = DarkHoneyTertiary,
            cautionAmberBg = DarkHoneyContainer,
        )
    } else {
        ExtendedColors(
            skyTint = SoftSkyTint,
            skyText = SoftSkyText,
            berryTint = SoftBerryTint,
            berryText = SoftBerryText,
            safeGreen = SagePrimary,
            safeGreenBg = SageContainer,
            cautionAmber = HoneyTertiary,
            cautionAmberBg = HoneyContainer,
        )
    }

    CompositionLocalProvider(LocalExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = LittleSproutTypography,
            shapes = LittleSproutShapes,
            content = content,
        )
    }
}
