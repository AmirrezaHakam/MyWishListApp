package com.example.mywishlistapp.ui.theme

import android.app.Activity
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

private val DarkColorScheme = darkColorScheme(
    primary = OliveDrab,
    secondary = EarthYellow,
    tertiary = TigerEye,
    background = DarkGreen,
    surface = DarkGreen,
    onPrimary = Cornsilk,
    onSecondary = DarkGreen,
    onTertiary = Cornsilk,
    onBackground = Cornsilk,
    onSurface = Cornsilk,
    surfaceVariant = DarkGreen,
    onSurfaceVariant = Cornsilk,
    outline = EarthYellow
)

private val LightColorScheme = lightColorScheme(
    primary = OliveDrab,
    secondary = EarthYellow,
    tertiary = TigerEye,
    background = Cornsilk,
    surface = Cornsilk,
    onPrimary = Cornsilk,
    onSecondary = DarkGreen,
    onTertiary = Cornsilk,
    onBackground = DarkGreen,
    onSurface = DarkGreen,
    surfaceVariant = Cornsilk,
    onSurfaceVariant = TigerEye,
    outline = EarthYellow
)

@Composable
fun MyWishListAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    // Disabling by default to ensure the custom palette is used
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
