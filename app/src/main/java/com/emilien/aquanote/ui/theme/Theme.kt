package com.emilien.aquanote.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = AquaPrimaryLight,
    onPrimary = AquaOnPrimaryDark,
    primaryContainer = AquaPrimaryContainer,
    onPrimaryContainer = AquaOnPrimaryDark,

    secondary = AquaSecondaryLight,
    onSecondary = AquaOnPrimaryDark,
    secondaryContainer = AquaSecondaryContainer,
    onSecondaryContainer = AquaOnPrimaryDark,

    tertiary = AquaTertiaryLight,
    onTertiary = AquaOnPrimaryDark,
    tertiaryContainer = AquaTertiaryContainer,
    onTertiaryContainer = AquaOnPrimaryDark,

    background = AquaBackgroundDark,
    onBackground = AquaOnPrimaryLight,

    surface = AquaSurfaceDark,
    onSurface = AquaOnPrimaryLight,

    error = AquaError,
    onError = AquaOnError,
)

private val LightColorScheme = lightColorScheme(
    primary = AquaPrimary,
    onPrimary = AquaOnPrimaryLight,
    primaryContainer = AquaPrimaryContainer,
    onPrimaryContainer = AquaPrimary,

    secondary = AquaSecondary,
    onSecondary = AquaOnPrimaryLight,
    secondaryContainer = AquaSecondaryContainer,
    onSecondaryContainer = AquaSecondary,

    tertiary = AquaTertiary,
    onTertiary = AquaOnPrimaryDark,
    tertiaryContainer = AquaTertiaryContainer,
    onTertiaryContainer = AquaTertiary,

    background = AquaBackgroundLight,
    onBackground = AquaPrimary,

    surface = Color.White,
    onSurface = AquaPrimary,

    error = AquaError,
    onError = AquaOnError,
)

@Composable
fun AquaNoteTheme(
        darkTheme: Boolean = isSystemInDarkTheme(),
        // Dynamic color is available on Android 12+
        dynamicColor: Boolean = true,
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
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
    )
}