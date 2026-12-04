package com.example.pertemuan4

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF3F51B5),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE0E5FF),
    onPrimaryContainer = Color(0xFF001453),
    secondary = Color(0xFF006A6A),
    onSecondary = Color.White,
    tertiary = Color(0xFF7C4DFF),
    background = Color(0xFFF4F6FB),
    onBackground = Color(0xFF1A1C24),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1A1C24),
    surfaceVariant = Color(0xFFE6E9F4),
    onSurfaceVariant = Color(0xFF474B5B)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF8C9EFF),
    onPrimary = Color(0xFF0D1B5E),
    primaryContainer = Color(0xFF283593),
    onPrimaryContainer = Color(0xFFE0E5FF),
    secondary = Color(0xFF4DD0E1),
    onSecondary = Color(0xFF00363D),
    tertiary = Color(0xFFB388FF),
    background = Color(0xFF10131C),
    onBackground = Color(0xFFE5E7F0),
    surface = Color(0xFF1A1E2B),
    onSurface = Color(0xFFE5E7F0),
    surfaceVariant = Color(0xFF272C3D),
    onSurfaceVariant = Color(0xFFB8BDD0)
)

/**
 * Tema Material 3 aplikasi profil yang mendukung pergantian Light Mode dan Dark Mode.
 */
@Composable
fun ProfileTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
