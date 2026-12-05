package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.LibraryMusic
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.model.InfoSubTab
import com.example.ui.components.clickableWithSound
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandLime
import com.example.ui.theme.LocalKoronosoriPalette
import com.example.ui.theme.VazirmatnFontFamily

@Composable
fun InfoHubScreen(
    lang: AppLanguage,
    appVersion: String,
    activeTab: InfoSubTab,
    onSelectTab: (InfoSubTab) -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val strings = AppStrings.forLang(lang)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Segmented Sub-Navigation Tabs
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = CircleShape,
            color = palette.surface,
            border = BorderStroke(1.dp, if (palette.isDark) Color(0xFF1F2937) else Color(0xFFE5E7EB)),
            shadowElevation = 2.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                InfoSubTabButton(
                    modifier = Modifier.weight(1f),
                    label = strings.aboutLink,
                    icon = Icons.Outlined.Groups,
                    selected = activeTab == InfoSubTab.ABOUT,
                    tag = "info_tab_about",
                    onClick = { onSelectTab(InfoSubTab.ABOUT) }
                )
                InfoSubTabButton(
                    modifier = Modifier.weight(1f),
                    label = strings.vaziriLink,
                    icon = Icons.Outlined.LibraryMusic,
                    selected = activeTab == InfoSubTab.VAZIRI,
                    tag = "info_tab_vaziri",
                    onClick = { onSelectTab(InfoSubTab.VAZIRI) }
                )
                InfoSubTabButton(
                    modifier = Modifier.weight(1f),
                    label = if (lang == AppLanguage.FA) "نسخه‌ها" else "Changelog",
                    icon = Icons.Outlined.LocalOffer,
                    selected = activeTab == InfoSubTab.CHANGELOG,
                    tag = "info_tab_changelog",
                    onClick = { onSelectTab(InfoSubTab.CHANGELOG) }
                )
            }
        }

        when (activeTab) {
            InfoSubTab.ABOUT -> AboutSubTab(lang = lang)
            InfoSubTab.VAZIRI -> VaziriSubTab(lang = lang)
            InfoSubTab.CHANGELOG -> ChangelogSubTab(lang = lang, appVersion = appVersion)
        }
    }
}

@Composable
private fun InfoSubTabButton(
    modifier: Modifier = Modifier,
    label: String,
    icon: ImageVector,
    selected: Boolean,
    tag: String,
    onClick: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(if (selected) palette.limeAccent else Color.Transparent)
            .clickableWithSound(onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 6.dp)
            .testTag(tag),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) BrandDark else palette.textMuted,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = label,
                fontFamily = VazirmatnFontFamily,
                fontWeight = if (selected) FontWeight.Black else FontWeight.Bold,
                fontSize = 11.sp,
                color = if (selected) BrandDark else palette.textMuted,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun AboutSubTab(lang: AppLanguage) {
    val palette = LocalKoronosoriPalette.current
    val strings = AppStrings.forLang(lang)
    val context = LocalContext.current
    val paragraphs = strings.aboutDesc.split("\n").filter { it.isNotBlank() }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, if (palette.isDark) Color(0xFF1F2937) else Color(0xFFE5E7EB)),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = strings.aboutTitle,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp,
                    color = palette.textPrimary
                )
                Surface(
                    shape = CircleShape,
                    color = palette.surfaceVariant,
                    border = BorderStroke(1.dp, palette.cardBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(modifier = Modifier.size(6.dp).background(BrandLime, CircleShape))
                        Text(
                            text = if (lang == AppLanguage.FA) "روایتی از عدد و نغمه در موسیقی دستگاهی ایران" else "Mathematics & Melody in Persian Dastgahs",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = palette.textSecondary
                        )
                        Box(modifier = Modifier.size(6.dp).background(BrandLime, CircleShape))
                    }
                }
            }

            HorizontalDivider(color = palette.cardBorder)

            paragraphs.forEachIndexed { idx, p ->
                val cleanText = if (p.startsWith("• ")) p.substring(2) else p
                val isSupervisor = cleanText.contains("@arefashemi")
                val isAi = cleanText.contains("هوش مصنوعی") || cleanText.contains("Artificial Intelligence")
                val isAppreciation = cleanText.contains("فاضل مستخدمین") || cleanText.contains("Fazel")
                val isHistorical = cleanText.contains("علینقی") || cleanText.contains("Vaziri")

                when {
                    isSupervisor -> {
                        val supervisorName = cleanText.replace("@arefashemi", "").trim()
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (palette.isDark) Color(0xFF1A2510) else Color(0xFFF3FCE0),
                            border = BorderStroke(1.dp, BrandLime.copy(alpha = 0.55f))
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Surface(
                                        modifier = Modifier.size(26.dp),
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (palette.isDark) Color.White else BrandDark
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = "✓",
                                                color = if (palette.isDark) BrandDark else Color.White,
                                                fontWeight = FontWeight.Black,
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                    Text(
                                        text = supervisorName,
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.5.sp,
                                        color = palette.textPrimary,
                                        modifier = Modifier.weight(1f)
                                    )
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (palette.isDark) Color(0xFF172554) else Color(0xFFEFF6FF),
                                            border = BorderStroke(1.dp, Color(0xFF3B82F6).copy(alpha = 0.25f))
                                        ) {
                                            Text(
                                                text = "@arefashemi",
                                                fontFamily = VazirmatnFontFamily,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 11.sp,
                                                color = if (palette.isDark) Color(0xFF93C5FD) else Color(0xFF1D4ED8),
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                            )
                                        }
                                    }
                                    SocialLinkChip(
                                        label = "Telegram",
                                        icon = Icons.AutoMirrored.Filled.Send,
                                        bg = if (palette.isDark) Color(0xFF172554) else Color(0xFFEFF6FF),
                                        textColor = if (palette.isDark) Color(0xFF60A5FA) else Color(0xFF2563EB)
                                    ) {
                                        openExternalUrl(context, "https://t.me/arefashemi")
                                    }
                                    SocialLinkChip(
                                        label = "Instagram",
                                        icon = Icons.Outlined.PhotoCamera,
                                        bg = if (palette.isDark) Color(0xFF500724) else Color(0xFFFDF2F8),
                                        textColor = if (palette.isDark) Color(0xFFF472B6) else Color(0xFFDB2777)
                                    ) {
                                        openExternalUrl(context, "https://instagram.com/arefashemi")
                                    }
                                }
                            }
                        }
                    }

                    isAi -> {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = palette.surfaceVariant,
                            border = BorderStroke(1.dp, palette.cardBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(
                                    modifier = Modifier.size(28.dp),
                                    shape = RoundedCornerShape(9.dp),
                                    color = if (palette.isDark) Color(0x4D581C87) else Color(0xFFF3E8FF)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = "✨", fontSize = 12.sp)
                                    }
                                }
                                Text(
                                    text = cleanText,
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 12.5.sp,
                                    lineHeight = 20.sp,
                                    color = palette.textSecondary
                                )
                            }
                        }
                    }

                    idx == 0 -> {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.Transparent,
                            border = BorderStroke(1.dp, palette.cardBorder)
                        ) {
                            Column(
                                modifier = Modifier
                                    .background(
                                        Brush.linearGradient(
                                            listOf(
                                                palette.surface,
                                                BrandLime.copy(alpha = 0.12f)
                                            )
                                        )
                                    )
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(modifier = Modifier.size(8.dp).background(BrandLime, CircleShape))
                                    Text(
                                        text = if (lang == AppLanguage.FA) "هویت و رسالت" else "Identity & Mission",
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 12.5.sp,
                                        color = palette.textPrimary
                                    )
                                }
                                Text(
                                    text = cleanText,
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 12.5.sp,
                                    lineHeight = 21.sp,
                                    color = palette.textSecondary
                                )
                            }
                        }
                    }

                    isAppreciation -> {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (palette.isDark) Color(0x33451A03) else Color(0xB3FFFBEB),
                            border = BorderStroke(1.dp, Color(0x4DF59E0B))
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "🌱 " + if (lang == AppLanguage.FA) "قدردانی و پیشینه" else "Acknowledgments & Origins",
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = if (palette.isDark) Color(0xFFFCD34D) else Color(0xFF92400E)
                                )
                                Text(
                                    text = cleanText,
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 12.5.sp,
                                    lineHeight = 21.sp,
                                    color = if (palette.isDark) Color(0xE6FDE68A) else Color(0xFF451A03)
                                )
                            }
                        }
                    }

                    isHistorical -> {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = palette.surfaceVariant,
                            border = BorderStroke(1.dp, palette.cardBorder)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "🎻 " + if (lang == AppLanguage.FA) "الهام از مکتب وزیری" else "Inspired by Vaziri’s School",
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = if (palette.isDark) Color(0xFFBEF264) else BrandDark
                                )
                                Text(
                                    text = cleanText,
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 12.5.sp,
                                    lineHeight = 21.sp,
                                    color = palette.textSecondary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SocialLinkChip(
    label: String,
    icon: ImageVector,
    bg: Color,
    textColor: Color,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = bg,
        border = BorderStroke(1.dp, textColor.copy(alpha = 0.25f)),
        modifier = Modifier.clickableWithSound(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(13.dp)
            )
            Text(
                text = label,
                fontFamily = VazirmatnFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                color = textColor,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun VaziriSubTab(lang: AppLanguage) {
    val palette = LocalKoronosoriPalette.current
    val strings = AppStrings.forLang(lang)

    val pillars = if (lang == AppLanguage.FA) {
        listOf(
            "۱" to ("تئوری ۲۴ ربع‌پرده‌ای و ابداع سُری و کُرُن" to "تقسیم علمی گام به ۲۴ ربع‌پرده مساوی و ابداع دو نشانه بنیادین «سُری» و «کُرُن» که امروزه استاندارد رسمی نت‌نویسی موسیقی ایرانی است."),
            "۲" to ("نت‌نویسی ردیف و متدهای آموزشی" to "مکتوب‌سازی ردیف بر حامل و تألیف نخستین کتاب‌های متدولوژی تخصصی از جمله دستور تار، دستور ویولن و موسیقی نظری."),
            "۳" to ("ورود هارمونی و ارکستراسیون ایرانی" to "فرموله‌کردن اصول آکوردشناسی و چندصدایی برای نغمه‌های ایرانی و تدوین کتاب «آرمنی (هارمونی) موسیقی ایران»."),
            "۴" to ("نهادسازی و مدرسه عالی موسیقی (۱۳۰۲)" to "بنیان‌گذاری اولین مدرسه آکادمیک موسیقی در ایران و پرورش برجسته‌ترین اساتید نسل بعد نظیر روح‌الله خالقی و ابوالحسن صبا.")
        )
    } else {
        listOf(
            "1" to ("24 Quarter-Tone Theory & Sori/Koron" to "Scientific division of the octave into 24 equal quarter-tones and invention of the Sori and Koron accidentals, the standard for modern Persian notation."),
            "2" to ("Radif Notation & Method Books" to "Transcribing the oral Radif onto Western staff notation and authoring foundational method books for Tar, Violin, and Music Theory."),
            "3" to ("Persian Harmony & Orchestration" to "Formulating chordal and polyphonic principles tailored to Persian melodies and writing the treatise on Iranian Harmony."),
            "4" to ("High School of Music (1923)" to "Founding Iran's first academic music conservatory and mentoring masters of the next generation such as Ruhollah Khaleqi and Abolhassan Saba.")
        )
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, if (palette.isDark) Color(0xFF1F2937) else Color(0xFFE5E7EB)),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = strings.vaziriTitle,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 19.sp,
                    color = palette.textPrimary
                )
                Text(
                    text = if (lang == AppLanguage.FA) "۱۲۶۵ – ۱۳۵۸ خورشیدی | بنیان‌گذار تئوری نوین موسیقی ایران" else "1887 – 1979 | Pioneer of Modern Persian Music Theory",
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp,
                    color = palette.textMuted,
                    textAlign = TextAlign.Center
                )
            }

            HorizontalDivider(color = palette.cardBorder)

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = BrandLime.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, BrandLime.copy(alpha = 0.35f))
            ) {
                Text(
                    text = if (lang == AppLanguage.FA) {
                        "کلنل علینقی وزیری نخستین موسیقی‌دانی بود که با تحصیلات رسمی در اروپا، ساختار موسیقی سنتی ایران را از حالت سینه به سینه به دانشی مدون، آکادمیک و علمی تبدیل کرد."
                    } else {
                        "Colonel Alinaqi Vaziri was the first Iranian musician with formal European conservatory training who transformed Persian classical music from oral tradition into a codified, scientific discipline."
                    },
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.5.sp,
                    lineHeight = 20.sp,
                    color = if (palette.isDark) Color(0xFFD9F99D) else BrandDark,
                    modifier = Modifier.padding(12.dp)
                )
            }

            pillars.forEach { (num, pair) ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = palette.surfaceVariant,
                    border = BorderStroke(1.dp, palette.cardBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(22.dp),
                                shape = RoundedCornerShape(6.dp),
                                color = if (palette.isDark) Color.White else BrandDark
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = num,
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 10.sp,
                                        color = if (palette.isDark) BrandDark else Color.White
                                    )
                                }
                            }
                            Text(
                                text = pair.first,
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 12.5.sp,
                                color = palette.textPrimary
                            )
                        }
                        Text(
                            text = pair.second,
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Normal,
                            fontSize = 12.sp,
                            lineHeight = 19.sp,
                            color = palette.textSecondary,
                            modifier = Modifier.padding(start = 30.dp)
                        )
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = BrandLime.copy(alpha = 0.25f),
                border = BorderStroke(1.dp, BrandLime.copy(alpha = 0.5f))
            ) {
                Text(
                    text = if (lang == AppLanguage.FA) {
                        "این برنامه با آمیختن فناوری روز و موسیقی اصیل ایرانی، ادای احترامی است به روح بلند این استاد فرزانه."
                    } else {
                        "By uniting modern technology with authentic Iranian classical music, this app pays tribute to the enduring legacy of this great master."
                    },
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    lineHeight = 19.sp,
                    color = if (palette.isDark) Color(0xFFECFCCB) else BrandDark,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
private fun ChangelogSubTab(lang: AppLanguage, appVersion: String) {
    val palette = LocalKoronosoriPalette.current

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, if (palette.isDark) Color(0xFF1F2937) else Color(0xFFE5E7EB)),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = BrandLime.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, BrandLime.copy(alpha = 0.35f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = if (lang == AppLanguage.FA) "نسخه فعال و پایدار نرم‌افزار" else "Active Stable Version",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            color = palette.textSecondary
                        )
                        Text(
                            text = "v$appVersion",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 20.sp,
                            color = palette.textPrimary
                        )
                    }

                    Surface(
                        shape = CircleShape,
                        color = if (palette.isDark) Color.White else BrandDark
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(modifier = Modifier.size(7.dp).background(BrandLime, CircleShape))
                            Text(
                                text = if (lang == AppLanguage.FA) "به‌روز و پایدار" else "Up to Date",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 10.5.sp,
                                color = if (palette.isDark) BrandDark else Color.White
                            )
                        }
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(modifier = Modifier.size(8.dp).background(BrandLime, CircleShape))
                Text(
                    text = if (lang == AppLanguage.FA) "تاریخچه انتشار و بهینه‌سازی‌ها:" else "Release History:",
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 12.sp,
                    color = palette.textSecondary
                )
            }

            AppStrings.changelogEntries.forEach { entry ->
                val isActive = entry.version == appVersion
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (isActive) BrandLime.copy(alpha = 0.12f) else palette.surfaceVariant,
                    border = BorderStroke(
                        1.dp,
                        if (isActive) BrandLime.copy(alpha = 0.4f) else palette.cardBorder
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "v${entry.version}",
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 13.sp,
                                    color = palette.textPrimary
                                )
                                if (isActive) {
                                    Surface(
                                        shape = CircleShape,
                                        color = BrandLime
                                    ) {
                                        Text(
                                            text = if (lang == AppLanguage.FA) "نسخه فعال" else "Active",
                                            fontFamily = VazirmatnFontFamily,
                                            fontWeight = FontWeight.Black,
                                            fontSize = 8.5.sp,
                                            color = BrandDark,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                            Text(
                                text = if (lang == AppLanguage.FA) entry.dateFa else entry.dateEn,
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                                color = palette.textMuted
                            )
                        }

                        val notes = if (lang == AppLanguage.FA) entry.notesFa else entry.notesEn
                        notes.forEach { note ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = "•",
                                    color = BrandLime,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = note,
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 11.5.sp,
                                    lineHeight = 18.sp,
                                    color = palette.textSecondary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

fun openExternalUrl(context: android.content.Context, url: String) {
    runCatching {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        context.startActivity(intent)
    }
}
