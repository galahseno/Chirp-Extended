package com.seno.chirp

import androidx.compose.ui.window.TrayState
import com.seno.chirp.windows.WindowState
import com.seno.core.domain.preferences.ThemePreference

data class ApplicationState(
    val windows: List<WindowState> = listOf(WindowState()),
    val themePreference: ThemePreference = ThemePreference.SYSTEM,
    val trayState: TrayState = TrayState()
)