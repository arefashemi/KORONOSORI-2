package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.model.BeatStrength
import com.example.model.RhythmPreset
import com.example.model.SoundType
import com.example.ui.components.clickableWithSound
import com.example.ui.components.rememberClickSound
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandLime
import com.example.ui.theme.LocalKoronosoriPalette
import com.example.ui.theme.MetronomeDarkDeck
import com.example.ui.theme.RoseAccent
import com.example.ui.theme.VazirmatnFontFamily
import com.example.viewmodel.MetronomeUiState
import kotlinx.coroutines.delay

@Composable
fun MetronomeScreen(
    lang: AppLanguage,
    state: MetronomeUiState,
    onNumeratorChange: (Int) -> Unit,
    onStepDenominator: (Int) -> Unit,
    onBpmChange: (Int) -> Unit,
    onAdjustBpm: (Int) -> Unit,
    onCycleBeatStrength: (Int) -> Unit,
    onApplyPreset: (RhythmPreset) -> Unit,
    onTogglePlay: () -> Unit,
    onTapTempo: () -> Unit,
    onSoundTypeChange: (SoundType) -> Unit,
    onToggleMute: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    var tapFlash by remember { mutableStateOf(false) }

    LaunchedEffect(tapFlash) {
        if (tapFlash) {
            delay(130L)
            tapFlash = false
        }
    }

    val tempoCategory = remember(state.bpm, lang) {
        when {
            state.bpm < 55 -> if (lang == AppLanguage.FA) "بسیار آرام (Largo)" else "Very Slow (Largo)"
            state.bpm < 75 -> if (lang == AppLanguage.FA) "سنگین و آهسته (Adagio)" else "Slow (Adagio)"
            state.bpm < 98 -> if (lang == AppLanguage.FA) "معتدل و روان (Andante)" else "Walking Pace (Andante)"
            state.bpm < 120 -> if (lang == AppLanguage.FA) "میانه (Moderato)" else "Moderate (Moderato)"
            state.bpm < 155 -> if (lang == AppLanguage.FA) "تند و چالاک (Allegro)" else "Fast & Lively (Allegro)"
            state.bpm < 190 -> if (lang == AppLanguage.FA) "بسیار تند (Presto)" else "Very Fast (Presto)"
            else -> if (lang == AppLanguage.FA) "فوق‌العاده سریع (Prestissimo)" else "Extremely Fast (Prestissimo)"
        }
    }

    val denominatorName = remember(state.denominator, lang) {
        when (state.denominator) {
            1 -> if (lang == AppLanguage.FA) "گرد (Whole)" else "Whole note"
            2 -> if (lang == AppLanguage.FA) "سفید (Half)" else "Half note"
            4 -> if (lang == AppLanguage.FA) "سیاه (Quarter)" else "Quarter note"
            8 -> if (lang == AppLanguage.FA) "چنگ (Eighth)" else "Eighth note"
            16 -> if (lang == AppLanguage.FA) "دولاچنگ (16th)" else "16th note"
            else -> ""
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Top Precision Tempo & Meter Engine Deck
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = if (palette.isDark) MetronomeDarkDeck else Color.White,
            border = BorderStroke(1.dp, palette.cardBorder),
            shadowElevation = 2.dp
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Top lime accent line
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color.Transparent, BrandLime, Color.Transparent)
                            )
                        )
                )

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Left: Fraction Time Signature Deck
                        Surface(
                            modifier = Modifier.weight(0.42f),
                            shape = RoundedCornerShape(18.dp),
                            color = BrandLime.copy(alpha = 0.06f),
                            border = BorderStroke(1.dp, BrandLime.copy(alpha = 0.30f))
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Schedule,
                                            contentDescription = null,
                                            tint = BrandLime,
                                            modifier = Modifier.size(13.dp)
                                        )
                                        Text(
                                            text = if (lang == AppLanguage.FA) "کسر میزان" else "Meter",
                                            fontFamily = VazirmatnFontFamily,
                                            fontWeight = FontWeight.Black,
                                            fontSize = 10.sp,
                                            color = palette.textSecondary
                                        )
                                    }
                                    Text(
                                        text = "${state.numerator}/${state.denominator}",
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 10.sp,
                                        color = palette.textMuted
                                    )
                                }

                                // Numerator Stepper
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    StepperButton("−", "numerator_minus") {
                                        onNumeratorChange(state.numerator - 1)
                                    }
                                    Text(
                                        text = "${state.numerator}",
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 24.sp,
                                        color = palette.textPrimary
                                    )
                                    StepperButton("+", "numerator_plus") {
                                        onNumeratorChange(state.numerator + 1)
                                    }
                                }

                                // Fraction Bar
                                Box(
                                    modifier = Modifier
                                        .width(72.dp)
                                        .height(2.dp)
                                        .background(
                                            Brush.horizontalGradient(
                                                listOf(Color.Transparent, BrandLime, Color.Transparent)
                                            ),
                                            CircleShape
                                        )
                                )

                                // Denominator Stepper
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    StepperButton("−", "denominator_minus") {
                                        onStepDenominator(-1)
                                    }
                                    Text(
                                        text = "${state.denominator}",
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 24.sp,
                                        color = palette.textPrimary
                                    )
                                    StepperButton("+", "denominator_plus") {
                                        onStepDenominator(+1)
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = BrandLime.copy(alpha = 0.2f),
                                    border = BorderStroke(1.dp, BrandLime.copy(alpha = 0.35f))
                                ) {
                                    Text(
                                        text = denominatorName,
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 9.5.sp,
                                        color = if (palette.isDark) Color(0xFFD9F99D) else BrandDark,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }

                        // Right: Large BPM & Tempo Deck
                        Surface(
                            modifier = Modifier.weight(0.58f),
                            shape = RoundedCornerShape(18.dp),
                            color = BrandLime.copy(alpha = 0.04f),
                            border = BorderStroke(1.dp, BrandLime.copy(alpha = 0.30f))
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Bolt,
                                            contentDescription = null,
                                            tint = BrandLime,
                                            modifier = Modifier.size(13.dp)
                                        )
                                        Text(
                                            text = if (lang == AppLanguage.FA) "سرعت اجرای ضرب" else "Tempo",
                                            fontFamily = VazirmatnFontFamily,
                                            fontWeight = FontWeight.Black,
                                            fontSize = 10.sp,
                                            color = palette.textSecondary
                                        )
                                    }
                                    Surface(
                                        shape = CircleShape,
                                        color = BrandLime.copy(alpha = 0.2f),
                                        border = BorderStroke(1.dp, BrandLime.copy(alpha = 0.3f))
                                    ) {
                                        Text(
                                            text = tempoCategory.substringBefore(" "),
                                            fontFamily = VazirmatnFontFamily,
                                            fontWeight = FontWeight.Black,
                                            fontSize = 9.5.sp,
                                            color = if (palette.isDark) Color(0xFFD9F99D) else BrandDark,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                }

                                Row(
                                    verticalAlignment = Alignment.Bottom,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "${state.bpm}",
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 44.sp,
                                        lineHeight = 46.sp,
                                        color = palette.textPrimary,
                                        modifier = Modifier.testTag("metronome_bpm_text")
                                    )
                                    Text(
                                        text = "BPM",
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 12.sp,
                                        color = palette.textMuted,
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )
                                }

                                Text(
                                    text = tempoCategory,
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = palette.textSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    listOf(-5, -1, 1, 5).forEach { delta ->
                                        Surface(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clickableWithSound { onAdjustBpm(delta) }
                                                .testTag("bpm_adjust_$delta"),
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (palette.isDark) Color(0xFF27272A) else Color.White,
                                            border = BorderStroke(1.dp, palette.cardBorder),
                                            shadowElevation = 1.dp
                                        ) {
                                            Text(
                                                text = if (delta > 0) "+$delta" else "$delta",
                                                fontFamily = VazirmatnFontFamily,
                                                fontWeight = FontWeight.Black,
                                                fontSize = 11.sp,
                                                color = palette.textPrimary,
                                                textAlign = TextAlign.Center,
                                                modifier = Modifier.padding(vertical = 7.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // BPM Slider
                    Column {
                        Slider(
                            value = state.bpm.toFloat(),
                            onValueChange = { onBpmChange(it.toInt()) },
                            valueRange = 30f..250f,
                            colors = SliderDefaults.colors(
                                thumbColor = BrandLime,
                                activeTrackColor = BrandLime,
                                inactiveTrackColor = if (palette.isDark) Color.White.copy(alpha = 0.12f) else Color.Black.copy(alpha = 0.1f)
                            ),
                            modifier = Modifier.testTag("metronome_bpm_slider")
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            listOf("30", "60", "90", "120", "160", "200", "250").forEach { mark ->
                                Text(
                                    text = mark,
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = if (mark == "90") FontWeight.Black else FontWeight.Bold,
                                    fontSize = 9.5.sp,
                                    color = if (mark == "90") {
                                        if (palette.isDark) Color(0xFFBEF264) else BrandDark
                                    } else {
                                        palette.textMuted
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        // 2. Interactive Beat Matrix & Controls Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = if (palette.isDark) Color(0xFF18181B) else Color.White,
            border = BorderStroke(1.dp, BrandLime.copy(alpha = 0.28f)),
            shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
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
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(BrandLime, CircleShape)
                        )
                        Text(
                            text = if (lang == AppLanguage.FA) {
                                "کاشی‌های ضرب و سرضرب‌ها (لمس برای تغییر):"
                            } else {
                                "Interactive Beat Matrix (Tap to cycle):"
                            },
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 11.5.sp,
                            color = palette.textPrimary
                        )
                    }

                    Surface(
                        shape = CircleShape,
                        color = if (palette.isDark) Color.White.copy(alpha = 0.06f) else Color.Black.copy(alpha = 0.05f)
                    ) {
                        Text(
                            text = "${state.numerator} " + if (lang == AppLanguage.FA) "ضرب" else "beats",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 10.sp,
                            color = palette.textMuted,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                // 4-column Beat Tiles Grid
                val tileRows = (0 until state.numerator).toList().chunked(4)
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    tileRows.forEach { rowIndices ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowIndices.forEach { idx ->
                                val strength = state.beatPattern.getOrElse(idx) { BeatStrength.NORMAL }
                                val isActive = state.isPlaying && state.currentBeat == idx
                                BeatTileCard(
                                    modifier = Modifier.weight(1f),
                                    index = idx,
                                    strength = strength,
                                    isActive = isActive,
                                    lang = lang,
                                    onClick = { onCycleBeatStrength(idx) }
                                )
                            }
                            repeat(4 - rowIndices.size) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }

                // Legend
                HorizontalDivider(color = palette.cardBorder)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    LegendDot(BrandLime, if (lang == AppLanguage.FA) "سرضرب" else "Accent")
                    LegendDot(AmberAccent, if (lang == AppLanguage.FA) "نیمه‌ضرب" else "Medium")
                    LegendDot(
                        if (palette.isDark) Color.White.copy(alpha = 0.2f) else Color.Black.copy(alpha = 0.15f),
                        if (lang == AppLanguage.FA) "عادی" else "Normal"
                    )
                    LegendDot(
                        Color.Transparent,
                        if (lang == AppLanguage.FA) "سکوت" else "Mute",
                        outlined = true
                    )
                }

                // Quick Rhythm Presets
                HorizontalDivider(color = palette.cardBorder)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (lang == AppLanguage.FA) {
                            "الگوهای ریتمیک آماده موسیقی ایران و جهان:"
                        } else {
                            "Quick Rhythmic Patterns:"
                        },
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 10.sp,
                        color = palette.textSecondary
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        AppStrings.rhythmPresets.forEach { preset ->
                            val isSelected = state.numerator == preset.numerator && state.denominator == preset.denominator
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) BrandLime else {
                                    if (palette.isDark) Color.White.copy(alpha = 0.06f) else Color.Black.copy(alpha = 0.05f)
                                },
                                border = BorderStroke(
                                    1.dp,
                                    if (isSelected) BrandLime else palette.cardBorder
                                ),
                                modifier = Modifier
                                    .clickableWithSound { onApplyPreset(preset) }
                                    .testTag("preset_${preset.id}")
                            ) {
                                Text(
                                    text = if (lang == AppLanguage.FA) preset.nameFa else preset.nameEn,
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 11.sp,
                                    color = if (isSelected) BrandDark else palette.textSecondary,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                )
                            }
                        }
                    }
                }

                // Play/Stop + Tap Tempo Row
                val clickSound = rememberClickSound()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            clickSound()
                            onTogglePlay()
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("metronome_play_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (state.isPlaying) RoseAccent else BrandLime,
                            contentColor = if (state.isPlaying) Color.White else BrandDark
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                    ) {
                        Icon(
                            imageVector = if (state.isPlaying) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (state.isPlaying) {
                                if (lang == AppLanguage.FA) "توقف مترونوم" else "Stop Metronome"
                            } else {
                                if (lang == AppLanguage.FA) "شروع مترونوم" else "Start Metronome"
                            },
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 14.sp
                        )
                    }

                    Surface(
                        modifier = Modifier
                            .height(52.dp)
                            .clickable {
                                tapFlash = true
                                onTapTempo()
                            }
                            .testTag("metronome_tap_button"),
                        shape = RoundedCornerShape(16.dp),
                        color = if (tapFlash) BrandLime else {
                            if (palette.isDark) Color.White.copy(alpha = 0.06f) else Color.Black.copy(alpha = 0.05f)
                        },
                        border = BorderStroke(
                            1.dp,
                            if (tapFlash) BrandLime else palette.cardBorder
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.TouchApp,
                                contentDescription = "Tap Tempo",
                                tint = if (tapFlash) BrandDark else palette.textPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (lang == AppLanguage.FA) "تپ تمپو" else "Tap",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 11.sp,
                                color = if (tapFlash) BrandDark else palette.textPrimary
                            )
                        }
                    }
                }

                // Sound Type & Mute Controls
                HorizontalDivider(color = palette.cardBorder)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (palette.isDark) Color.White.copy(alpha = 0.04f) else Color.Black.copy(alpha = 0.04f),
                        border = BorderStroke(1.dp, palette.cardBorder)
                    ) {
                        Row(modifier = Modifier.padding(3.dp)) {
                            listOf(
                                SoundType.WOODBLOCK to (if (lang == AppLanguage.FA) "چوبک" else "Wood"),
                                SoundType.BEEP to (if (lang == AppLanguage.FA) "بوق" else "Beep"),
                                SoundType.TICK to (if (lang == AppLanguage.FA) "تیک" else "Tick")
                            ).forEach { (snd, label) ->
                                val selected = state.soundType == snd
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(9.dp))
                                        .background(if (selected) BrandLime else Color.Transparent)
                                        .clickableWithSound { onSoundTypeChange(snd) }
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                        .testTag("sound_type_${snd.name.lowercase()}")
                                ) {
                                    Text(
                                        text = label,
                                        fontFamily = VazirmatnFontFamily,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 11.sp,
                                        color = if (selected) BrandDark else palette.textMuted
                                    )
                                }
                            }
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (state.isMuted) RoseAccent.copy(alpha = 0.14f) else {
                            if (palette.isDark) Color.White.copy(alpha = 0.05f) else Color.Black.copy(alpha = 0.05f)
                        },
                        border = BorderStroke(
                            1.dp,
                            if (state.isMuted) RoseAccent.copy(alpha = 0.3f) else palette.cardBorder
                        ),
                        modifier = Modifier
                            .clickableWithSound(onClick = onToggleMute)
                            .testTag("metronome_mute_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = if (state.isMuted) Icons.Filled.VolumeOff else Icons.Filled.VolumeUp,
                                contentDescription = null,
                                tint = if (state.isMuted) RoseAccent else BrandLime,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = if (state.isMuted) {
                                    if (lang == AppLanguage.FA) "بی‌صدا" else "Muted"
                                } else {
                                    if (lang == AppLanguage.FA) "صدا فعال" else "Sound On"
                                },
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 11.sp,
                                color = if (state.isMuted) RoseAccent else palette.textSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StepperButton(symbol: String, tag: String, onClick: () -> Unit) {
    val palette = LocalKoronosoriPalette.current
    Surface(
        modifier = Modifier
            .size(30.dp)
            .clickableWithSound(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(10.dp),
        color = if (palette.isDark) Color(0xFF27272A) else Color.White,
        border = BorderStroke(1.dp, palette.cardBorder),
        shadowElevation = 1.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = symbol,
                fontFamily = VazirmatnFontFamily,
                fontWeight = FontWeight.Black,
                fontSize = 14.sp,
                color = palette.textPrimary
            )
        }
    }
}

@Composable
private fun BeatTileCard(
    modifier: Modifier = Modifier,
    index: Int,
    strength: BeatStrength,
    isActive: Boolean,
    lang: AppLanguage,
    onClick: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val scale by animateFloatAsState(
        targetValue = if (isActive) 1.06f else 1f,
        animationSpec = spring(stiffness = 450f, dampingRatio = 0.65f),
        label = "beat_scale"
    )

    val (bgColor, borderColor, textColor, symbol, label) = when (strength) {
        BeatStrength.ACCENT -> BeatTileStyle(
            BrandLime,
            BrandLime,
            BrandDark,
            "▲",
            if (lang == AppLanguage.FA) "سرضرب" else "Accent"
        )
        BeatStrength.MEDIUM -> BeatTileStyle(
            if (palette.isDark) Color(0xFF3E2B0D) else Color(0xFFFEF3C7),
            AmberAccent.copy(alpha = 0.55f),
            if (palette.isDark) Color(0xFFFDE68A) else Color(0xFF78350F),
            "◆",
            if (lang == AppLanguage.FA) "نیمه‌ضرب" else "Medium"
        )
        BeatStrength.MUTE -> BeatTileStyle(
            if (palette.isDark) Color(0xFF18181B) else Color.White,
            palette.cardBorder,
            palette.textMuted,
            "✕",
            if (lang == AppLanguage.FA) "سکوت" else "Mute"
        )
        BeatStrength.NORMAL -> BeatTileStyle(
            if (palette.isDark) Color(0xFF26272E) else Color(0xFFF3F4F6),
            palette.cardBorder,
            palette.textSecondary,
            "•",
            if (lang == AppLanguage.FA) "عادی" else "Normal"
        )
    }

    Box(modifier = modifier.scale(scale)) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .testTag("beat_tile_$index"),
            shape = RoundedCornerShape(16.dp),
            color = bgColor,
            border = BorderStroke(if (isActive) 2.dp else 1.dp, if (isActive) BrandLime else borderColor),
            shadowElevation = 0.dp
        ) {
            Column(
                modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = "${index + 1}",
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 11.sp,
                    color = textColor
                )
                Text(
                    text = symbol,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Black,
                    color = textColor
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color.Black.copy(alpha = 0.08f)
                ) {
                    Text(
                        text = label,
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 9.sp,
                        color = textColor,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                    )
                }
            }
        }

        if (isActive) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 3.dp, y = (-3).dp)
                    .size(11.dp)
                    .background(if (palette.isDark) Color.White else BrandDark, CircleShape)
                    .padding(2.dp)
                    .background(BrandLime, CircleShape)
            )
        }
    }
}

private data class BeatTileStyle(
    val bg: Color,
    val border: Color,
    val text: Color,
    val symbol: String,
    val label: String
)

@Composable
private fun LegendDot(color: Color, label: String, outlined: Boolean = false) {
    val palette = LocalKoronosoriPalette.current
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(color)
                .then(
                    if (outlined) Modifier.clickable(enabled = false) {} else Modifier
                )
        ) {
            if (outlined) {
                Surface(
                    modifier = Modifier.size(10.dp),
                    shape = RoundedCornerShape(3.dp),
                    color = Color.Transparent,
                    border = BorderStroke(1.dp, palette.textMuted)
                ) {}
            }
        }
        Text(
            text = label,
            fontFamily = VazirmatnFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp,
            color = palette.textMuted
        )
    }
}
