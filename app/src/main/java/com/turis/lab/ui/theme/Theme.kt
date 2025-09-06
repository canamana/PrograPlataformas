package com.turis.lab.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val Light = lightColorScheme()
private val Dark = darkColorScheme()

@Composable
fun AppTheme(useDynamic: Boolean = true, content: @Composable () -> Unit) {
    val ctx = LocalContext.current
    val scheme =
        if (useDynamic && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (isSystemInDarkTheme()) dynamicDarkColorScheme(ctx)
            else dynamicLightColorScheme(ctx)
        } else {
            if (isSystemInDarkTheme()) Dark else Light
        }
    MaterialTheme(colorScheme = scheme, typography = Typography, content = content)
}
