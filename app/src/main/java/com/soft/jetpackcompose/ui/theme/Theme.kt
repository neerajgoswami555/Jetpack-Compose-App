package com.soft.jetpackcompose.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// Sky blue theme, light and dark. Change the colours here to restyle the whole app.
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF8FCDFF),
    onPrimary = Color(0xFF00344F),
    primaryContainer = Color(0xFF0B5A8A),
    onPrimaryContainer = Color(0xFFD0E8FF),
    secondary = Color(0xFFB8C9DA),
    secondaryContainer = Color(0xFF34485C),
    onSecondaryContainer = Color(0xFFD4E5F7),
    tertiary = Color(0xFFA9C7FF),
    background = Color(0xFF0E141A),
    surface = Color(0xFF0E141A),
    surfaceContainer = Color(0xFF18212A),
    surfaceContainerHigh = Color(0xFF212B36)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF0A66B0),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF87CEFA),
    onPrimaryContainer = Color(0xFF00213A),
    secondary = Color(0xFF4F6272),
    secondaryContainer = Color(0xFFD2E8FB),
    onSecondaryContainer = Color(0xFF0B1D2C),
    tertiary = Color(0xFF3A5BA9),
    background = Color(0xFFF6FBFF),
    surface = Color(0xFFF6FBFF),
    surfaceContainer = Color(0xFFE8F4FD),
    surfaceContainerHigh = Color(0xFFDFEFFC)
)

@Composable
fun MyAppTheme(
    // Follows the phone's light/dark setting
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color (Android 12+) takes colours from the wallpaper. Off, so the colours above are used.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}