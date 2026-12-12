package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LevelCatalog
import com.example.model.GameMode
import com.example.model.LevelConfig
import com.example.model.PlayerProgress
import com.example.ui.components.GameWorldBackdrop
import com.example.ui.components.MagicalFantasyHomeBackdrop
import com.example.ui.components.RoundIconActionButton
import com.example.ui.components.StarRow
import com.example.ui.theme.CardWhite
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.SoftBorder

@Composable
fun LevelMapScreen(
    initialFilter: GameMode?,
    progress: PlayerProgress,
    onSelectLevel: (Int) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    var selectedFilter by remember(initialFilter) { mutableStateOf(initialFilter) }
    val levels = remember(selectedFilter) {
        if (selectedFilter == null) LevelCatalog.allLevels
        else LevelCatalog.getLevelsForMode(selectedFilter!!)
    }

    val mapContent: @Composable () -> Unit = {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RoundIconActionButton(
                    icon = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    backgroundColor = selectedFilter?.accentColor ?: GrapeViolet,
                    onClick = onBack,
                    testTag = "level_map_back_button"
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = selectedFilter?.worldName ?: "300-Level Adventure",
                        style = MaterialTheme.typography.headlineLarge,
                        color = DeepNavy
                    )
                    Text(
                        text = "${progress.completedLevelCount}/${PlayerProgress.TOTAL_LEVELS} Completed • ⭐ ${progress.totalStars}/${PlayerProgress.MAX_TOTAL_STARS}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedSlate
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Horizontal filter chips: All 300 + each of the 6 magical worlds
            Row(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChipPill(
                    label = "✨ All 300",
                    isSelected = selectedFilter == null,
                    activeColor = GrapeViolet,
                    onClick = { selectedFilter = null }
                )
                GameMode.entries.forEach { mode ->
                    FilterChipPill(
                        label = "${mode.badgeEmoji} ${mode.shortTitle}",
                        isSelected = selectedFilter == mode,
                        activeColor = mode.accentColor,
                        onClick = { selectedFilter = mode }
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 104.dp),
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(levels, key = { it.id }) { level ->
                    val unlocked = level.id in progress.unlockedLevels
                    val stars = progress.levelStars[level.id] ?: 0
                    LevelNodeTile(
                        level = level,
                        isUnlocked = unlocked,
                        stars = stars,
                        onClick = { if (unlocked) onSelectLevel(level.id) }
                    )
                }
            }
        }
    }

    val activeWorld = selectedFilter
    if (activeWorld != null) {
        GameWorldBackdrop(mode = activeWorld, content = mapContent)
    } else {
        MagicalFantasyHomeBackdrop(content = mapContent)
    }
}

@Composable
private fun FilterChipPill(
    label: String,
    isSelected: Boolean,
    activeColor: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .pointerHoverIcon(PointerIcon.Hand)
            .defaultMinSize(minHeight = 48.dp)
            .clip(RoundedCornerShape(50))
            .background(if (isSelected) activeColor else CardWhite.copy(alpha = 0.94f))
            .border(
                width = 2.dp,
                color = if (isSelected) Color.White else SoftBorder,
                shape = RoundedCornerShape(50)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = if (isSelected) Color.White else DeepNavy
        )
    }
}

@Composable
private fun LevelNodeTile(
    level: LevelConfig,
    isUnlocked: Boolean,
    stars: Int,
    onClick: () -> Unit
) {
    val bgColor = if (isUnlocked) CardWhite.copy(alpha = 0.96f) else Color(0xFFEAEFF8).copy(alpha = 0.90f)
    val borderColor = if (isUnlocked) level.mode.accentColor else SoftBorder

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = bgColor,
        shadowElevation = if (isUnlocked) 5.dp else 0.dp,
        modifier = Modifier
            .testTag("level_tile_${level.id}")
            .pointerHoverIcon(if (isUnlocked) PointerIcon.Hand else PointerIcon.Default)
            .border(2.5.dp, borderColor, RoundedCornerShape(22.dp))
            .clickable(enabled = isUnlocked, onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (isUnlocked) level.mode.accentColor else Color(0xFFCBD5E8)),
                contentAlignment = Alignment.Center
            ) {
                if (isUnlocked) {
                    Text(
                        text = level.id.toString(),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 17.sp
                        ),
                        color = if (level.mode == GameMode.LOGIC_CHALLENGE) DeepNavy else Color.White
                    )
                } else {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = "Locked level",
                        tint = MutedSlate,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Text(
                text = level.title,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = if (isUnlocked) DeepNavy else MutedSlate,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )

            Text(
                text = "${level.mode.badgeEmoji} ${level.mode.shortTitle}",
                style = MaterialTheme.typography.labelSmall,
                color = if (isUnlocked) level.mode.darkColor else MutedSlate,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            StarRow(stars = stars, starSize = 16.dp)
        }
    }
}
