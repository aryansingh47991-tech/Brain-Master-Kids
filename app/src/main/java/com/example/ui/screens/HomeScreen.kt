package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LearningCatalog
import com.example.data.LevelCatalog
import com.example.model.AgeGroup
import com.example.model.Difficulty
import com.example.model.GameMode
import com.example.model.MascotCharacter
import com.example.model.MascotMood
import com.example.model.PlayerProgress
import com.example.model.Screen
import com.example.ui.components.AnimatedMascotCharacter
import com.example.ui.components.BouncyCartoonButton
import com.example.ui.components.BrainMaster3DLogo
import com.example.ui.components.MagicalFantasyHomeBackdrop
import com.example.ui.components.RoundIconActionButton
import com.example.ui.components.StatBadgePill
import com.example.ui.theme.BerryPink
import com.example.ui.theme.CardWhite
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeDark
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenDark
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SoftBorder
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshinePale
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineDark
import com.example.ui.theme.TangerineOrange
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    progress: PlayerProgress,
    isDailyCompletedToday: Boolean,
    onPlayClick: () -> Unit,
    onQuickPlayWorld: (Int) -> Unit,
    onBrowseWorldLevels: (GameMode) -> Unit,
    onLevelMapClick: () -> Unit,
    onDailyChallengeClick: () -> Unit,
    onProgressClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onOpenScreen: (Screen) -> Unit,
    onToggleSound: () -> Unit,
    onToggleMusic: () -> Unit,
    onSelectMascot: (MascotCharacter) -> Unit,
    onSelectDifficulty: (Difficulty) -> Unit
) {
    val focusRequester = remember { FocusRequester() }
    var mascotHappyBurst by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        runCatching { focusRequester.requestFocus() }
    }
    LaunchedEffect(mascotHappyBurst) {
        if (mascotHappyBurst) {
            delay(1300)
            mascotHappyBurst = false
        }
    }

    val playPulse by rememberInfiniteTransition(label = "play_glow").animateFloat(
        initialValue = 1f,
        targetValue = 1.035f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "play_scale"
    )

    MagicalFantasyHomeBackdrop {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .focusRequester(focusRequester)
                .focusable()
                .onPreviewKeyEvent { event ->
                    if (event.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
                    when (event.key) {
                        Key.Enter, Key.Spacebar -> {
                            onPlayClick()
                            true
                        }
                        Key.M -> {
                            onToggleSound()
                            true
                        }
                        else -> false
                    }
                }
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar: Stars, Coins, Independent Music Toggle, SFX Toggle, Settings
            Row(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    StatBadgePill(
                        emoji = "⭐",
                        value = "${progress.totalStars}",
                        containerColor = CardWhite.copy(alpha = 0.94f),
                        borderColor = SunshineYellow
                    )
                    StatBadgePill(
                        emoji = "🪙",
                        value = "${progress.coins}",
                        containerColor = CardWhite.copy(alpha = 0.94f),
                        borderColor = TangerineOrange
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    RoundIconActionButton(
                        icon = if (progress.musicEnabled) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                        contentDescription = if (progress.musicEnabled) "Mute background music" else "Enable background music",
                        backgroundColor = if (progress.musicEnabled) GrapeViolet else Color(0xFF93A1BA),
                        onClick = onToggleMusic,
                        testTag = "home_music_button"
                    )
                    RoundIconActionButton(
                        icon = if (progress.soundEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                        contentDescription = if (progress.soundEnabled) "Mute sound effects" else "Enable sound effects",
                        backgroundColor = if (progress.soundEnabled) MeadowGreen else Color(0xFF93A1BA),
                        onClick = onToggleSound,
                        testTag = "home_sound_button"
                    )
                    RoundIconActionButton(
                        icon = Icons.Rounded.Settings,
                        contentDescription = "Settings",
                        backgroundColor = BerryPink,
                        onClick = onSettingsClick,
                        testTag = "home_settings_button"
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            // Large 3D Cartoon Logo
            BrainMaster3DLogo()

            Spacer(Modifier.height(10.dp))

            // Adorable Mascot Family Welcome Stage (Fuzzy, Pandi, Bobo, Leo)
            Surface(
                shape = RoundedCornerShape(30.dp),
                color = CardWhite.copy(alpha = 0.90f),
                shadowElevation = 8.dp,
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
                    .border(3.dp, Color.White, RoundedCornerShape(30.dp))
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Speech bubble from active mascot
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(progress.selectedMascot.accentColor.copy(alpha = 0.16f))
                            .border(1.5.dp, progress.selectedMascot.accentColor.copy(alpha = 0.5f), RoundedCornerShape(50))
                            .padding(horizontal = 14.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = "${progress.selectedMascot.displayName}: \"${progress.selectedMascot.tagline}\"",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = DeepNavy,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    // Interactive 4-Mascot Family Row!
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        MascotCharacter.entries.forEach { pal ->
                            val isSelected = pal == progress.selectedMascot
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .testTag("mascot_pick_${pal.name.lowercase()}")
                                    .pointerHoverIcon(PointerIcon.Hand)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(if (isSelected) pal.accentColor.copy(alpha = 0.14f) else Color.Transparent)
                                    .border(
                                        width = if (isSelected) 2.5.dp else 0.dp,
                                        color = if (isSelected) pal.accentColor else Color.Transparent,
                                        shape = RoundedCornerShape(20.dp)
                                    )
                                    .clickable {
                                        mascotHappyBurst = true
                                        onSelectMascot(pal)
                                    }
                                    .padding(horizontal = 6.dp, vertical = 6.dp)
                            ) {
                                AnimatedMascotCharacter(
                                    character = pal,
                                    mood = if (isSelected && mascotHappyBurst) MascotMood.SOLVED else MascotMood.WELCOMING,
                                    accessory = if (isSelected) progress.equippedAccessory else null,
                                    size = if (isSelected) 76.dp else 62.dp
                                )
                                Text(
                                    text = pal.displayName,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold
                                    ),
                                    color = if (isSelected) pal.accentColor else DeepNavy
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // Big Glowing Pulsing PLAY Button
            Box(
                modifier = Modifier
                    .widthIn(max = 620.dp)
                    .fillMaxWidth()
                    .scale(playPulse)
                    .clip(RoundedCornerShape(30.dp))
                    .background(SunshineYellow.copy(alpha = 0.35f))
                    .padding(5.dp)
            ) {
                BouncyCartoonButton(
                    text = "PLAY  •  Level ${progress.nextPlayableLevel}",
                    icon = Icons.Rounded.PlayArrow,
                    color = MeadowGreen,
                    shadowColor = MeadowGreenDark,
                    height = 66.dp,
                    cornerRadius = 26.dp,
                    onClick = onPlayClick,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "home_play_button"
                )
            }

            Spacer(Modifier.height(12.dp))

            // MY LEARNING WORLD Featured Bilingual Banner (Age 5-7 & Age 8-10)
            Surface(
                onClick = { onOpenScreen(Screen.LearningHome) },
                shape = RoundedCornerShape(28.dp),
                shadowElevation = 8.dp,
                color = Color.Transparent,
                modifier = Modifier
                    .testTag("home_learning_world_button")
                    .pointerHoverIcon(PointerIcon.Hand)
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
                    .border(3.dp, Color.White, RoundedCornerShape(28.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(SkyPrimary, GrapeViolet, BerryPink)
                            )
                        )
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color.White.copy(alpha = 0.24f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "🌈", fontSize = 32.sp)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "MY LEARNING WORLD",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                color = Color.White
                            )
                            Text(
                                text = "Age 5–7 & Age 8–10 • Hindi & English Voice • ${progress.completedLessonIds.size}/${LearningCatalog.allLessons.size} Lessons",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White.copy(alpha = 0.94f)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(SunshineYellow)
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = "LEARN ▶",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = DeepNavy
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // KIDS SUPER APP HUB (Studios, Academies, Quick Lessons, Adventures & Parents)
            SuperAppHubSection(
                progress = progress,
                onOpenScreen = onOpenScreen,
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
            )

            Spacer(Modifier.height(14.dp))

            // Quick Difficulty Switcher (Easy / Medium / Hard)
            DifficultySelectorBar(
                selected = progress.difficulty,
                onSelect = onSelectDifficulty,
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            // Daily Brain Challenge Reward Card
            Surface(
                onClick = onDailyChallengeClick,
                shape = RoundedCornerShape(26.dp),
                color = SunshinePale,
                shadowElevation = 5.dp,
                modifier = Modifier
                    .testTag("home_daily_challenge_button")
                    .pointerHoverIcon(PointerIcon.Hand)
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
                    .border(3.dp, SunshineYellow, RoundedCornerShape(26.dp))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(Brush.verticalGradient(listOf(SunshineYellow, TangerineOrange))),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CalendarMonth,
                            contentDescription = "Daily Brain Challenge",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Daily Brain Challenge",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = DeepNavy
                        )
                        Text(
                            text = if (isDailyCompletedToday) {
                                "Cleared Today! Streak: ${progress.dailyStreak} 🔥"
                            } else {
                                "3 surprise worlds • Win +50 bonus coins!"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedSlate
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (isDailyCompletedToday) MeadowGreen else TangerineOrange)
                            .padding(horizontal = 14.dp, vertical = 7.dp)
                    ) {
                        Text(
                            text = if (isDailyCompletedToday) "Done ✓" else "CLAIM!",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Six Beautiful Magical Game-Mode World Cards directly on the Home Screen!
            Row(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "✨ Choose a Magical World",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = DeepNavy
                )
                Text(
                    text = "${progress.completedLevelCount}/${PlayerProgress.TOTAL_LEVELS}",
                    style = MaterialTheme.typography.labelLarge,
                    color = GrapeViolet
                )
            }

            Spacer(Modifier.height(10.dp))

            BoxWithConstraints(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
            ) {
                val columns = if (maxWidth >= 600.dp) 3 else 2
                val rows = GameMode.entries.chunked(columns)
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    rows.forEach { rowModes ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rowModes.forEach { mode ->
                                val modeLevels = LevelCatalog.getLevelsForMode(mode)
                                val earnedStars = modeLevels.sumOf { progress.levelStars[it.id] ?: 0 }
                                val nextLevelInMode = modeLevels.firstOrNull {
                                    it.id in progress.unlockedLevels && (progress.levelStars[it.id] ?: 0) == 0
                                } ?: modeLevels.first()

                                HomeWorldCard(
                                    mode = mode,
                                    earnedStars = earnedStars,
                                    maxStars = modeLevels.size * 3,
                                    onPlayNow = { onQuickPlayWorld(nextLevelInMode.id) },
                                    onOpenWorldMap = { onBrowseWorldLevels(mode) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            repeat(columns - rowModes.size) {
                                Spacer(Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // 300-Level Adventure Map & Progress/Rewards Row
            Row(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BouncyCartoonButton(
                    text = "300 Levels",
                    icon = Icons.Rounded.Map,
                    color = GrapeViolet,
                    shadowColor = GrapeDark,
                    height = 56.dp,
                    onClick = onLevelMapClick,
                    modifier = Modifier.weight(1f),
                    testTag = "home_level_map_button"
                )
                BouncyCartoonButton(
                    text = "Rewards",
                    icon = Icons.Rounded.EmojiEvents,
                    color = TangerineOrange,
                    shadowColor = TangerineDark,
                    height = 56.dp,
                    onClick = onProgressClick,
                    modifier = Modifier.weight(1f),
                    testTag = "home_progress_button"
                )
            }

            Spacer(Modifier.height(18.dp))
        }
    }
}

@Composable
private fun HomeWorldCard(
    mode: GameMode,
    earnedStars: Int,
    maxStars: Int,
    onPlayNow: () -> Unit,
    onOpenWorldMap: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(26.dp),
        color = CardWhite.copy(alpha = 0.96f),
        shadowElevation = 6.dp,
        modifier = modifier
            .testTag("home_world_${mode.name.lowercase()}")
            .pointerHoverIcon(PointerIcon.Hand)
            .border(3.dp, mode.accentColor.copy(alpha = 0.72f), RoundedCornerShape(26.dp))
            .clickable(onClick = onPlayNow)
    ) {
        Column {
            // Vivid 3D-styled World Header Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(listOf(mode.accentColor, mode.darkColor))
                    )
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = mode.badgeEmoji, fontSize = 28.sp)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color.White.copy(alpha = 0.24f))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = "⭐ $earnedStars/$maxStars",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = Color.White
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = mode.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = DeepNavy,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = mode.worldName,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = mode.darkColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .testTag("world_play_${mode.name.lowercase()}")
                            .weight(1f)
                            .defaultMinSize(minHeight = 48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(mode.accentColor)
                            .clickable(onClick = onPlayNow),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Play",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (mode == GameMode.LOGIC_CHALLENGE) DeepNavy else Color.White
                        )
                    }
                    Box(
                        modifier = Modifier
                            .testTag("world_levels_${mode.name.lowercase()}")
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(mode.paleColor)
                            .clickable(onClick = onOpenWorldMap)
                            .padding(horizontal = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "50",
                            style = MaterialTheme.typography.labelLarge,
                            color = mode.darkColor
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DifficultySelectorBar(
    selected: Difficulty,
    onSelect: (Difficulty) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = CardWhite.copy(alpha = 0.94f),
        shadowElevation = 3.dp,
        modifier = modifier.border(2.dp, SoftBorder, RoundedCornerShape(22.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Difficulty.entries.forEach { diff ->
                val isSelected = diff == selected
                Box(
                    modifier = Modifier
                        .testTag("difficulty_chip_${diff.name.lowercase()}")
                        .pointerHoverIcon(PointerIcon.Hand)
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (isSelected) diff.starColor else Color.Transparent)
                        .clickable { onSelect(diff) }
                        .padding(vertical = 8.dp, horizontal = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = diff.label,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isSelected) Color.White else MutedSlate,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

private data class SuperAppTile(
    val tag: String,
    val emoji: String,
    val title: String,
    val accent: Color,
    val destination: Screen
)

@Composable
private fun SuperAppHubSection(
    progress: PlayerProgress,
    onOpenScreen: (Screen) -> Unit,
    modifier: Modifier = Modifier
) {
    val tiles = remember {
        listOf(
            SuperAppTile("hub_abc", "🔤", "ABC Phonics", SkyPrimary, Screen.LessonActivity("a_abc_az")),
            SuperAppTile("hub_hindi", "🪷", "Hindi अ–ज्ञ", TangerineOrange, Screen.LessonActivity("a_hindi_swar")),
            SuperAppTile("hub_numbers", "🔢", "Numbers 1–100", MeadowGreen, Screen.LessonActivity("a_numbers_1_100")),
            SuperAppTile("hub_maths", "🚀", "Smart Maths", GrapeViolet, Screen.AgeGroupDashboard(AgeGroup.SMART_LEARNERS)),
            SuperAppTile("hub_brain_games", "🧩", "Brain Games", BerryPink, Screen.ModeSelect),
            SuperAppTile("hub_drawing", "🎨", "Drawing Studio", Color(0xFFE91E63), Screen.DrawingStudio),
            SuperAppTile("hub_music", "🎹", "Music Studio", Color(0xFF7B1FA2), Screen.MusicStudio),
            SuperAppTile("hub_stories", "📖", "Story World", Color(0xFF3949AB), Screen.StoryWorld),
            SuperAppTile("hub_chef", "👩‍🍳", "Little Chef", TangerineOrange, Screen.LittleChef),
            SuperAppTile("hub_science", "🧪", "Science Lab", Color(0xFF00897B), Screen.ScienceLab),
            SuperAppTile("hub_explorer", "🌍", "World Explorer", SkyPrimary, Screen.WorldExplorer),
            SuperAppTile("hub_coding", "🤖", "Coding World", Color(0xFF5E35B1), Screen.CodingWorld),
            SuperAppTile("hub_life_skills", "🚦", "Life Skills", MeadowGreen, Screen.LifeSkills),
            SuperAppTile("hub_money", "💰", "Smart Money", SunshineGold, Screen.SmartMoney),
            SuperAppTile("hub_adventures", "🗺️", "Adventures", BerryPink, Screen.AdventureWorlds),
            SuperAppTile("hub_avatar", "🦊", "Avatar Studio", TangerineOrange, Screen.AvatarStudio),
            SuperAppTile("hub_missions", "🎯", "Daily Missions", Color(0xFFD81B60), Screen.DailyMissions),
            SuperAppTile("hub_revision", "🔁", "Smart Revision", SkyPrimary, Screen.SmartRevision),
            SuperAppTile("hub_certificates", "🏅", "Certificates", SunshineGold, Screen.Certificates),
            SuperAppTile("hub_parents", "🔒", "Parents", DeepNavy, Screen.ParentDashboard)
        )
    }

    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "🚀 Kids Super App Hub",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                color = DeepNavy
            )
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(CardWhite.copy(alpha = 0.92f))
                    .border(1.5.dp, SunshineYellow, RoundedCornerShape(50))
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "⚡ ${progress.xpPoints} XP",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = DeepNavy
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val cols = when {
                maxWidth >= 640.dp -> 5
                maxWidth >= 460.dp -> 4
                else -> 3
            }
            val rows = tiles.chunked(cols)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                rows.forEach { rowTiles ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowTiles.forEach { tile ->
                            Surface(
                                onClick = { onOpenScreen(tile.destination) },
                                shape = RoundedCornerShape(20.dp),
                                color = CardWhite.copy(alpha = 0.96f),
                                shadowElevation = 4.dp,
                                modifier = Modifier
                                    .testTag(tile.tag)
                                    .pointerHoverIcon(PointerIcon.Hand)
                                    .weight(1f)
                                    .defaultMinSize(minHeight = 80.dp)
                                    .border(2.dp, tile.accent.copy(alpha = 0.55f), RoundedCornerShape(20.dp))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 6.dp, vertical = 10.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(tile.accent.copy(alpha = 0.16f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(text = tile.emoji, fontSize = 21.sp)
                                    }
                                    Spacer(Modifier.height(5.dp))
                                    Text(
                                        text = tile.title,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                        color = DeepNavy,
                                        textAlign = TextAlign.Center,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                        repeat(cols - rowTiles.size) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}
