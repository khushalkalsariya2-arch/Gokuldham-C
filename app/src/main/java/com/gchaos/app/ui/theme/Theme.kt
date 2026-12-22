package com.gchaos.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val GChaosColorScheme = lightColorScheme(
    primary = ChaosRed,
    onPrimary = PureWhite,
    primaryContainer = ChaosRedContainer,
    onPrimaryContainer = ChaosRedDark,
    secondary = ChaosRedDark,
    onSecondary = PureWhite,
    background = PureWhite,
    onBackground = DeepInk,
    surface = PureWhite,
    onSurface = DeepInk
)

@Composable
fun GChaosTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GChaosColorScheme,
        typography = Typography,
        content = content
    )
}
