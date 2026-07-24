package com.example.ui.theme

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

private val LightColorScheme = lightColorScheme(
    primary = TradieGreenPrimary,
    onPrimary = Color.White,
    primaryContainer = TradieGreenContainer,
    onPrimaryContainer = TradieGreenPrimary,
    secondary = TradieAmberSecondary,
    onSecondary = Color.White,
    secondaryContainer = TradieAmberContainer,
    onSecondaryContainer = Color(0xFF78350F),
    tertiary = TradieBlueInfo,
    onTertiary = Color.White,
    tertiaryContainer = TradieBlueContainer,
    onTertiaryContainer = Color(0xFF1E3A8A),
    error = TradieRedError,
    onError = Color.White,
    errorContainer = TradieRedContainer,
    onErrorContainer = Color(0xFF991B1B),
    background = TradieBackgroundLight,
    onBackground = TradieOnSurfaceDark,
    surface = TradieSurfaceLight,
    onSurface = TradieOnSurfaceDark,
    surfaceVariant = TradieSurfaceVariant,
    onSurfaceVariant = Color(0xFF334155),
    outline = TradieOutlineBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF81C784),
    onPrimary = Color(0xFF003816),
    primaryContainer = Color(0xFF1B4D3E),
    onPrimaryContainer = Color(0xFFA5D6A7),
    secondary = Color(0xFFFBBF24),
    onSecondary = Color(0xFF451A03),
    secondaryContainer = Color(0xFF78350F),
    onSecondaryContainer = Color(0xFFFDE68A),
    tertiary = Color(0xFF93C5FD),
    onTertiary = Color(0xFF1E3A8A),
    background = Color(0xFF0F172A),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF1E293B),
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF334155),
    onSurfaceVariant = Color(0xFFCBD5E1),
    outline = Color(0xFF475569)
)

@Composable
fun TradieTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Set false to maintain TRADIE explicit brand styling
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
