package com.seno.core.presentation.util

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowInsetsControllerCompat

@Composable
actual fun setStatusBarLightIcons(light: Boolean) {
    val view = LocalView.current

    SideEffect {
        val window = (view.context as? Activity)?.window
        if(!view.isInEditMode &&  window != null) {
            WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = !light
        }
    }
}