package com.santheconnect.app.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SantheColorScheme = lightColorScheme(
    primary = KarnatakaGold,
    onPrimary = DarkBrown,
    primaryContainer = KarnatakaGoldLight,
    onPrimaryContainer = DarkBrown,
    secondary = MysoreGreen,
    onSecondary = LightCream,
    secondaryContainer = MysoreGreenLight,
    onSecondaryContainer = DarkBrown,
    tertiary = Terracotta,
    onTertiary = LightCream,
    tertiaryContainer = TerracottaLight,
    background = SandBeige,
    onBackground = DarkBrown,
    surface = LightCream,
    onSurface = DarkBrown,
    surfaceVariant = Color(0xFFEFE8D8),
    outline = MediumBrown
)

@Composable
fun SantheConnectTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SantheColorScheme,
        content = content
    )
}