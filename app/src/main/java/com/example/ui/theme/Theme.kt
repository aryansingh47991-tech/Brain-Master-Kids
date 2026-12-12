package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val BrainMasterColorScheme = lightColorScheme(
    primary = SkyPrimary,
    onPrimary = Color.White,
    primaryContainer = SkyLight,
    onPrimaryContainer = DeepNavy,
    secondary = MeadowGreen,
    onSecondary = Color.White,
    secondaryContainer = MeadowPale,
    onSecondaryContainer = DeepNavy,
    tertiary = BerryPink,
    onTertiary = Color.White,
    tertiaryContainer = BerryPale,
    onTertiaryContainer = DeepNavy,
    background = WarmCream,
    onBackground = DeepNavy,
    surface = CardWhite,
    onSurface = DeepNavy,
    surfaceVariant = SoftCloud,
    onSurfaceVariant = MutedSlate,
    outline = SoftBorder,
    error = CoralRed,
    onError = Color.White
)

private val BrainMasterShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp)
)

@Composable
fun BrainMasterKidsTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = BrainMasterColorScheme,
        typography = Typography,
        shapes = BrainMasterShapes,
        content = content
    )
}
