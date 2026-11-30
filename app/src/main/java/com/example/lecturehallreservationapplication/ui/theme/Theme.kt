package com.example.lecturehallreservationapplication.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Official Brand Palette Extracted from Logo Image
val BrandNavy = Color(0xFF082042)          // Deep Navy Blue from "Lecture Hall" & Logo
val BrandOrange = Color(0xFFFF7A00)        // Vibrant Warm Orange from "Reservation" & Arc Swoosh
val SoftIceBlue = Color(0xFFE8F2FC)        // Light Ice Blue Tint for Cards & Badges

// Light Theme Colors
val LightBackground = Color(0xFFF8FAFC)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFEEF4FA)
val LightOutline = Color(0xFFD6E4F0)

// Dark Theme Colors
val DarkBackground = Color(0xFF061224)
val DarkSurface = Color(0xFF0E223D)
val DarkSurfaceVariant = Color(0xFF162D4E)
val DarkOutline = Color(0xFF223E66)

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF4C8EFF),              // Lighter Navy Accent for Dark Mode Contrast
    onPrimary = Color.White,
    primaryContainer = Color(0xFF0E223D),
    onPrimaryContainer = Color(0xFFD0E3FF),
    secondary = BrandOrange,                  // Vibrant Orange Accent
    onSecondary = Color.White,
    background = DarkBackground,
    onBackground = Color(0xFFF0F6FF),
    surface = DarkSurface,
    onSurface = Color(0xFFF0F6FF),
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = Color(0xFF94A8C7),
    outline = DarkOutline,
    outlineVariant = Color(0xFF183359),
    error = Color(0xFFFF5252)
)

val LightColorScheme = lightColorScheme(
    primary = BrandNavy,                       // Deep Navy Blue (#082042)
    onPrimary = Color.White,
    primaryContainer = SoftIceBlue,
    onPrimaryContainer = BrandNavy,
    secondary = BrandOrange,                   // Vibrant Orange Accent (#FF7A00)
    onSecondary = Color.White,
    background = LightBackground,
    onBackground = Color(0xFF0B192C),
    surface = LightSurface,
    onSurface = Color(0xFF0B192C),
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = Color(0xFF4A607A),
    outline = LightOutline,
    outlineVariant = Color(0xFFD6E4F0),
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
