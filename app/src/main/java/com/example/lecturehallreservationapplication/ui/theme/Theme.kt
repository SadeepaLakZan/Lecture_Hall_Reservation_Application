package com.example.lecturehallreservationapplication.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Modern Google M3 Emerald / Teal Color Palette
val PrimaryTeal = Color(0xFF00A884)       // Vibrant emerald teal
val PrimaryDarkTeal = Color(0xFF00796B)   // Deep teal accent
val DarkBackground = Color(0xFF111417)    // Rich dark slate
val DarkSurface = Color(0xFF191D21)       // Dark card surface
val DarkSurfaceVariant = Color(0xFF22282F) // Sub-card surface
val DarkOutline = Color(0xFF2F3742)       // Subtle border stroke

val DarkColorScheme = darkColorScheme(
    primary = PrimaryTeal,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF00382E),
    onPrimaryContainer = Color(0xFF80F6D2),
    secondary = Color(0xFF4DB6AC),
    onSecondary = Color(0xFF111417),
    background = DarkBackground,
    onBackground = Color(0xFFF0F4F8),
    surface = DarkSurface,
    onSurface = Color(0xFFF0F4F8),
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = Color(0xFF9EA7B1),
    outline = DarkOutline,
    outlineVariant = Color(0xFF22282E),
    error = Color(0xFFFF5252)
)

val LightColorScheme = lightColorScheme(
    primary = PrimaryDarkTeal,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE0F2F1),
    onPrimaryContainer = Color(0xFF004D40),
    secondary = Color(0xFF00897B),
    onSecondary = Color.White,
    background = Color(0xFFF5F7F8),
    surface = Color.White,
    onSurface = Color(0xFF1A1C1E),
    surfaceVariant = Color(0xFFEDF2F4),
    onSurfaceVariant = Color(0xFF5A6267),
    outline = Color(0xFFCFD8DC),
    outlineVariant = Color(0xFFE2E8F0),
    error = Color(0xFFD32F2F)
)

@Composable
fun LectureHallTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
