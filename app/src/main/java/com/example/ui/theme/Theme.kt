package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val VazirmatnFontFamily = FontFamily(
    Font(R.font.vazirmatn_light, FontWeight.Light),
    Font(R.font.vazirmatn, FontWeight.Normal),
    Font(R.font.vazirmatn_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_bold, FontWeight.Bold),
    Font(R.font.vazirmatn_black, FontWeight.Black)
)

val BrandLime = Color(0xFFD3F36A)
val BrandLimeDarkCard = Color(0xFF65A30D)
val BrandLimeActiveDark = Color(0xFFA3E635)
val BrandDark = Color(0xFF1A1A1A)
val BrandGray = Color(0xFFF3F4F6)
val BrandSurface = Color(0xFFFFFFFF)

val DarkBg = Color(0xFF030712)
val DarkCard = Color(0xFF111827)
val DarkSurfaceElevated = Color(0xFF1F2937)
val DarkZincCard = Color(0xFF18181B)
val MetronomeDarkDeck = Color(0xFF1E1F24)

val RoseAccent = Color(0xFFF43F5E)
val Rose600 = Color(0xFFE11D48)
val AmberAccent = Color(0xFFF59E0B)
val EmeraldAccent = Color(0xFF10B981)
val SkyAccent = Color(0xFF0EA5E9)
val IndigoAccent = Color(0xFF6366F1)
val VioletAccent = Color(0xFF8B5CF6)
val TealAccent = Color(0xFF14B8A6)

@Immutable
data class KoronosoriPalette(
    val isDark: Boolean,
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val cardBorder: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val selectorCardBg: Color,
    val selectorCardText: Color,
    val selectorDropdownBg: Color,
    val limeAccent: Color,
    val navBarBg: Color
)

val LightPalette = KoronosoriPalette(
    isDark = false,
    background = BrandGray,
    surface = BrandSurface,
    surfaceVariant = Color(0xFFF9FAFB),
    cardBorder = Color(0x0F000000),
    textPrimary = BrandDark,
    textSecondary = Color(0xB31A1A1A),
    textMuted = Color(0x661A1A1A),
    selectorCardBg = BrandLime,
    selectorCardText = Color(0xD91A1A1A),
    selectorDropdownBg = Color(0xFFFFFFFF),
    limeAccent = BrandLime,
    navBarBg = Color(0xFFFFFFFF)
)

val DarkPalette = KoronosoriPalette(
    isDark = true,
    background = DarkBg,
    surface = DarkCard,
    surfaceVariant = DarkSurfaceElevated,
    cardBorder = Color(0x1AFFFFFF),
    textPrimary = Color.White,
    textSecondary = Color(0xFFD1D5DB),
    textMuted = Color(0xFF9CA3AF),
    selectorCardBg = BrandLimeDarkCard,
    selectorCardText = Color(0xFFECFCCB),
    selectorDropdownBg = Color(0xFF111827),
    limeAccent = BrandLimeActiveDark,
    navBarBg = Color(0xFF030712)
)

val LocalKoronosoriPalette = staticCompositionLocalOf { LightPalette }

private val LightM3ColorScheme = lightColorScheme(
    primary = BrandDark,
    onPrimary = Color.White,
    primaryContainer = BrandLime,
    onPrimaryContainer = BrandDark,
    secondary = Rose600,
    onSecondary = Color.White,
    background = BrandGray,
    onBackground = BrandDark,
    surface = BrandSurface,
    onSurface = BrandDark,
    surfaceVariant = Color(0xFFE5E7EB),
    onSurfaceVariant = Color(0xFF4B5563)
)

private val DarkM3ColorScheme = darkColorScheme(
    primary = BrandLimeActiveDark,
    onPrimary = BrandDark,
    primaryContainer = BrandLimeDarkCard,
    onPrimaryContainer = Color.White,
    secondary = RoseAccent,
    onSecondary = Color.White,
    background = DarkBg,
    onBackground = Color.White,
    surface = DarkCard,
    onSurface = Color.White,
    surfaceVariant = DarkSurfaceElevated,
    onSurfaceVariant = Color(0xFF9CA3AF)
)

val KoronosoriTypography = Typography(
    displayLarge = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Black, fontSize = 36.sp),
    displayMedium = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Black, fontSize = 30.sp),
    displaySmall = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Bold, fontSize = 26.sp),
    headlineLarge = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Black, fontSize = 26.sp),
    headlineMedium = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Black, fontSize = 24.sp),
    headlineSmall = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Bold, fontSize = 20.sp),
    titleLarge = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Black, fontSize = 20.sp),
    titleMedium = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp),
    titleSmall = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Bold, fontSize = 14.sp),
    bodyLarge = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Medium, fontSize = 15.sp),
    bodyMedium = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Normal, fontSize = 13.sp),
    bodySmall = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Normal, fontSize = 12.sp),
    labelLarge = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Bold, fontSize = 14.sp),
    labelMedium = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Bold, fontSize = 11.sp),
    labelSmall = TextStyle(fontFamily = VazirmatnFontFamily, fontWeight = FontWeight.Bold, fontSize = 10.sp)
)

@Composable
fun KoronosoriTheme(
    darkMode: Boolean,
    content: @Composable () -> Unit
) {
    val palette = if (darkMode) DarkPalette else LightPalette
    val colorScheme = if (darkMode) DarkM3ColorScheme else LightM3ColorScheme

    CompositionLocalProvider(LocalKoronosoriPalette provides palette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = KoronosoriTypography,
            content = content
        )
    }
}
