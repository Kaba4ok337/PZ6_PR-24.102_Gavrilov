package ru.practice.compose6

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val LightColors = lightColorScheme(
    primary = Color(0xFF155669),
    onPrimary = Color.White,
    secondary = Color(0xFF67447B),
    tertiary = Color(0xFF805513),
    background = Color(0xFFF1F4F7),
    onBackground = Color(0xFF18252E),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF18252E),
    surfaceVariant = Color(0xFFE3EBF0),
    onSurfaceVariant = Color(0xFF405561),
    outline = Color(0xFF617684),
    outlineVariant = Color(0xFFBACAD4),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFA6DDE8),
    onPrimary = Color(0xFF063643),
    secondary = Color(0xFFE1B7EF),
    tertiary = Color(0xFFF4CA8C),
    background = Color(0xFF101A22),
    onBackground = Color(0xFFE8F1F6),
    surface = Color(0xFF1A2934),
    onSurface = Color(0xFFE8F1F6),
    surfaceVariant = Color(0xFF30424F),
    onSurfaceVariant = Color(0xFFC1D1D8),
    outline = Color(0xFF8DA4B0),
    outlineVariant = Color(0xFF425763),
)

private val PracticeTypography = Typography(
    headlineSmall = TextStyle(
        fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold,
        fontSize = 26.sp, lineHeight = 32.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold,
        fontSize = 22.sp, lineHeight = 28.sp,
    ),
    displaySmall = TextStyle(
        fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold,
        fontSize = 36.sp, lineHeight = 42.sp,
    ),
    bodyLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 15.sp, lineHeight = 22.sp),
)

@Composable
internal fun PracticeTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = PracticeTypography,
        content = content,
    )
}
