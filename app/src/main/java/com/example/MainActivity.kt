package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.model.AppView
import com.example.ui.components.KoronosoriBottomNavBar
import com.example.ui.components.SplashScreenOverlay
import com.example.ui.components.TopHeaderBar
import com.example.ui.screens.CalculatorScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.InfoHubScreen
import com.example.ui.screens.MetronomeScreen
import com.example.ui.screens.SupportScreen
import com.example.ui.screens.TipsScreen
import com.example.ui.theme.KoronosoriTheme
import com.example.ui.theme.LocalKoronosoriPalette
import com.example.ui.theme.VazirmatnFontFamily
import com.example.viewmodel.KoronosoriViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: KoronosoriViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val metronomeState by viewModel.metronomeState.collectAsStateWithLifecycle()

            LaunchedEffect(uiState.darkMode) {
                enableEdgeToEdge(
                    statusBarStyle = if (uiState.darkMode) {
                        SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
                    },
                    navigationBarStyle = if (uiState.darkMode) {
                        SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
                    }
                )
            }

            KoronosoriTheme(darkMode = uiState.darkMode) {
                val layoutDir = if (uiState.lang == AppLanguage.FA) LayoutDirection.Rtl else LayoutDirection.Ltr
                CompositionLocalProvider(LocalLayoutDirection provides layoutDir) {
                    KoronosoriAppRoot(
                        viewModel = viewModel,
                        uiState = uiState,
                        metronomeState = metronomeState
                    )
                }
            }
        }
    }
}

@Composable
private fun KoronosoriAppRoot(
    viewModel: KoronosoriViewModel,
    uiState: com.example.viewmodel.KoronosoriUiState,
    metronomeState: com.example.viewmodel.MetronomeUiState
) {
    val palette = LocalKoronosoriPalette.current
    val strings = AppStrings.forLang(uiState.lang)

    BackHandler(enabled = uiState.currentView != AppView.HOME) {
        viewModel.navigateTo(AppView.HOME)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = palette.background,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                KoronosoriBottomNavBar(
                    lang = uiState.lang,
                    currentView = uiState.currentView,
                    favoritesCount = uiState.favorites.size,
                    onSelectView = { view -> viewModel.navigateTo(view) }
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .windowInsetsPadding(WindowInsets.statusBars),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 560.dp)
                        .fillMaxSize()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    TopHeaderBar(
                        lang = uiState.lang,
                        notation = uiState.notation,
                        darkMode = uiState.darkMode,
                        isTipsActive = uiState.currentView == AppView.TIPS,
                        onToggleLang = viewModel::toggleLanguage,
                        onToggleNotation = viewModel::toggleNotation,
                        onToggleDarkMode = viewModel::toggleDarkMode,
                        onToggleTips = viewModel::toggleTipsView,
                        onLogoClick = { viewModel.navigateTo(AppView.HOME) }
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    val saveableStateHolder = rememberSaveableStateHolder()
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        AnimatedContent(
                            targetState = uiState.currentView,
                            modifier = Modifier.fillMaxSize(),
                            transitionSpec = {
                                (fadeIn(tween(110)) togetherWith fadeOut(tween(75)))
                                    .using(null)
                            },
                            label = "main_view_transition"
                        ) { targetView ->
                            saveableStateHolder.SaveableStateProvider(targetView) {
                                Box(modifier = Modifier.fillMaxSize()) {
                                    when (targetView) {
                                AppView.HOME -> CalculatorScreen(
                                    state = uiState,
                                    onSelectScale = viewModel::selectScaleType,
                                    onSelectRoot = viewModel::selectRoot,
                                    onSelectAccidental = viewModel::selectAccidental,
                                    onShowScaleInfo = viewModel::setShowScaleInfoModal,
                                    onPlayScale = viewModel::playScale,
                                    onPlayScaleLoop = viewModel::playScaleLoop,
                                    onToggleFavorite = viewModel::toggleCurrentFavorite,
                                    onPlayNoteAtIndex = viewModel::playSingleNoteByIndex,
                                    onOpenSupport = { viewModel.navigateTo(AppView.SUPPORT) }
                                )

                                AppView.FAVORITES -> FavoritesScreen(
                                    state = uiState,
                                    onSearchChange = viewModel::updateFavSearch,
                                    onFilterChange = viewModel::updateFavFilter,
                                    onClearAll = viewModel::clearAllFavorites,
                                    onLoadFavorite = viewModel::loadFavorite,
                                    onRemoveFavorite = viewModel::removeFavorite,
                                    onPlayNoteDirectly = viewModel::playSingleNoteDirectly,
                                    onPlayFavoriteScale = viewModel::playFavoriteScaleDirectly,
                                    onStartEditNote = viewModel::startEditingNote,
                                    onEditingNoteTextChange = viewModel::updateEditingNoteText,
                                    onSaveNote = viewModel::saveFavoriteNote,
                                    onCancelEditNote = viewModel::cancelEditingNote
                                )

                                AppView.METRONOME -> MetronomeScreen(
                                    lang = uiState.lang,
                                    state = metronomeState,
                                    onNumeratorChange = viewModel::setNumerator,
                                    onStepDenominator = viewModel::stepDenominator,
                                    onBpmChange = viewModel::setBpm,
                                    onAdjustBpm = viewModel::adjustBpm,
                                    onCycleBeatStrength = viewModel::cycleBeatStrength,
                                    onApplyPreset = viewModel::applyRhythmPreset,
                                    onTogglePlay = viewModel::toggleMetronome,
                                    onTapTempo = viewModel::handleTapTempo,
                                    onSoundTypeChange = viewModel::setSoundType,
                                    onToggleMute = viewModel::toggleMute
                                )

                                AppView.INFO_HUB -> InfoHubScreen(
                                    lang = uiState.lang,
                                    appVersion = uiState.appVersion,
                                    activeTab = uiState.infoSubTab,
                                    onSelectTab = viewModel::setInfoSubTab
                                )

                                AppView.SUPPORT -> SupportScreen(
                                    lang = uiState.lang,
                                    onBack = { viewModel.navigateTo(AppView.HOME) }
                                )

                                AppView.TIPS -> TipsScreen(
                                    lang = uiState.lang,
                                    onBack = { viewModel.navigateTo(AppView.HOME) }
                                )
                                    }
                                }
                            }
                        }
                    }

                    // Compact Footer
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp, bottom = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .width(48.dp)
                                .height(3.dp)
                                .clip(CircleShape)
                                .background(
                                    if (palette.isDark) Color(0xFF1F2937) else Color(0xFFE5E7EB)
                                )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = strings.footer,
                            fontFamily = VazirmatnFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = 9.5.sp,
                            color = palette.textMuted,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        SplashScreenOverlay(
            visible = uiState.showSplash,
            appVersion = uiState.appVersion,
            onDismiss = viewModel::dismissSplash
        )
    }
}
