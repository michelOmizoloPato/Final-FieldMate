package com.fieldmate.app.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Verde,
    onPrimary = Preto,
    secondary = Amarelo,
    onSecondary = Preto,
    tertiary = Vermelho,
    background = Preto,
    onBackground = Branco,
    surface = CinzaCard,
    onSurface = Branco,
    surfaceVariant = CinzaMedio,
    outline = CinzaBorda,
    error = Vermelho
)

@Composable
fun FieldMateTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
