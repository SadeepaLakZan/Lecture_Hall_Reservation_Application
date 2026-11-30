package com.example.lecturehallreservationapplication.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Royal Indigo & Periwinkle Color Palette (Matching Reference Image)
val PrimaryIndigo = Color(0xFF2C347C)        // Deep Royal Indigo / Navy
val PrimaryIndigoLight = Color(0xFF3C4596)   // Light Indigo Container
val SecondaryPeriwinkle = Color(0xFF8A8EC8)  // Soft Periwinkle Accent
val SoftLavenderContainer = Color(0xFFEEF0FC)// Soft Lavender Background Tint

// Light Theme Surface & Outline
val LightBackground = Color(0xFFF7F8FC)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFEEF0FA)
val LightOutline = Color(0xFFE0E3F5)

// Dark Theme Surface & Outline
val DarkBackground = Color(0xFF141731)        // Deep Indigo Dark Background
val DarkSurface = Color(0xFF1E234B)           // Dark Indigo Card Surface
val DarkSurfaceVariant = Color(0xFF272D5C)    // Sub-card Surface
val DarkOutline = Color(0xFF343A6E)

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF7D83E8),               // Soft Indigo Lavender for Dark Mode
    onPrimary = Color.White,
    primaryContainer = Color(0xFF272D5C),
    onPrimaryContainer = Color(0xFFDCDFFF),
    secondary = Color(0xFF9FA3F0),
    onSecondary = Color(0xFF141731),
    background = DarkBackground,
    onBackground = Color(0xFFF2F3FF),
    surface = DarkSurface,
    onSurface = Color(0xFFF2F3FF),
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = Color(0xFFA8ABD6),
    outline = DarkOutline,
    outlineVariant = Color(0xFF22264D),
    error = Color(0xFFFF5252)
)

val LightColorScheme = lightColorScheme(
    primary = PrimaryIndigo,                   // Deep Royal Indigo (#2C347C)
    onPrimary = Color.White,
    primaryContainer = SoftLavenderContainer,
    onPrimaryContainer = PrimaryIndigo,
    secondary = SecondaryPeriwinkle,
    onSecondary = Color.White,
    background = LightBackground,
    onBackground = Color(0xFF181B38),
    surface = LightSurface,
    onSurface = Color(0xFF181B38),
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = Color(0xFF656A8A),
    outline = LightOutline,
    outlineVariant = Color(0xFFE0E3F5),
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
