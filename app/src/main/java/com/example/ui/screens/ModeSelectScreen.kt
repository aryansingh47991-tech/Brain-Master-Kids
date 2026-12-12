package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LevelCatalog
import com.example.model.Difficulty
import com.example.model.ExtraBrainMode
import com.example.model.GameMode
import com.example.model.PlayerProgress
import com.example.ui.components.RoundIconActionButton
import com.example.ui.components.StorybookBackground
import com.example.ui.theme.CardWhite
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.SkyLight
import com.example.ui.theme.SkyPrimary

@Composable
fun ModeSelectScreen(
    progress: PlayerProgress,
    onSelectDifficulty: (Difficulty) -> Unit,
    onModeChosen: (GameMode) -> Unit,
    onQuickPlayMode: (Int) -> Unit,
    onOpenExtraGame: (ExtraBrainMode) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    StorybookBackground(topColor = SkyLight, bottomColor = Color(0xFFFFFDF5)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RoundIconActionButton(
                    icon = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    backgroundColor = SkyPrimary,
                    onClick = onBack,
                    testTag = "mode_select_back_button"
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Select Game Mode",
                        style = MaterialTheme.typography.headlineLarge,
                        color = DeepNavy
                    )
                    Text(
                        text = "Pick any brain adventure to play!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedSlate
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            DifficultySelectorBar(
                selected = progress.difficulty,
                onSelect = onSelectDifficulty,
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            BoxWithConstraints(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
            ) {
                val columns = if (maxWidth >= 620.dp) 3 else 2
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
                                val maxStars = modeLevels.size * 3
                                val nextLevelInMode = modeLevels.firstOrNull {
                                    it.id in progress.unlockedLevels && (progress.levelStars[it.id] ?: 0) == 0
                                } ?: modeLevels.first()

                                GameModeCard(
                                    mode = mode,
                                    earnedStars = earnedStars,
                                    maxStars = maxStars,
                                    levelCount = modeLevels.size,
                                    onPlayNow = { onQuickPlayMode(nextLevelInMode.id) },
                                    onBrowseLevels = { onModeChosen(mode) },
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

            Spacer(Modifier.height(20.dp))

            // 4 Bonus Playable Brain Games (Sudoku, Word Search, Maze Explorer, Odd One Out)
            Column(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = "🧩 Bonus Brain Games",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = DeepNavy
                )
                Text(
                    text = "4 extra playable brain workouts with instant coin rewards!",
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedSlate
                )
                Spacer(Modifier.height(10.dp))

                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val cols = if (maxWidth >= 620.dp) 4 else 2
                    val extraRows = ExtraBrainMode.entries.chunked(cols)
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        extraRows.forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                rowItems.forEach { extra ->
                                    Surface(
                                        onClick = { onOpenExtraGame(extra) },
                                        shape = RoundedCornerShape(24.dp),
                                        color = CardWhite,
                                        shadowElevation = 5.dp,
                                        modifier = Modifier
                                            .testTag("extra_mode_${extra.name.lowercase()}")
                                            .weight(1f)
                                            .border(3.dp, extra.accentColor.copy(alpha = 0.65f), RoundedCornerShape(24.dp))
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(14.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(48.dp)
                                                    .clip(RoundedCornerShape(14.dp))
                                                    .background(extra.accentColor.copy(alpha = 0.16f))
                                                    .border(2.dp, extra.accentColor, RoundedCornerShape(14.dp)),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(text = extra.emoji, fontSize = 24.sp)
                                            }
                                            Text(
                                                text = extra.title,
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                                color = DeepNavy,
                                                maxLines = 1
                                            )
                                            Text(
                                                text = extra.subtitle,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MutedSlate,
                                                minLines = 2,
                                                maxLines = 2
                                            )
                                            Spacer(Modifier.height(2.dp))
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .defaultMinSize(minHeight = 48.dp)
                                                    .clip(RoundedCornerShape(14.dp))
                                                    .background(extra.accentColor),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = "Play Now",
                                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                                    color = Color.White
                                                )
                                            }
                                        }
                                    }
                                }
                                repeat(cols - rowItems.size) {
                                    Spacer(Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun GameModeCard(
    mode: GameMode,
    earnedStars: Int,
    maxStars: Int,
    levelCount: Int,
    onPlayNow: () -> Unit,
    onBrowseLevels: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(26.dp),
        color = CardWhite,
        shadowElevation = 5.dp,
        modifier = modifier
            .testTag("mode_card_${mode.name.lowercase()}")
            .border(3.dp, mode.accentColor.copy(alpha = 0.65f), RoundedCornerShape(26.dp))
            .clickable(onClick = onPlayNow)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(mode.paleColor)
                        .border(2.dp, mode.accentColor, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = mode.badgeEmoji,
                        fontSize = if (mode.badgeEmoji.length > 2) 16.sp else 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = mode.darkColor
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(mode.paleColor)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "⭐ $earnedStars/$maxStars",
                        style = MaterialTheme.typography.labelSmall,
                        color = DeepNavy
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            Text(
                text = mode.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = DeepNavy,
                maxLines = 1
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = mode.description,
                style = MaterialTheme.typography.bodySmall,
                color = MutedSlate,
                minLines = 2,
                maxLines = 2
            )

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .testTag("mode_play_${mode.name.lowercase()}")
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(mode.accentColor)
                        .clickable(onClick = onPlayNow)
                        .padding(vertical = 8.dp),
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
                        .testTag("mode_levels_${mode.name.lowercase()}")
                        .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(mode.paleColor)
                        .clickable(onClick = onBrowseLevels)
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$levelCount",
                        style = MaterialTheme.typography.labelLarge,
                        color = mode.darkColor
                    )
                }
            }
        }
    }
}
