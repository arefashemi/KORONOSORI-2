package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import android.view.SoundEffectConstants
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.model.AppView
import com.example.model.NotationSystem
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandLime
import com.example.ui.theme.LocalKoronosoriPalette
import com.example.ui.theme.RoseAccent
import com.example.ui.theme.VazirmatnFontFamily

@Composable
fun Modifier.clickableWithSound(
    enabled: Boolean = true,
    onClick: () -> Unit
): Modifier {
    val view = LocalView.current
    return this.clickable(enabled = enabled) {
        view.playSoundEffect(SoundEffectConstants.CLICK)
        onClick()
    }
}

@Composable
fun rememberClickSound(): () -> Unit {
    val view = LocalView.current
    return remember(view) {
        { view.playSoundEffect(SoundEffectConstants.CLICK) }
    }
}

@Composable
fun SplashScreenOverlay(
    visible: Boolean,
    appVersion: String,
    onDismiss: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val progress = remember { Animatable(0f) }

    LaunchedEffect(visible) {
        if (visible) {
            progress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 950, easing = FastOutSlowInEasing)
            )
        }
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(150)),
        exit = fadeOut(tween(220))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(palette.background)
                .clickable(onClick = onDismiss)
                .padding(28.dp)
                .testTag("splash_overlay")
        ) {
            // Lightweight ambient brand glow (zero GPU blur pass)
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(y = (-60).dp)
                    .size(280.dp)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                BrandLime.copy(alpha = if (palette.isDark) 0.16f else 0.32f),
                                Color.Transparent
                            )
                        ),
                        CircleShape
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    modifier = Modifier.size(84.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = BrandLime,
                    shadowElevation = if (palette.isDark) 0.dp else 12.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.MusicNote,
                            contentDescription = "Koronosori Logo",
                            tint = BrandDark,
                            modifier = Modifier.size(44.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "کُرنوسُری",
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 34.sp,
                    color = palette.textPrimary
                )

                Text(
                    text = "محاسبه درجات گام موسیقی ایرانی",
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 14.sp,
                    color = palette.textSecondary
                )

                Surface(
                    shape = CircleShape,
                    color = if (palette.isDark) Color.White.copy(alpha = 0.08f) else BrandDark.copy(alpha = 0.06f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .background(BrandLime, CircleShape)
                        )
                        Text(
                            text = "روایت عدد و نغمه",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = if (palette.isDark) Color(0xFFBEF264) else BrandDark.copy(alpha = 0.65f)
                        )
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .background(BrandLime, CircleShape)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .widthIn(max = 280.dp)
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape)
                        .background(
                            if (palette.isDark) Color.White.copy(alpha = 0.1f) else BrandDark.copy(alpha = 0.1f)
                        )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress.value)
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(BrandLime)
                    )
                }

                Text(
                    text = "نسخه $appVersion",
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                    color = palette.textMuted
                )
            }
        }
    }
}

@Composable
fun TopHeaderBar(
    lang: AppLanguage,
    notation: NotationSystem,
    darkMode: Boolean,
    isTipsActive: Boolean,
    onToggleLang: () -> Unit,
    onToggleNotation: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onToggleTips: () -> Unit,
    onLogoClick: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val strings = AppStrings.forLang(lang)

    // Keep header layout identical to dir="ltr" in original app
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left Capsule Controls
            Surface(
                shape = CircleShape,
                color = palette.surface,
                border = BorderStroke(
                    1.dp,
                    if (palette.isDark) Color(0xFF374151) else Color(0xFFE5E7EB)
                ),
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickableWithSound(onClick = onToggleLang)
                            .padding(horizontal = 6.dp, vertical = 6.dp)
                            .testTag("lang_toggle_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (lang == AppLanguage.FA) "EN" else "FA",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 11.sp,
                            color = palette.textPrimary
                        )
                    }

                    HeaderDivider()

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickableWithSound(onClick = onToggleNotation)
                            .padding(horizontal = 6.dp, vertical = 6.dp)
                            .testTag("notation_toggle_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = when (notation) {
                                NotationSystem.SOLFEGE -> if (lang == AppLanguage.FA) "دو ر می" else "Do Re Mi"
                                NotationSystem.ALPHABET -> "A B C"
                            },
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 11.sp,
                            color = palette.textPrimary,
                            maxLines = 1
                        )
                    }

                    HeaderDivider()

                    val clickSound = rememberClickSound()

                    IconButton(
                        onClick = {
                            clickSound()
                            onToggleDarkMode()
                        },
                        modifier = Modifier
                            .size(34.dp)
                            .testTag("theme_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (darkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                            contentDescription = if (darkMode) "Light mode" else "Dark mode",
                            tint = palette.textPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            clickSound()
                            onToggleTips()
                        },
                        modifier = Modifier
                            .size(34.dp)
                            .testTag("tips_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (isTipsActive) Icons.Filled.Lightbulb else Icons.Outlined.Lightbulb,
                            contentDescription = "Tips and Tricks",
                            tint = if (isTipsActive) AmberAccent else palette.textPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // Right App Title & Slogan
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickableWithSound(onClick = onLogoClick)
                    .padding(horizontal = 4.dp, vertical = 2.dp)
                    .testTag("app_logo_button")
            ) {
                Text(
                    text = strings.appTitle,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 22.sp,
                    color = palette.textPrimary,
                    lineHeight = 24.sp
                )
                Text(
                    text = strings.appSlogan,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp,
                    color = palette.textMuted,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun HeaderDivider() {
    val palette = LocalKoronosoriPalette.current
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(14.dp)
            .background(
                if (palette.isDark) Color.White.copy(alpha = 0.15f)
                else BrandDark.copy(alpha = 0.15f)
            )
    )
}

@Composable
fun KoronosoriBottomNavBar(
    lang: AppLanguage,
    currentView: AppView,
    favoritesCount: Int,
    onSelectView: (AppView) -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val strings = AppStrings.forLang(lang)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = palette.navBarBg,
        shadowElevation = 12.dp,
        border = BorderStroke(1.dp, palette.cardBorder)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding(),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomTabItem(
                    label = strings.calculatorTab,
                    selected = currentView == AppView.HOME,
                    activeIcon = Icons.Filled.Calculate,
                    inactiveIcon = Icons.Outlined.Calculate,
                    badgeCount = 0,
                    tag = "nav_calculator",
                    onClick = { onSelectView(AppView.HOME) }
                )
                BottomTabItem(
                    label = strings.favoritesTab,
                    selected = currentView == AppView.FAVORITES,
                    activeIcon = Icons.Filled.Star,
                    inactiveIcon = Icons.Outlined.StarBorder,
                    badgeCount = favoritesCount,
                    tag = "nav_favorites",
                    onClick = { onSelectView(AppView.FAVORITES) }
                )
                BottomTabItem(
                    label = strings.metronomeTab,
                    selected = currentView == AppView.METRONOME,
                    activeIcon = Icons.Filled.Timer,
                    inactiveIcon = Icons.Outlined.Timer,
                    badgeCount = 0,
                    tag = "nav_metronome",
                    onClick = { onSelectView(AppView.METRONOME) }
                )
                BottomTabItem(
                    label = strings.vaziriTab,
                    selected = currentView == AppView.INFO_HUB,
                    activeIcon = Icons.Filled.MenuBook,
                    inactiveIcon = Icons.Outlined.MenuBook,
                    badgeCount = 0,
                    tag = "nav_about",
                    onClick = { onSelectView(AppView.INFO_HUB) }
                )
            }
        }
    }
}

@Composable
private fun BottomTabItem(
    label: String,
    selected: Boolean,
    activeIcon: ImageVector,
    inactiveIcon: ImageVector,
    badgeCount: Int,
    tag: String,
    onClick: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current

    Column(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(16.dp))
            .clickableWithSound(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 4.dp)
            .testTag(tag),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(contentAlignment = Alignment.Center) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (selected) palette.limeAccent else Color.Transparent)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (selected) activeIcon else inactiveIcon,
                    contentDescription = label,
                    tint = if (selected) BrandDark else palette.textMuted,
                    modifier = Modifier.size(20.dp)
                )
            }

            if (badgeCount > 0) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 4.dp, y = (-3).dp)
                        .clip(CircleShape)
                        .background(RoseAccent)
                        .padding(horizontal = 5.dp, vertical = 1.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = badgeCount.toString(),
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 9.sp,
                        color = Color.White,
                        lineHeight = 11.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = label,
            fontFamily = VazirmatnFontFamily,
            fontWeight = if (selected) FontWeight.Black else FontWeight.Bold,
            fontSize = 10.sp,
            color = if (selected) palette.textPrimary else palette.textMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
