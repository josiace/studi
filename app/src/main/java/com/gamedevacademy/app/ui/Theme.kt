package com.gamedevacademy.app.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val GodotBlue = Color(0xFF478CBF)
val GDevelopIndigo = Color(0xFF3D4DB7)
val SurfaceCard = Color(0xFFF3F0FA)

private val LightColors = lightColorScheme(
    primary = Color(0xFF5B4BC4),
    secondary = GodotBlue,
    tertiary = Color(0xFFE91E63)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB8AFFF),
    secondary = Color(0xFF7FB4DC),
    tertiary = Color(0xFFFF77A9)
)

@Composable
fun GameDevAcademyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
