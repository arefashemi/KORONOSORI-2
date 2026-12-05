package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Dns
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.ui.components.clickableWithSound
import com.example.ui.components.rememberClickSound
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandLime
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.LocalKoronosoriPalette
import com.example.ui.theme.RoseAccent
import com.example.ui.theme.SkyAccent
import com.example.ui.theme.VazirmatnFontFamily
import com.example.ui.theme.VioletAccent
import kotlinx.coroutines.delay
import java.net.URLEncoder

@Composable
fun SupportScreen(
    lang: AppLanguage,
    onBack: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val strings = AppStrings.forLang(lang)
    val context = LocalContext.current

    var activeTab by remember { mutableStateOf("gateway") }
    var selectedTier by remember { mutableIntStateOf(2) }
    var customAmount by remember { mutableStateOf("") }
    var showRedirectNotice by remember { mutableStateOf(false) }

    LaunchedEffect(showRedirectNotice) {
        if (showRedirectNotice) {
            delay(800L)
            openExternalUrl(context, "https://zarinp.al/arefashemi")
            showRedirectNotice = false
        }
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, palette.cardBorder),
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            AnimatedVisibility(visible = showRedirectNotice) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (palette.isDark) Color.White else BrandDark,
                    shadowElevation = 6.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Lock,
                            contentDescription = null,
                            tint = if (palette.isDark) EmeraldAccent else BrandLime,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (lang == AppLanguage.FA) "در حال انتقال امن به درگاه پرداخت بانکی شاپرک..." else "Redirecting to secure banking payment gateway...",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 11.5.sp,
                            color = if (palette.isDark) BrandDark else Color.White
                        )
                    }
                }
            }

            // Header Badge
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    modifier = Modifier.size(64.dp),
                    shape = RoundedCornerShape(18.dp),
                    color = Color.Transparent,
                    border = BorderStroke(1.dp, RoseAccent.copy(alpha = 0.2f))
                ) {
                    Box(
                        modifier = Modifier.background(
                            Brush.linearGradient(
                                listOf(
                                    RoseAccent.copy(alpha = 0.16f),
                                    BrandLime.copy(alpha = 0.25f),
                                    AmberAccent.copy(alpha = 0.16f)
                                )
                            )
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Favorite,
                            contentDescription = null,
                            tint = RoseAccent,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }

                Text(
                    text = strings.supportTitle,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 22.sp,
                    color = palette.textPrimary,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = strings.supportDesc,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.sp,
                    lineHeight = 20.sp,
                    color = palette.textSecondary,
                    textAlign = TextAlign.Center
                )
            }

            // Sub-tabs
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = palette.surfaceVariant,
                border = BorderStroke(1.dp, palette.cardBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val isGateway = activeTab == "gateway"
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickableWithSound { activeTab = "gateway" }
                            .testTag("support_tab_gateway"),
                        shape = RoundedCornerShape(12.dp),
                        color = if (isGateway) (if (palette.isDark) Color.White else BrandDark) else Color.Transparent
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CreditCard,
                                contentDescription = null,
                                tint = if (isGateway) (if (palette.isDark) BrandDark else Color.White) else palette.textMuted,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = if (lang == AppLanguage.FA) "درگاه پرداخت آنلاین" else "Payment Gateway",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 11.5.sp,
                                color = if (isGateway) (if (palette.isDark) BrandDark else Color.White) else palette.textMuted
                            )
                        }
                    }

                    val isShare = activeTab == "share"
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickableWithSound { activeTab = "share" }
                            .testTag("support_tab_share"),
                        shape = RoundedCornerShape(12.dp),
                        color = if (isShare) (if (palette.isDark) Color.White else BrandDark) else Color.Transparent
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Share,
                                contentDescription = null,
                                tint = if (isShare) (if (palette.isDark) BrandDark else Color.White) else palette.textMuted,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = if (lang == AppLanguage.FA) "حمایت معنوی و اشتراک" else "Share & Care",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 11.5.sp,
                                color = if (isShare) (if (palette.isDark) BrandDark else Color.White) else palette.textMuted
                            )
                        }
                    }
                }
            }

            if (activeTab == "gateway") {
                Text(
                    text = if (lang == AppLanguage.FA) "انتخاب مبلغ همیاری:" else "Select Contribution Amount:",
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 11.sp,
                    color = palette.textMuted
                )

                AppStrings.supportTiers.forEach { tier ->
                    val isSelected = selectedTier == tier.id && customAmount.isBlank()
                    val (tierIcon, tierColor) = when (tier.type) {
                        "coffee" -> Icons.Filled.LocalCafe to AmberAccent
                        "music" -> Icons.Filled.MusicNote to EmeraldAccent
                        "server" -> Icons.Filled.Dns to SkyAccent
                        else -> Icons.Filled.Diamond to VioletAccent
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickableWithSound {
                                selectedTier = tier.id
                                customAmount = ""
                            },
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelected) BrandLime.copy(alpha = 0.16f) else palette.surfaceVariant,
                        border = BorderStroke(
                            1.dp,
                            if (isSelected) BrandLime else palette.cardBorder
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
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Surface(
                                        modifier = Modifier.size(30.dp),
                                        shape = RoundedCornerShape(9.dp),
                                        color = tierColor.copy(alpha = 0.12f)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = tierIcon,
                                                contentDescription = null,
                                                tint = tierColor,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = if (lang == AppLanguage.FA) tier.titleFa else tier.titleEn,
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 12.5.sp,
                                        color = palette.textPrimary
                                    )
                                }

                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = EmeraldAccent.copy(alpha = 0.14f)
                                ) {
                                    Text(
                                        text = if (lang == AppLanguage.FA) tier.amountFa else tier.amountEn,
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 11.sp,
                                        color = EmeraldAccent,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Text(
                                text = if (lang == AppLanguage.FA) tier.descFa else tier.descEn,
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = 11.sp,
                                color = palette.textMuted,
                                modifier = Modifier.padding(start = 38.dp)
                            )
                        }
                    }
                }

                // Custom Amount
                OutlinedTextField(
                    value = customAmount,
                    onValueChange = {
                        customAmount = it
                        selectedTier = 0
                    },
                    label = {
                        Text(
                            text = if (lang == AppLanguage.FA) "مبلغ دلخواه (تومان)" else "Custom Amount (Tomans)",
                            fontFamily = VazirmatnFontFamily,
                            fontSize = 11.sp
                        )
                    },
                    placeholder = {
                        Text(
                            text = if (lang == AppLanguage.FA) "مثال: ۵۰۰,۰۰۰" else "e.g. 500,000",
                            fontFamily = VazirmatnFontFamily,
                            fontSize = 12.sp
                        )
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BrandLime,
                        unfocusedBorderColor = palette.cardBorder,
                        focusedTextColor = palette.textPrimary,
                        unfocusedTextColor = palette.textPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                // Gateway Box
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = palette.selectorCardBg,
                    shadowElevation = 4.dp
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Shield,
                                contentDescription = null,
                                tint = BrandDark,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (lang == AppLanguage.FA) "درگاه پرداخت مستقیم شاپرک / زرین‌پال" else "Shaparak / Secure Banking Gateway",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 12.sp,
                                color = BrandDark
                            )
                        }

                        Text(
                            text = if (lang == AppLanguage.FA) {
                                "پرداخت کاملاً امن، آنی و مستقیم با کلیه کارت‌های عضو شبکه بانکی شتاب"
                            } else {
                                "Instant, secure checkout via all official banking cards"
                            },
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.5.sp,
                            color = BrandDark.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center
                        )

                        val payClickSound = rememberClickSound()
                        Button(
                            onClick = {
                                payClickSound()
                                showRedirectNotice = true
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("proceed_payment_button"),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BrandDark,
                                contentColor = Color.White
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CreditCard,
                                contentDescription = null,
                                tint = BrandLime,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (lang == AppLanguage.FA) "ورود به درگاه پرداخت آنلاین شاپرک" else "Proceed to Secure Payment",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            } else {
                // Share & Care Tab
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = AmberAccent.copy(alpha = 0.1f),
                    border = BorderStroke(1.dp, AmberAccent.copy(alpha = 0.25f))
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "⭐ " + if (lang == AppLanguage.FA) "حمایت بدون هزینه: معرفی به جامعه موسیقی" else "Zero-Cost Support: Share with Musicians",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 12.5.sp,
                            color = palette.textPrimary
                        )
                        Text(
                            text = if (lang == AppLanguage.FA) {
                                "بزرگترین لطف شما به کُرنوسُری، معرفی آن به نوازندگان، هنرجویان و اساتید موسیقی ایرانی است. با اشتراک‌گذاری این ابزار در گسترش دانش علمی موسیقی سهیم شوید."
                            } else {
                                "Sharing Koronosori with music scholars, conservatory teachers, and instrumentalists is one of the most impactful ways to support our mission."
                            },
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Normal,
                            fontSize = 12.sp,
                            lineHeight = 20.sp,
                            color = palette.textSecondary
                        )
                    }
                }

                val shareText = if (lang == AppLanguage.FA) {
                    "کُرنوسُری: ابزار تخصصی و دقیق محاسبه فواصل و درجات هفت دستگاه موسیقی ایرانی https://koronosori.ir"
                } else {
                    "Koronosori: Persian Dastgah scale degrees and intervals calculator https://koronosori.ir"
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickableWithSound {
                                val encoded = URLEncoder.encode(shareText, "UTF-8")
                                openExternalUrl(context, "https://t.me/share/url?url=https://koronosori.ir&text=$encoded")
                            },
                        shape = RoundedCornerShape(16.dp),
                        color = if (palette.isDark) Color(0x4D1E3A8A) else Color(0xFFEFF6FF),
                        border = BorderStroke(1.dp, SkyAccent.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Send,
                                contentDescription = null,
                                tint = SkyAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (lang == AppLanguage.FA) "اشتراک در تلگرام" else "Telegram",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 11.5.sp,
                                color = SkyAccent
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickableWithSound {
                                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                    putExtra(Intent.EXTRA_TEXT, shareText)
                                    type = "text/plain"
                                }
                                context.startActivity(Intent.createChooser(sendIntent, null))
                            },
                        shape = RoundedCornerShape(16.dp),
                        color = if (palette.isDark) Color(0x4D064E3B) else Color(0xFFECFDF5),
                        border = BorderStroke(1.dp, EmeraldAccent.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Share,
                                contentDescription = null,
                                tint = EmeraldAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (lang == AppLanguage.FA) "اشتراک‌گذاری" else "Share App",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 11.5.sp,
                                color = EmeraldAccent
                            )
                        }
                    }
                }
            }

            // Back Button
            val backClickSound = rememberClickSound()
            Button(
                onClick = {
                    backClickSound()
                    onBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("support_back_button"),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (palette.isDark) Color.White else BrandDark,
                    contentColor = if (palette.isDark) BrandDark else Color.White
                )
            ) {
                Text(
                    text = strings.backBtn,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 14.sp
                )
            }
        }
    }
}
