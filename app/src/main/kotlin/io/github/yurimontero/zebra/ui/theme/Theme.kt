package io.github.yurimontero.zebra.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.materialkolor.rememberDynamicColorScheme

@Composable
fun ZebraTheme(
    seed: Color = Color(0xff1f3b4d),
    content: @Composable () -> Unit
) {

    val systemIsDark = isSystemInDarkTheme()
    val colorScheme = rememberDynamicColorScheme(seedColor = seed, isDark = systemIsDark)

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
