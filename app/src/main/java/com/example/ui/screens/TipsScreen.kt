package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.TipsRepository
import com.example.model.AppLanguage
import com.example.ui.components.clickableWithSound
import com.example.ui.components.rememberClickSound
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandLime
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.LocalKoronosoriPalette
import com.example.ui.theme.VazirmatnFontFamily
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun TipsScreen(
    lang: AppLanguage,
    onBack: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val context = LocalContext.current

    var selectedCategory by remember { mutableStateOf("all") }
    var searchQuery by remember { mutableStateOf("") }
    var copiedId by remember { mutableStateOf<Int?>(null) }
    var randomTipIndex by remember { mutableIntStateOf(Random.nextInt(TipsRepository.tips.size)) }

    LaunchedEffect(copiedId) {
        if (copiedId != null) {
            delay(2000L)
            copiedId = null
        }
    }

    val featuredTip = TipsRepository.tips.getOrElse(randomTipIndex) { TipsRepository.tips.first() }
    val filteredTips = remember(selectedCategory, searchQuery, lang) {
        TipsRepository.tips.filter { tip ->
            val catOk = selectedCategory == "all" || tip.category == selectedCategory
            if (!catOk) return@filter false
            if (searchQuery.isBlank()) return@filter true
            val q = searchQuery.lowercase().trim()
            val title = (if (lang == AppLanguage.FA) tip.titleFa else tip.titleEn).lowercase()
            val desc = (if (lang == AppLanguage.FA) tip.descFa else tip.descEn).lowercase()
            val tag = (if (lang == AppLanguage.FA) tip.tagFa else tip.tagEn).lowercase()
            title.contains(q) || desc.contains(q) || tag.contains(q)
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        shape = RoundedCornerShape(32.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, palette.cardBorder),
        shadowElevation = 2.dp
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "tips_header_section") {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Header
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        modifier = Modifier.size(40.dp),
                        shape = RoundedCornerShape(14.dp),
                        color = AmberAccent.copy(alpha = 0.2f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(text = "💡", fontSize = 18.sp)
                        }
                    }
                    Text(
                        text = if (lang == AppLanguage.FA) "نکات و ترفندها" else "Tips & Tricks",
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 21.sp,
                        color = palette.textPrimary
                    )
                }

                Text(
                    text = if (lang == AppLanguage.FA) {
                        "مجموعه‌ای از نکات کاربردی تئوری ردیف، فواصل، کوک‌ها و ترفندهای کُرنوسُری"
                    } else {
                        "A rich treasury of Persian music theory, intervals, tunings, and Koronosori pro shortcuts"
                    },
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 11.5.sp,
                    color = palette.textMuted,
                    textAlign = TextAlign.Center
                )
            }

            // Featured Random Tip Card
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color.Transparent,
                border = BorderStroke(1.dp, AmberAccent.copy(alpha = 0.35f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    AmberAccent.copy(alpha = 0.16f),
                                    BrandLime.copy(alpha = 0.10f),
                                    Color.Transparent
                                )
                            )
                        )
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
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
                            Text(text = featuredTip.icon, fontSize = 16.sp)
                            Surface(
                                shape = CircleShape,
                                color = AmberAccent.copy(alpha = 0.22f)
                            ) {
                                Text(
                                    text = if (lang == AppLanguage.FA) "نکته تصادفی" else "Featured Tip",
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 10.sp,
                                    color = if (palette.isDark) Color(0xFFFCD34D) else Color(0xFFB45309),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = palette.surface,
                            shadowElevation = 1.dp,
                            modifier = Modifier
                                .clickableWithSound {
                                    var next = Random.nextInt(TipsRepository.tips.size)
                                    if (next == randomTipIndex && TipsRepository.tips.size > 1) {
                                        next = (randomTipIndex + 1) % TipsRepository.tips.size
                                    }
                                    randomTipIndex = next
                                }
                                .testTag("next_random_tip_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(text = "🎲", fontSize = 12.sp)
                                Text(
                                    text = if (lang == AppLanguage.FA) "نکته بعدی" else "Next Tip",
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = palette.textPrimary
                                )
                            }
                        }
                    }

                    Text(
                        text = if (lang == AppLanguage.FA) featuredTip.titleFa else featuredTip.titleEn,
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 13.sp,
                        color = palette.textPrimary
                    )
                    Text(
                        text = if (lang == AppLanguage.FA) featuredTip.descFa else featuredTip.descEn,
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Medium,
                        fontSize = 11.5.sp,
                        lineHeight = 19.sp,
                        color = palette.textSecondary
                    )
                }
            }

            // Search Input
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        text = if (lang == AppLanguage.FA) "جستجو در نکات و ترفندها..." else "Search tips and shortcuts...",
                        fontFamily = VazirmatnFontFamily,
                        fontSize = 12.sp,
                        color = palette.textMuted
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = palette.textMuted,
                        modifier = Modifier.size(18.dp)
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Clear",
                                tint = palette.textMuted,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = palette.surfaceVariant,
                    unfocusedContainerColor = palette.surfaceVariant,
                    focusedBorderColor = BrandLime,
                    unfocusedBorderColor = palette.cardBorder,
                    focusedTextColor = palette.textPrimary,
                    unfocusedTextColor = palette.textPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("tips_search_input")
            )

            // Category Filter Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                TipsRepository.categories.forEach { cat ->
                    val active = selectedCategory == cat.id
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (active) {
                            if (palette.isDark) Color.White else BrandDark
                        } else {
                            palette.surfaceVariant
                        },
                        modifier = Modifier
                            .clickableWithSound { selectedCategory = cat.id }
                            .testTag("tips_cat_${cat.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Text(text = cat.icon, fontSize = 12.sp)
                            Text(
                                text = if (lang == AppLanguage.FA) cat.labelFa else cat.labelEn,
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                color = if (active) {
                                    if (palette.isDark) BrandDark else Color.White
                                } else {
                                    palette.textMuted
                                }
                            )
                        }
                    }
                }
            }

            // Count Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (lang == AppLanguage.FA) "${filteredTips.size} نکته در دسترس" else "${filteredTips.size} tips available",
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp,
                    color = palette.textMuted
                )
                    Text(
                        text = if (lang == AppLanguage.FA) "مجموع ۴۰ نکته تخصصی" else "Total 40 curated tips",
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 10.sp,
                        color = AmberAccent
                    )
                }
                }
            }

            // Tips List
            if (filteredTips.isEmpty()) {
                item(key = "tips_empty") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(text = "🔍", fontSize = 24.sp)
                        Text(
                            text = if (lang == AppLanguage.FA) "نکته‌ای با این عبارت یافت نشد." else "No tips matched your search query.",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 12.sp,
                            color = palette.textMuted
                        )
                    }
                }
            } else {
                items(
                    items = filteredTips,
                    key = { it.id }
                ) { tip ->
                    val isCopied = copiedId == tip.id
                    val title = if (lang == AppLanguage.FA) tip.titleFa else tip.titleEn
                    val desc = if (lang == AppLanguage.FA) tip.descFa else tip.descEn
                    val tag = if (lang == AppLanguage.FA) tip.tagFa else tip.tagEn

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = palette.surfaceVariant,
                        border = BorderStroke(1.dp, palette.cardBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    modifier = Modifier.weight(1f),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(text = tip.icon, fontSize = 15.sp)
                                    Text(
                                        text = title,
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 13.sp,
                                        color = palette.textPrimary
                                    )
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = palette.surface
                                    ) {
                                        Text(
                                            text = tag,
                                            fontFamily = VazirmatnFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 9.sp,
                                            color = palette.textMuted,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }

                                    Surface(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clickableWithSound {
                                                copyToClipboard(context, "💡 $title\n$desc\n\n— کُرنوسُری (Koronosori)")
                                                copiedId = tip.id
                                            },
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isCopied) EmeraldAccent else Color.Transparent
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = if (isCopied) Icons.Filled.Check else Icons.Filled.ContentCopy,
                                                contentDescription = "Copy tip",
                                                tint = if (isCopied) Color.White else palette.textMuted,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            Text(
                                text = desc,
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = 11.5.sp,
                                lineHeight = 19.sp,
                                color = palette.textSecondary
                            )
                        }
                    }
                }
            }

            // Back Button
            item(key = "tips_back_btn") {
                val backClickSound = rememberClickSound()
                Button(
                    onClick = {
                        backClickSound()
                        onBack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("tips_back_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (palette.isDark) Color.White else BrandDark,
                        contentColor = if (palette.isDark) BrandDark else Color.White
                    )
                ) {
                    Text(
                        text = if (lang == AppLanguage.FA) "بازگشت به برنامه" else "Back to App",
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 12.5.sp
                    )
                }
            }
        }
    }
}
