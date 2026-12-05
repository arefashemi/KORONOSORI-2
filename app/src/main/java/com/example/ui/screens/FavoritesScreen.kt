package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Color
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
import com.example.model.FavoriteScale
import com.example.theory.MusicTheory
import com.example.ui.components.clickableWithSound
import com.example.ui.components.rememberClickSound
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.BrandDark
import com.example.ui.theme.BrandLime
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.LocalKoronosoriPalette
import com.example.ui.theme.RoseAccent
import com.example.ui.theme.VazirmatnFontFamily
import com.example.viewmodel.KoronosoriUiState
import kotlinx.coroutines.delay

private data class ScaleCardColors(
    val bgLight: Color,
    val borderLight: Color,
    val bgDark: Color,
    val borderDark: Color,
    val badgeBg: Color,
    val badgeTextLight: Color,
    val badgeTextDark: Color,
    val titleLight: Color,
    val titleDark: Color
)

private fun scaleCardColorsFor(scaleType: String): ScaleCardColors = when (scaleType) {
    "شور" -> ScaleCardColors(
        Color(0xFFFFF5F6), Color(0xFFFFE4E6), Color(0xFF281219), Color(0xFF6B1832),
        Color(0x1AF43F5E), Color(0xFFE11D48), Color(0xFFFB7185), Color(0xFF4C0519), Color(0xFFFFE4E6)
    )
    "سه گاه" -> ScaleCardColors(
        Color(0xFFFFFBEB), Color(0xFFFEF3C7), Color(0xFF2B1A08), Color(0xFF69390E),
        Color(0x1AF59E0B), Color(0xFFD97706), Color(0xFFFBBF24), Color(0xFF451A03), Color(0xFFFEF3C7)
    )
    "چهارگاه" -> ScaleCardColors(
        Color(0xFFF0FDF4), Color(0xFFD1FAE5), Color(0xFF0A261E), Color(0xFF14533F),
        Color(0x1A10B981), Color(0xFF059669), Color(0xFF34D399), Color(0xFF022C22), Color(0xFFD1FAE5)
    )
    "همایون" -> ScaleCardColors(
        Color(0xFFEEF2FF), Color(0xFFE0E7FF), Color(0xFF1A183D), Color(0xFF312E81),
        Color(0x1A6366F1), Color(0xFF4F46E5), Color(0xFF818CF8), Color(0xFF1E1B4B), Color(0xFFE0E7FF)
    )
    "ماهور" -> ScaleCardColors(
        Color(0xFFF0F9FF), Color(0xFFE0F2FE), Color(0xFF0B2538), Color(0xFF164E6E),
        Color(0x1A0EA5E9), Color(0xFF0284C7), Color(0xFF38BDF8), Color(0xFF082F49), Color(0xFFE0F2FE)
    )
    "نوا" -> ScaleCardColors(
        Color(0xFFF5F3FF), Color(0xFFEDE9FE), Color(0xFF231347), Color(0xFF4C1D95),
        Color(0x1A8B5CF6), Color(0xFF7C3AED), Color(0xFFA78BFA), Color(0xFF2E1065), Color(0xFFEDE9FE)
    )
    "راست پنجگاه" -> ScaleCardColors(
        Color(0xFFF0FDFA), Color(0xFFCCFBF1), Color(0xFF0A2928), Color(0xFF134E4A),
        Color(0x1A14B8A6), Color(0xFF0D9488), Color(0xFF2DD4BF), Color(0xFF042F2E), Color(0xFFCCFBF1)
    )
    else -> ScaleCardColors(
        Color(0xFFF9FAFB), Color(0xFFE5E7EB), Color(0xFF18202C), Color(0xFF374151),
        Color(0x1A6B7280), Color(0xFF4B5563), Color(0xFF9CA3AF), Color(0xFF111827), Color(0xFFF3F4F6)
    )
}

@Composable
fun FavoritesScreen(
    state: KoronosoriUiState,
    onSearchChange: (String) -> Unit,
    onFilterChange: (String?) -> Unit,
    onClearAll: () -> Unit,
    onLoadFavorite: (FavoriteScale) -> Unit,
    onRemoveFavorite: (String) -> Unit,
    onPlayNoteDirectly: (String, String, Int) -> Unit,
    onPlayFavoriteScale: (FavoriteScale) -> Unit,
    onStartEditNote: (FavoriteScale) -> Unit,
    onEditingNoteTextChange: (String) -> Unit,
    onSaveNote: (String, String) -> Unit,
    onCancelEditNote: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val strings = AppStrings.forLang(state.lang)
    val context = LocalContext.current
    var showConfirmClear by remember { mutableStateOf(false) }
    var copiedFavId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(copiedFavId) {
        if (copiedFavId != null) {
            delay(2000L)
            copiedFavId = null
        }
    }

    if (state.favorites.isEmpty()) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            shape = RoundedCornerShape(24.dp),
            color = palette.surface,
            border = BorderStroke(1.dp, if (palette.isDark) Color(0xFF1F2937) else Color(0xFFE5E7EB)),
            shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 28.dp, vertical = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    modifier = Modifier.size(64.dp),
                    shape = CircleShape,
                    color = AmberAccent.copy(alpha = 0.14f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = "⭐️", fontSize = 28.sp)
                    }
                }
                Text(
                    text = strings.emptyFavorites,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp,
                    color = palette.textPrimary,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = strings.emptyFavoritesDesc,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.sp,
                    lineHeight = 20.sp,
                    color = palette.textMuted,
                    textAlign = TextAlign.Center
                )
            }
        }
        return
    }

    val filteredFavorites = state.favorites.filter { fav ->
        val matchesFilter = state.favFilter == null || fav.scaleType == state.favFilter
        if (!matchesFilter) return@filter false
        if (state.favSearch.isBlank()) return@filter true
        val term = state.favSearch.lowercase().trim()
        val label = MusicTheory.getFavoriteLabel(fav, state.lang, state.notation).lowercase()
        val scaleName = (strings.scales[fav.scaleType] ?: fav.scaleType).lowercase()
        val rootName = (strings.notes[fav.root] ?: fav.root).lowercase()
        label.contains(term) || scaleName.contains(term) || rootName.contains(term)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header + Clear All
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (state.lang == AppLanguage.FA) {
                    "نشان‌شده‌ها (${state.favorites.size})"
                } else {
                    "Favorites (${state.favorites.size})"
                },
                fontFamily = VazirmatnFontFamily,
                fontWeight = FontWeight.Black,
                fontSize = 12.sp,
                color = palette.textMuted
            )

            if (state.favorites.size >= 2) {
                if (showConfirmClear) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (palette.isDark) Color(0x33450A0A) else Color(0xFFFEF2F2),
                        border = BorderStroke(1.dp, RoseAccent.copy(alpha = 0.25f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (state.lang == AppLanguage.FA) "مطمئنید؟" else "Sure?",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                                color = RoseAccent
                            )
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xFFEF4444),
                                modifier = Modifier
                                    .clickableWithSound {
                                        onClearAll()
                                        showConfirmClear = false
                                    }
                                    .testTag("confirm_clear_favorites")
                            ) {
                                Text(
                                    text = if (state.lang == AppLanguage.FA) "بله" else "Yes",
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 10.sp,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Text(
                                text = if (state.lang == AppLanguage.FA) "خیر" else "No",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                                color = palette.textMuted,
                                modifier = Modifier
                                    .clickableWithSound { showConfirmClear = false }
                                    .padding(horizontal = 4.dp, vertical = 3.dp)
                            )
                        }
                    }
                } else {
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFFEF4444).copy(alpha = 0.08f),
                        modifier = Modifier
                            .clickableWithSound { showConfirmClear = true }
                            .testTag("clear_all_favorites_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Delete,
                                contentDescription = null,
                                tint = Color(0xFFEF4444),
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = if (state.lang == AppLanguage.FA) "حذف همه" else "Clear All",
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 10.sp,
                                color = Color(0xFFEF4444)
                            )
                        }
                    }
                }
            }
        }

        // Search Field
        OutlinedTextField(
            value = state.favSearch,
            onValueChange = onSearchChange,
            placeholder = {
                Text(
                    text = if (state.lang == AppLanguage.FA) "جستجو در نشان‌شده‌ها..." else "Search favorites...",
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
                if (state.favSearch.isNotEmpty()) {
                    IconButton(onClick = { onSearchChange("") }) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Clear search",
                            tint = palette.textMuted,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = palette.surface,
                unfocusedContainerColor = palette.surface.copy(alpha = 0.85f),
                focusedBorderColor = BrandLime,
                unfocusedBorderColor = palette.cardBorder,
                focusedTextColor = palette.textPrimary,
                unfocusedTextColor = palette.textPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("favorites_search_input")
        )

        // Filter Pills
        val uniqueTypes = state.favorites.map { it.scaleType }.distinct()
        if (uniqueTypes.size > 1) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val allSelected = state.favFilter == null
                Surface(
                    shape = CircleShape,
                    color = if (allSelected) {
                        if (palette.isDark) Color.White else BrandDark
                    } else {
                        palette.surface.copy(alpha = 0.7f)
                    },
                    border = BorderStroke(1.dp, palette.cardBorder),
                    modifier = Modifier
                        .clickableWithSound { onFilterChange(null) }
                        .testTag("fav_filter_all")
                ) {
                    Text(
                        text = if (state.lang == AppLanguage.FA) "همه دستگاه‌ها" else "All Dastgahs",
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 10.sp,
                        color = if (allSelected) {
                            if (palette.isDark) BrandDark else Color.White
                        } else {
                            palette.textMuted
                        },
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                uniqueTypes.forEach { type ->
                    val style = scaleCardColorsFor(type)
                    val isSelected = state.favFilter == type
                    Surface(
                        shape = CircleShape,
                        color = if (isSelected) style.badgeBg else palette.surface.copy(alpha = 0.7f),
                        border = BorderStroke(
                            1.dp,
                            if (isSelected) (if (palette.isDark) Color.White.copy(alpha = 0.25f) else style.borderLight) else palette.cardBorder
                        ),
                        modifier = Modifier.clickableWithSound { onFilterChange(type) }
                    ) {
                        Text(
                            text = strings.scales[type] ?: type,
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 10.sp,
                            color = if (isSelected) {
                                if (palette.isDark) style.badgeTextDark else style.badgeTextLight
                            } else {
                                palette.textMuted
                            },
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // Favorites 2-column Grid
        val rows = filteredFavorites.chunked(2)
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            rows.forEach { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    pair.forEach { fav ->
                        FavoriteCard(
                            modifier = Modifier.weight(1f),
                            fav = fav,
                            state = state,
                            copied = copiedFavId == fav.id,
                            onCardClick = { onLoadFavorite(fav) },
                            onPlayNote = { offset -> onPlayNoteDirectly(fav.root, fav.accidental, offset) },
                            onDelete = { onRemoveFavorite(fav.id) },
                            onCopy = {
                                val favNotes = MusicTheory.getScaleNotes(fav.root, fav.accidental, fav.scaleType)
                                val label = MusicTheory.getFavoriteLabel(fav, state.lang, state.notation)
                                val keySigStr = MusicTheory.computeKeySignature(favNotes, state.lang, state.notation)
                                val noteStr = favNotes.joinToString(" - ") {
                                    MusicTheory.translateNote(it, state.lang, state.notation)
                                }
                                val notesPrefix = if (state.lang == AppLanguage.FA) "نت‌ها: " else "Notes: "
                                val keyPrefix = if (state.lang == AppLanguage.FA) "سرکلید: " else "Key Sig: "
                                val noteLine = if (!fav.note.isNullOrBlank()) {
                                    "\n" + (if (state.lang == AppLanguage.FA) "یادداشت: " else "Note: ") + fav.note
                                } else ""
                                copyToClipboard(context, "$label\n$notesPrefix$noteStr\n$keyPrefix$keySigStr$noteLine")
                                copiedFavId = fav.id
                            },
                            onPlayScale = { onPlayFavoriteScale(fav) },
                            onStartEditNote = { onStartEditNote(fav) },
                            onEditingNoteTextChange = onEditingNoteTextChange,
                            onSaveNote = { onSaveNote(fav.id, state.editingNoteText) },
                            onCancelEditNote = onCancelEditNote
                        )
                    }
                    if (pair.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FavoriteCard(
    modifier: Modifier = Modifier,
    fav: FavoriteScale,
    state: KoronosoriUiState,
    copied: Boolean,
    onCardClick: () -> Unit,
    onPlayNote: (Int) -> Unit,
    onDelete: () -> Unit,
    onCopy: () -> Unit,
    onPlayScale: () -> Unit,
    onStartEditNote: () -> Unit,
    onEditingNoteTextChange: (String) -> Unit,
    onSaveNote: () -> Unit,
    onCancelEditNote: () -> Unit
) {
    val palette = LocalKoronosoriPalette.current
    val strings = AppStrings.forLang(state.lang)
    val style = scaleCardColorsFor(fav.scaleType)
    val favNotes = remember(fav) { MusicTheory.getScaleNotes(fav.root, fav.accidental, fav.scaleType) }
    val keySigStr = MusicTheory.computeKeySignature(favNotes, state.lang, state.notation)
    val label = MusicTheory.getFavoriteLabel(fav, state.lang, state.notation)
    val rawIntervals = MusicTheory.DASTGAH_INTERVALS_MAP[fav.scaleType] ?: MusicTheory.MAHUR_INTERVALS

    Surface(
        modifier = modifier
            .clickableWithSound(onClick = onCardClick)
            .testTag("favorite_card_${fav.id}"),
        shape = RoundedCornerShape(26.dp),
        color = if (palette.isDark) style.bgDark else style.bgLight,
        border = BorderStroke(1.dp, if (palette.isDark) style.borderDark else style.borderLight),
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = style.badgeBg
                ) {
                    Text(
                        text = strings.scales[fav.scaleType] ?: fav.scaleType,
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 9.sp,
                        color = if (palette.isDark) style.badgeTextDark else style.badgeTextLight,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
                Text(text = "📌", fontSize = 11.sp)
            }

            Text(
                text = label,
                fontFamily = VazirmatnFontFamily,
                fontWeight = FontWeight.Black,
                fontSize = 15.sp,
                color = if (palette.isDark) style.titleDark else style.titleLight
            )

            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.MusicNote,
                    contentDescription = null,
                    tint = palette.textMuted,
                    modifier = Modifier
                        .size(12.dp)
                        .padding(top = 2.dp)
                )
                Text(
                    text = (if (state.lang == AppLanguage.FA) "سرکلید: " else "Key Sig: ") + keySigStr,
                    fontFamily = VazirmatnFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 9.5.sp,
                    lineHeight = 14.sp,
                    color = palette.textMuted
                )
            }

            HorizontalDivider(color = palette.cardBorder)

            // Clickable Note Chips (LTR order)
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    favNotes.forEachIndexed { idx, note ->
                        val offset = rawIntervals.getOrElse(idx) { 0 }
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (palette.isDark) Color.Black.copy(alpha = 0.25f) else Color.White.copy(alpha = 0.7f),
                            border = BorderStroke(0.7.dp, palette.cardBorder),
                            modifier = Modifier.clickable { onPlayNote(offset) }
                        ) {
                            Text(
                                text = MusicTheory.translateNote(note, state.lang, state.notation),
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 9.5.sp,
                                color = palette.textSecondary,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = palette.cardBorder)

            // Personal Note Section
            if (state.editingNoteId == fav.id) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedTextField(
                        value = state.editingNoteText,
                        onValueChange = onEditingNoteTextChange,
                        placeholder = {
                            Text(
                                text = strings.notePlaceholder,
                                fontFamily = VazirmatnFontFamily,
                                fontSize = 10.sp
                            )
                        },
                        maxLines = 3,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = palette.surface,
                            unfocusedContainerColor = palette.surface,
                            focusedBorderColor = BrandLime,
                            unfocusedBorderColor = palette.cardBorder,
                            focusedTextColor = palette.textPrimary,
                            unfocusedTextColor = palette.textPrimary
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (state.lang == AppLanguage.FA) "انصراف" else "Cancel",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            color = palette.textMuted,
                            modifier = Modifier
                                .clickableWithSound(onClick = onCancelEditNote)
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (palette.isDark) Color.White else BrandDark,
                            modifier = Modifier.clickableWithSound(onClick = onSaveNote)
                        ) {
                            Text(
                                text = strings.saveNote,
                                fontFamily = VazirmatnFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 10.sp,
                                color = if (palette.isDark) BrandDark else Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    if (!fav.note.isNullOrBlank()) {
                        Text(
                            text = "📝 ${fav.note}",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 10.sp,
                            color = palette.textSecondary,
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Text(
                            text = if (state.lang == AppLanguage.FA) "بدون یادداشت" else "No personal note",
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 9.5.sp,
                            color = palette.textMuted,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Text(
                        text = if (!fav.note.isNullOrBlank()) strings.editNote else "+ ${strings.addNote}",
                        fontFamily = VazirmatnFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 9.5.sp,
                        color = palette.textMuted,
                        modifier = Modifier
                            .clickableWithSound(onClick = onStartEditNote)
                            .padding(start = 6.dp, top = 1.dp)
                    )
                }
            }

            HorizontalDivider(color = palette.cardBorder)

            // Bottom Action Row: Delete | Copy & Play
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier
                        .size(30.dp)
                        .clickableWithSound(onClick = onDelete),
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0x1AEF4444)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.Delete,
                            contentDescription = strings.removeFavorite,
                            tint = Color(0xFFEF4444),
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        modifier = Modifier
                            .size(30.dp)
                            .clickableWithSound(onClick = onCopy),
                        shape = RoundedCornerShape(8.dp),
                        color = if (copied) EmeraldAccent else palette.surface,
                        border = BorderStroke(0.8.dp, palette.cardBorder)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (copied) Icons.Filled.Check else Icons.Filled.ContentCopy,
                                contentDescription = strings.copyTooltip,
                                tint = if (copied) Color.White else palette.textMuted,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .size(30.dp)
                            .clickable(onClick = onPlayScale),
                        shape = RoundedCornerShape(8.dp),
                        color = BrandLime,
                        shadowElevation = 1.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = strings.playScale,
                                tint = BrandDark,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
