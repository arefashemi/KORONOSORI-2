package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.model.NotationSystem
import com.example.theory.MusicTheory
import com.example.ui.components.clickableWithSound
import com.example.ui.components.rememberClickSound
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandLime
import com.example.ui.theme.BrandLimeActiveDark
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.LocalKoronosoriPalette
import com.example.ui.theme.Rose600
import com.example.ui.theme.RoseAccent
import com.example.ui.theme.VazirmatnFontFamily
import com.example.viewmodel.KoronosoriUiState
import kotlinx.coroutines.delay

@Composable
fun CalculatorScreen(
    state: KoronosoriUiState,
    onSelectScale: (String) -> Unit,
    onSelectRoot: (String) -> Unit,
    onSelectAccidental: (String) -> Unit,
    onShowScaleInfo: (Boolean) -> Unit,
    onPlayScale: () -> Unit,
    onPlayScaleLoop: () -> Unit,
    onToggleFavorite: () -> Unit,
    onPlayNoteAtIndex: (Int) -> Unit,
    onOpenSupport: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val strings = AppStrings.forLang(state.lang)
    val context = LocalContext.current
    var copied by remember { mutableStateOf(false) }

    LaunchedEffect(copied) {
        if (copied) {
            delay(2000L)
            copied = false
        }
    }

    val resultNotes = remember(state.selectedRoot, state.selectedAccidental, state.selectedScaleType) {
        state.resultNotes
    }
    val displayRoot = remember(state.selectedRoot, state.selectedAccidental, state.lang, state.notation) {
        MusicTheory.computeDisplayRoot(
            state.selectedRoot,
            state.selectedAccidental,
            state.lang,
            state.notation
        )
    }
    val displayScaleName = strings.scales[state.selectedScaleType] ?: state.selectedScaleType
    val displayKeySignature = remember(resultNotes, state.lang, state.notation) {
        MusicTheory.computeKeySignature(resultNotes, state.lang, state.notation)
    }
    val scaleOptions = remember(state.lang) {
        MusicTheory.SCALE_OPTIONS.map { opt -> opt to (strings.scales[opt] ?: opt) }
    }
    val rootOptions = remember(state.lang, state.notation) {
        MusicTheory.ROOT_OPTIONS.map { opt ->
            val label = if (state.notation == NotationSystem.ALPHABET) {
                MusicTheory.ALPHABET_NOTES[opt] ?: opt
            } else {
                strings.notes[opt] ?: opt
            }
            opt to label
        }
    }
    val accOptions = remember(state.lang) {
        MusicTheory.ACCIDENTAL_OPTIONS.map { opt -> opt to (strings.accidentals[opt] ?: opt) }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Lime Selector Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = palette.selectorCardBg,
            shadowElevation = if (palette.isDark) 0.dp else 4.dp
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                // Decorative ring circle
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 36.dp, y = (-36).dp)
                        .size(140.dp)
                        .border(22.dp, Color.White.copy(alpha = 0.22f), CircleShape)
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = strings.instruction,
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        color = palette.selectorCardText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                    )

                    // Dastgah Selector
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.MusicNote,
                                    contentDescription = null,
                                    tint = palette.selectorCardText,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = strings.scaleLabel,
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 11.sp,
                                    color = palette.selectorCardText
                                )
                            }

                            Surface(
                                modifier = Modifier
                                    .size(26.dp)
                                    .clickableWithSound { onShowScaleInfo(true) }
                                    .testTag("scale_info_button"),
                                shape = CircleShape,
                                color = if (palette.isDark) Color.White.copy(alpha = 0.2f) else Color.Black.copy(alpha = 0.1f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.Info,
                                        contentDescription = if (state.lang == AppLanguage.FA) "راهنمای این دستگاه" else "Scale info",
                                        tint = if (palette.isDark) Color.White else BrandDark,
                                        modifier = Modifier.size(15.dp)
                                    )
                                }
                            }
                        }

                        SelectorDropdownBox(
                            selectedLabel = displayScaleName,
                            options = scaleOptions,
                            onSelect = onSelectScale,
                            testTag = "dastgah_selector"
                        )
                    }

                    // Root Note & Accidental Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.weight(0.58f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = strings.rootLabel,
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 11.sp,
                                color = palette.selectorCardText
                            )
                            val selectedRootLabel = if (state.notation == NotationSystem.ALPHABET) {
                                MusicTheory.ALPHABET_NOTES[state.selectedRoot] ?: state.selectedRoot
                            } else {
                                strings.notes[state.selectedRoot] ?: state.selectedRoot
                            }
                            SelectorDropdownBox(
                                selectedLabel = selectedRootLabel,
                                options = rootOptions,
                                onSelect = onSelectRoot,
                                testTag = "root_selector"
                            )
                        }

                        Column(
                            modifier = Modifier.weight(0.42f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = strings.accLabel,
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 11.sp,
                                color = palette.selectorCardText
                            )
                            val selectedAccLabel = strings.accidentals[state.selectedAccidental] ?: state.selectedAccidental
                            SelectorDropdownBox(
                                selectedLabel = selectedAccLabel,
                                options = accOptions,
                                onSelect = onSelectAccidental,
                                testTag = "accidental_selector"
                            )
                        }
                    }
                }
            }
        }

        // 2. Results Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = palette.surface,
            border = BorderStroke(1.dp, if (palette.isDark) Color(0xFF1F2937) else Color(0xFFE5E7EB)),
            shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header Row: Play/Loop | Title + KeySig | Favorite/Copy
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Left: Play & Auto Loop
                        Column(
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            val isPlayingSingle = state.playingIndex != null && !state.isLooping
                            Surface(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clickable(onClick = onPlayScale)
                                    .testTag("play_scale_button"),
                                shape = RoundedCornerShape(12.dp),
                                color = if (isPlayingSingle) RoseAccent else BrandLime,
                                shadowElevation = 2.dp
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (isPlayingSingle) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                                        contentDescription = if (isPlayingSingle) strings.stopScale else strings.playScale,
                                        tint = if (isPlayingSingle) Color.White else BrandDark,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            val spinAngle = if (state.isLooping) {
                                val infiniteTransition = rememberInfiniteTransition(label = "loop_spin")
                                val angle by infiniteTransition.animateFloat(
                                    initialValue = 0f,
                                    targetValue = 360f,
                                    animationSpec = infiniteRepeatable(
                                        animation = tween(3500, easing = LinearEasing),
                                        repeatMode = RepeatMode.Restart
                                    ),
                                    label = "loop_angle"
                                )
                                angle
                            } else {
                                0f
                            }

                            Surface(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clickable(onClick = onPlayScaleLoop)
                                    .testTag("loop_scale_button"),
                                shape = RoundedCornerShape(12.dp),
                                color = if (state.isLooping) AmberAccent else palette.surfaceVariant,
                                border = BorderStroke(
                                    1.dp,
                                    if (state.isLooping) AmberAccent else palette.cardBorder
                                ),
                                shadowElevation = 1.dp
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.Repeat,
                                        contentDescription = if (state.isLooping) strings.stopLoopScale else strings.loopScale,
                                        tint = if (state.isLooping) Color.White else palette.textMuted,
                                        modifier = Modifier
                                            .size(17.dp)
                                            .rotate(spinAngle)
                                    )
                                }
                            }
                        }

                        // Center: Scale Title & Key Signature
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            val titleText = if (state.lang == AppLanguage.FA) {
                                "$displayScaleName $displayRoot"
                            } else {
                                "$displayRoot $displayScaleName"
                            }
                            Text(
                                text = titleText,
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 21.sp,
                                color = palette.textPrimary,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.MusicNote,
                                    contentDescription = null,
                                    tint = palette.textMuted,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (state.lang == AppLanguage.FA) {
                                        "سرکلید: $displayKeySignature"
                                    } else {
                                        "Key Sig: $displayKeySignature"
                                    },
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = palette.textSecondary,
                                    textAlign = TextAlign.Center,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        // Right: Favorite & Copy
                        Column(
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Surface(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clickableWithSound(onClick = onToggleFavorite)
                                    .testTag("favorite_toggle_button"),
                                shape = RoundedCornerShape(12.dp),
                                color = if (state.isCurrentFavorite) Color(0xFFFBBF24) else palette.surfaceVariant,
                                border = BorderStroke(
                                    1.dp,
                                    if (state.isCurrentFavorite) Color(0xFFFBBF24) else palette.cardBorder
                                ),
                                shadowElevation = 1.dp
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (state.isCurrentFavorite) Icons.Filled.Star else Icons.Outlined.StarBorder,
                                        contentDescription = if (state.isCurrentFavorite) strings.favoriteRemoved else strings.favoriteAdded,
                                        tint = if (state.isCurrentFavorite) BrandDark else palette.textMuted,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            Surface(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clickableWithSound {
                                        if (resultNotes.isNotEmpty()) {
                                            val fullNotes = (resultNotes + resultNotes.first()).joinToString(" - ") {
                                                MusicTheory.translateNote(it, state.lang, state.notation)
                                            }
                                            val headerTitle = if (state.lang == AppLanguage.FA) {
                                                "$displayScaleName $displayRoot"
                                            } else {
                                                "$displayRoot $displayScaleName"
                                            }
                                            val keyPrefix = if (state.lang == AppLanguage.FA) "سرکلید" else "Key Signature"
                                            val payload = "$headerTitle\n$keyPrefix: $displayKeySignature\n\n$fullNotes"
                                            copyToClipboard(context, payload)
                                            copied = true
                                        }
                                    }
                                    .testTag("copy_scale_button"),
                                shape = RoundedCornerShape(12.dp),
                                color = palette.surfaceVariant,
                                border = BorderStroke(1.dp, palette.cardBorder),
                                shadowElevation = 1.dp
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (copied) Icons.Filled.Check else Icons.Filled.ContentCopy,
                                        contentDescription = strings.copyTooltip,
                                        tint = if (copied) EmeraldAccent else palette.textMuted,
                                        modifier = Modifier.size(17.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(color = palette.cardBorder)

                // 4x2 Piano Keys Grid (Degrees 1..7 + Octave 8)
                val fullKeys = if (resultNotes.isNotEmpty()) resultNotes + resultNotes.first() else emptyList()
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (rowIdx in 0..1) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            for (colIdx in 0..3) {
                                val index = rowIdx * 4 + colIdx
                                val note = fullKeys.getOrNull(index)
                                if (note != null) {
                                    PianoKeyCard(
                                        modifier = Modifier.weight(1f),
                                        note = note,
                                        index = index,
                                        lang = state.lang,
                                        notation = state.notation,
                                        active = state.playingIndex == index,
                                        onClick = { onPlayNoteAtIndex(index) }
                                    )
                                } else {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }

        // 3. Compact Support Banner Card
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickableWithSound(onClick = onOpenSupport)
                .testTag("support_banner_card"),
            shape = RoundedCornerShape(24.dp),
            color = Color.Transparent,
            border = BorderStroke(
                1.dp,
                if (palette.isDark) RoseAccent.copy(alpha = 0.25f) else RoseAccent.copy(alpha = 0.30f)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            if (palette.isDark) {
                                listOf(
                                    Color(0x734C0519),
                                    Color(0x59450A0A),
                                    Color(0x66881337)
                                )
                            } else {
                                listOf(
                                    RoseAccent.copy(alpha = 0.14f),
                                    Color(0x1AEF4444),
                                    Rose600.copy(alpha = 0.14f)
                                )
                            }
                        )
                    )
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        modifier = Modifier.size(36.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = if (palette.isDark) Color(0x994C0519) else Color(0xFFFFF1F2),
                        border = BorderStroke(
                            1.dp,
                            if (palette.isDark) Color(0x669F1239) else Color(0xFFFECDD3)
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Favorite,
                                contentDescription = null,
                                tint = RoseAccent,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (state.lang == AppLanguage.FA) "حمایت از توسعه کُرنوسُری" else "Support Koronosori",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp,
                                color = if (palette.isDark) Color(0xFFFFE4E6) else Color(0xFF4C0519)
                            )
                            Surface(
                                shape = CircleShape,
                                color = RoseAccent.copy(alpha = 0.15f),
                                border = BorderStroke(1.dp, RoseAccent.copy(alpha = 0.2f))
                            ) {
                                Text(
                                    text = if (state.lang == AppLanguage.FA) "مستقل و رایگان" else "Ad-free",
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 9.sp,
                                    color = if (palette.isDark) Color(0xFFFB7185) else Rose600,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = if (state.lang == AppLanguage.FA) {
                                "کمک به پایداری سرورها، بهبود برنامه و امکانات جدید"
                            } else {
                                "Support server stability, app improvements & new features"
                            },
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 11.sp,
                            color = if (palette.isDark) Color(0xB3FECDD3) else Color(0xB34C0519)
                        )
                    }
                }

                Surface(
                    modifier = Modifier.size(30.dp),
                    shape = CircleShape,
                    color = Rose600
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = if (state.lang == AppLanguage.FA) "←" else "→",
                            color = Color.White,
                            fontWeight = FontWeight.Black,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
    }

    // Dastgah Info Modal
    if (state.showScaleInfoModal) {
        ScaleInfoDialog(
            scaleName = displayScaleName,
            description = strings.scaleDescriptions[state.selectedScaleType] ?: "",
            lang = state.lang,
            backLabel = strings.backBtn,
            onDismiss = { onShowScaleInfo(false) }
        )
    }
}

@Composable
private fun SelectorDropdownBox(
    selectedLabel: String,
    options: List<Pair<String, String>>,
    onSelect: (String) -> Unit,
    testTag: String
) {
    val palette = LocalKoronosoriPalette.current
    var expanded by remember { mutableStateOf(false) }

    val clickSound = rememberClickSound()

    Box(modifier = Modifier.fillMaxWidth()) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .clickableWithSound { expanded = true }
                .testTag(testTag),
            shape = RoundedCornerShape(16.dp),
            color = palette.selectorDropdownBg,
            border = BorderStroke(
                1.dp,
                if (palette.isDark) Color.White.copy(alpha = 0.1f) else Color.White.copy(alpha = 0.65f)
            ),
            shadowElevation = 1.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedLabel,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 13.sp,
                    color = palette.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Icon(
                    imageVector = Icons.Filled.ExpandMore,
                    contentDescription = null,
                    tint = palette.textMuted,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(palette.surface)
        ) {
            options.forEach { (value, label) ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = label,
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = palette.textPrimary
                        )
                    },
                    onClick = {
                        clickSound()
                        expanded = false
                        onSelect(value)
                    }
                )
            }
        }
    }
}

@Composable
fun PianoKeyCard(
    modifier: Modifier = Modifier,
    note: String,
    index: Int,
    lang: AppLanguage,
    notation: NotationSystem,
    active: Boolean,
    onClick: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val (displayBase, displayAcc, isMicrotonal) = MusicTheory.splitNoteParts(note, lang, notation)
    val hasAccidental = displayAcc.isNotEmpty()

    val scale by animateFloatAsState(
        targetValue = if (active) 1.04f else 1f,
        animationSpec = spring(stiffness = 650f, dampingRatio = 0.78f),
        label = "key_scale"
    )

    val bgColor by animateColorAsState(
        targetValue = when {
            active -> if (palette.isDark) BrandLimeActiveDark else BrandLime
            isMicrotonal -> if (palette.isDark) Color(0xFF1E291A) else Color(0xFFF6FDE4)
            else -> if (palette.isDark) Color(0xFF18181B) else Color.White
        },
        animationSpec = tween(110),
        label = "key_bg"
    )

    val borderColor = when {
        active -> BrandLime
        isMicrotonal -> BrandLime.copy(alpha = if (palette.isDark) 0.35f else 0.55f)
        else -> if (palette.isDark) Color.White.copy(alpha = 0.08f) else Color.Black.copy(alpha = 0.07f)
    }

    Surface(
        modifier = modifier
            .scale(scale)
            .aspectRatio(0.92f)
            .clickable(onClick = onClick)
            .testTag("piano_key_$index"),
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        border = BorderStroke(if (active) 2.dp else 1.dp, borderColor),
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Row: Degree number + Microtonal pulse dot
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${index + 1}",
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp,
                    color = if (active) BrandDark.copy(alpha = 0.55f) else palette.textMuted
                )
                if (isMicrotonal) {
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .background(if (active) BrandDark else BrandLime, CircleShape)
                    )
                }
            }

            // Center Note Name
            Text(
                text = displayBase,
                fontFamily = VazirmatnFontFamily,
                fontWeight = FontWeight.Black,
                fontSize = 20.sp,
                color = if (active) BrandDark else palette.textPrimary,
                maxLines = 1
            )

            // Bottom Accidental Pill or Natural Dot
            Box(
                modifier = Modifier.height(20.dp),
                contentAlignment = Alignment.Center
            ) {
                if (hasAccidental) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = when {
                            active -> Color.Black.copy(alpha = 0.14f)
                            isMicrotonal -> BrandLime.copy(alpha = 0.25f)
                            else -> if (palette.isDark) Color.White.copy(alpha = 0.10f) else Color.Black.copy(alpha = 0.06f)
                        },
                        border = if (!active && isMicrotonal) {
                            BorderStroke(0.8.dp, BrandLime.copy(alpha = 0.45f))
                        } else null
                    ) {
                        Text(
                            text = displayAcc,
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 9.sp,
                            color = when {
                                active -> BrandDark
                                isMicrotonal -> if (palette.isDark) Color(0xFFBEF264) else BrandDark
                                else -> palette.textSecondary
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .background(
                                if (active) BrandDark.copy(alpha = 0.4f)
                                else if (palette.isDark) Color.White.copy(alpha = 0.2f)
                                else Color.Black.copy(alpha = 0.15f),
                                CircleShape
                            )
                    )
                }
            }
        }
    }
}

@Composable
private fun ScaleInfoDialog(
    scaleName: String,
    description: String,
    lang: AppLanguage,
    backLabel: String,
    onDismiss: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(32.dp),
            color = palette.surface,
            shadowElevation = 16.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        modifier = Modifier.size(48.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = palette.selectorCardBg
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = null,
                                tint = if (palette.isDark) Color.White else BrandDark,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    Column {
                        Text(
                            text = scaleName,
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 20.sp,
                            color = palette.textPrimary
                        )
                        Text(
                            text = if (lang == AppLanguage.FA) "درباره این دستگاه" else "ABOUT THIS DASTGAH",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 10.sp,
                            color = palette.textMuted
                        )
                    }
                }

                Text(
                    text = description,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    lineHeight = 22.sp,
                    color = palette.textSecondary
                )

                val clickSound = rememberClickSound()
                Button(
                    onClick = {
                        clickSound()
                        onDismiss()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("scale_info_close_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (palette.isDark) Color.White else BrandDark,
                        contentColor = if (palette.isDark) BrandDark else Color.White
                    )
                ) {
                    Text(
                        text = backLabel,
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

fun copyToClipboard(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    clipboard?.setPrimaryClip(ClipData.newPlainText("Koronosori", text))
}
