package com.example.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val EFTacticsColorScheme =
  darkColorScheme(
    primary = NeonGreen,
    onPrimary = LuxuryBlack,
    primaryContainer = LuxurySurfaceHigh,
    onPrimaryContainer = NeonGreenSoft,
    secondary = NeonGold,
    onSecondary = LuxuryBlack,
    secondaryContainer = LuxurySurface,
    onSecondaryContainer = NeonGoldSoft,
    tertiary = NeonCyan,
    background = LuxuryBlack,
    onBackground = TextWhite,
    surface = LuxuryDarkBg,
    onSurface = TextWhite,
    surfaceVariant = LuxuryCardBg,
    onSurfaceVariant = TextGray,
    outline = NeonGreenDark,
    error = Color(0xFFFF5252)
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = true,
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = EFTacticsColorScheme
  val view = LocalView.current
  if (!view.isInEditMode) {
    SideEffect {
      val window = (view.context as Activity).window
      window.statusBarColor = colorScheme.background.toArgb()
      window.navigationBarColor = colorScheme.background.toArgb()
      WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
      WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = false
    }
  }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}

