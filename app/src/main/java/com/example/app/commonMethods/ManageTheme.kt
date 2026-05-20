package com.example.app.commonMethods

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun appTextColor(): Color {
    return if (isSystemInDarkTheme()) {
        Color.Black
    } else {
        Color.Black
    }
}