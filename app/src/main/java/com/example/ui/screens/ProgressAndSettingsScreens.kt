package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.VoiceOverOff
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Difficulty
import com.example.model.MascotAccessory
import com.example.model.MascotCharacter
import com.example.model.MascotMood
import com.example.model.PlayerProgress
import com.example.ui.components.AnimatedMascotCharacter
import com.example.ui.components.BouncyCartoonButton
import com.example.ui.components.MagicalFantasyHomeBackdrop
import com.example.ui.components.RoundIconActionButton
import com.example.ui.theme.BerryPale
import com.example.ui.theme.BerryPink
import com.example.ui.theme.CardWhite
import com.example.ui.theme.CoralRed
import com.example.ui.theme.CoralRedDark
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowPale
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SoftBorder
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshinePale
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.TangerinePale
import kotlinx.coroutines.delay

private data class TrophyBadge(
    val emoji: String,
    val title: String,
    val requirement: String,
    val isUnlocked: Boolean
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProgressRewardsScreen(
    progress: PlayerProgress,
    onSelectMascot: (MascotCharacter) -> Unit,
    onBuyOrEquipAccessory: (MascotAccessory) -> Boolean,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    var rewardMood by remember { mutableStateOf(MascotMood.WELCOMING) }
    var rewardNotice by remember { mutableStateOf("Choose your pal & spend coins on fun hats!") }

    LaunchedEffect(rewardMood) {
        if (rewardMood == MascotMood.REWARD_EARNED || rewardMood == MascotMood.WRONG) {
            delay(1600)
            rewardMood = MascotMood.WELCOMING
        }
    }

    val trophies = remember(progress) {
        listOf(
            TrophyBadge("🌟", "First Spark", "Complete 1 level", progress.completedLevelCount >= 1),
            TrophyBadge("🧩", "Puzzle Explorer", "Solve 5 puzzles", progress.totalPuzzlesSolved >= 5),
            TrophyBadge("🔥", "Daily Champ", "Finish a Daily Challenge", progress.dailyStreak >= 1),
            TrophyBadge("⭐", "Star Hunter", "Earn 30 stars", progress.totalStars >= 30),
            TrophyBadge("🪙", "Coin Collector", "Hold 100+ coins", progress.coins >= 100),
            TrophyBadge("👑", "Brain Master", "Beat 50 levels", progress.completedLevelCount >= 50)
        )
    }

    MagicalFantasyHomeBackdrop {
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
                    .widthIn(max = 680.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RoundIconActionButton(
                    icon = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    backgroundColor = TangerineOrange,
                    onClick = onBack,
                    testTag = "progress_back_button"
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Progress & Rewards",
                        style = MaterialTheme.typography.headlineLarge,
                        color = DeepNavy
                    )
                    Text(
                        text = rewardNotice,
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedSlate
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            // Overview Stats Card with reactive active mascot
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = CardWhite.copy(alpha = 0.96f),
                shadowElevation = 6.dp,
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
                    .border(3.dp, SunshineYellow, RoundedCornerShape(28.dp))
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        AnimatedMascotCharacter(
                            character = progress.selectedMascot,
                            mood = rewardMood,
                            accessory = progress.equippedAccessory,
                            size = 88.dp
                        )
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 14.dp)
                        ) {
                            Text(
                                text = "Adventure Progress",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepNavy
                            )
                            Text(
                                text = "${progress.completedLevelCount} of ${PlayerProgress.TOTAL_LEVELS} Levels Cleared",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedSlate
                            )
                            Spacer(Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = { progress.completedLevelCount / PlayerProgress.TOTAL_LEVELS.toFloat() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(12.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = MeadowGreen,
                                trackColor = Color(0xFFE7EEF8)
                            )
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        StatMiniBox("⭐", "${progress.totalStars}", "Stars", SunshinePale)
                        StatMiniBox("🪙", "${progress.coins}", "Coins", TangerinePale)
                        StatMiniBox("⚡", "${progress.totalScore}", "Score", MeadowPale)
                        StatMiniBox("🔥", "${progress.dailyStreak}", "Streak", BerryPale)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Mascot Family Picker
            Text(
                text = "🐾 Pick Your Mascot Pal",
                style = MaterialTheme.typography.headlineSmall,
                color = DeepNavy,
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MascotCharacter.entries.forEach { pal ->
                    val chosen = pal == progress.selectedMascot
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (chosen) pal.accentColor.copy(alpha = 0.18f) else CardWhite.copy(alpha = 0.94f),
                        shadowElevation = if (chosen) 4.dp else 1.dp,
                        modifier = Modifier
                            .weight(1f)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .border(
                                width = if (chosen) 3.dp else 1.5.dp,
                                color = if (chosen) pal.accentColor else SoftBorder,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable {
                                rewardMood = MascotMood.REWARD_EARNED
                                rewardNotice = "${pal.displayName} joined your team! ✨"
                                onSelectMascot(pal)
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            AnimatedMascotCharacter(
                                character = pal,
                                mood = if (chosen) MascotMood.SOLVED else MascotMood.WELCOMING,
                                size = 56.dp
                            )
                            Text(
                                text = pal.displayName,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = DeepNavy
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            // Mascot Reward Hat Shop
            Text(
                text = "🎩 Mascot Reward Shop",
                style = MaterialTheme.typography.headlineSmall,
                color = DeepNavy,
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            FlowRow(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MascotAccessory.entries.forEach { acc ->
                    val owned = acc in progress.unlockedAccessories
                    val equipped = progress.equippedAccessory == acc
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (equipped) MeadowPale else CardWhite.copy(alpha = 0.96f),
                        shadowElevation = 3.dp,
                        modifier = Modifier
                            .testTag("accessory_${acc.name.lowercase()}")
                            .pointerHoverIcon(PointerIcon.Hand)
                            .width(108.dp)
                            .border(
                                width = if (equipped) 3.dp else 2.dp,
                                color = if (equipped) MeadowGreen else SoftBorder,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable {
                                val ok = onBuyOrEquipAccessory(acc)
                                if (ok) {
                                    rewardMood = MascotMood.REWARD_EARNED
                                    rewardNotice = "${progress.selectedMascot.displayName} loves the ${acc.title}! 🎉"
                                } else {
                                    rewardMood = MascotMood.WRONG
                                    rewardNotice = "Earn ${acc.costCoins - progress.coins} more coins to unlock ${acc.title}!"
                                }
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = acc.emoji, fontSize = 30.sp)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = acc.title,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = DeepNavy,
                                maxLines = 1
                            )
                            Spacer(Modifier.height(4.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(
                                        when {
                                            equipped -> MeadowGreen
                                            owned -> SkyPrimary
                                            progress.coins >= acc.costCoins -> SunshineYellow
                                            else -> Color(0xFFE0E6F2)
                                        }
                                    )
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = when {
                                        equipped -> "Wearing"
                                        owned -> "Wear"
                                        else -> "🪙 ${acc.costCoins}"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (equipped || owned) Color.White else DeepNavy
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            // Achievement Badges
            Text(
                text = "🏆 Achievement Badges",
                style = MaterialTheme.typography.headlineSmall,
                color = DeepNavy,
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            Column(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                trophies.forEach { badge ->
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (badge.isUnlocked) CardWhite.copy(alpha = 0.96f) else Color(0xFFF0F3FA).copy(alpha = 0.90f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                width = 2.dp,
                                color = if (badge.isUnlocked) SunshineYellow else SoftBorder,
                                shape = RoundedCornerShape(20.dp)
                            )
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = if (badge.isUnlocked) badge.emoji else "🔒",
                                fontSize = 28.sp
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = badge.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (badge.isUnlocked) DeepNavy else MutedSlate
                                )
                                Text(
                                    text = badge.requirement,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MutedSlate
                                )
                            }
                            if (badge.isUnlocked) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .background(MeadowGreen)
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text("Earned ✓", style = MaterialTheme.typography.labelSmall, color = Color.White)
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
private fun StatMiniBox(emoji: String, value: String, label: String, bg: Color) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(bg)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = emoji, fontSize = 18.sp)
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = DeepNavy
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MutedSlate
        )
    }
}

@Composable
fun SettingsScreen(
    progress: PlayerProgress,
    onToggleSound: () -> Unit,
    onToggleMusic: () -> Unit,
    onToggleVoice: () -> Unit,
    onOpenParentDashboard: () -> Unit,
    onSelectDifficulty: (Difficulty) -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    var showResetDialog by remember { mutableStateOf(false) }

    MagicalFantasyHomeBackdrop {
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
                    .widthIn(max = 600.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RoundIconActionButton(
                    icon = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    backgroundColor = BerryPink,
                    onClick = onBack,
                    testTag = "settings_back_button"
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.headlineLarge,
                    color = DeepNavy
                )
            }

            Spacer(Modifier.height(16.dp))

            // Background Music Card (Independent Mute)
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CardWhite.copy(alpha = 0.96f),
                shadowElevation = 4.dp,
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .border(2.dp, SoftBorder, RoundedCornerShape(24.dp))
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = if (progress.musicEnabled) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                            contentDescription = "Background music toggle",
                            tint = if (progress.musicEnabled) GrapeViolet else MutedSlate,
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Background Music",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepNavy
                            )
                            Text(
                                text = "Cheerful fantasy music-box melody",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedSlate
                            )
                        }
                    }
                    Switch(
                        checked = progress.musicEnabled,
                        onCheckedChange = { onToggleMusic() },
                        colors = SwitchDefaults.colors(checkedTrackColor = GrapeViolet),
                        modifier = Modifier.testTag("settings_music_switch")
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Sound Effects Card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CardWhite.copy(alpha = 0.96f),
                shadowElevation = 4.dp,
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .border(2.dp, SoftBorder, RoundedCornerShape(24.dp))
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = if (progress.soundEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                            contentDescription = "Sound effects toggle",
                            tint = if (progress.soundEnabled) MeadowGreen else MutedSlate,
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Sound Effects",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepNavy
                            )
                            Text(
                                text = "Cute button pops, chimes & victory fanfare",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedSlate
                            )
                        }
                    }
                    Switch(
                        checked = progress.soundEnabled,
                        onCheckedChange = { onToggleSound() },
                        colors = SwitchDefaults.colors(checkedTrackColor = MeadowGreen),
                        modifier = Modifier.testTag("settings_sound_switch")
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Voice Learning Card (Hindi & English Pronunciation)
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CardWhite.copy(alpha = 0.96f),
                shadowElevation = 4.dp,
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .border(2.dp, SoftBorder, RoundedCornerShape(24.dp))
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = if (progress.voiceEnabled) Icons.Rounded.RecordVoiceOver else Icons.Rounded.VoiceOverOff,
                            contentDescription = "Voice learning toggle",
                            tint = if (progress.voiceEnabled) SkyPrimary else MutedSlate,
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Voice Learning (हिंदी आवाज़)",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepNavy
                            )
                            Text(
                                text = "हिंदी आवाज़ में बोलकर सीखें — पाठ, कहानियाँ और गेम्स",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedSlate
                            )
                        }
                    }
                    Switch(
                        checked = progress.voiceEnabled,
                        onCheckedChange = { onToggleVoice() },
                        colors = SwitchDefaults.colors(checkedTrackColor = SkyPrimary),
                        modifier = Modifier.testTag("settings_voice_switch")
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Parent Dashboard Card (PIN Protected)
            Surface(
                onClick = onOpenParentDashboard,
                shape = RoundedCornerShape(24.dp),
                color = SunshinePale,
                shadowElevation = 4.dp,
                modifier = Modifier
                    .testTag("settings_parent_dashboard_button")
                    .pointerHoverIcon(PointerIcon.Hand)
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .border(2.5.dp, SunshineYellow, RoundedCornerShape(24.dp))
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = "Parent Dashboard",
                            tint = DeepNavy,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Parent Dashboard 🔒",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = DeepNavy
                            )
                            Text(
                                text = "Progress charts, language mode & screen-time controls",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedSlate
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(DeepNavy)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "Open",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // Difficulty Mode Card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CardWhite.copy(alpha = 0.96f),
                shadowElevation = 4.dp,
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .border(2.dp, SoftBorder, RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Difficulty Mode",
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepNavy
                    )
                    Difficulty.entries.forEach { diff ->
                        val active = diff == progress.difficulty
                        Row(
                            modifier = Modifier
                                .testTag("settings_diff_${diff.name.lowercase()}")
                                .pointerHoverIcon(PointerIcon.Hand)
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 56.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(if (active) diff.starColor.copy(alpha = 0.16f) else Color(0xFFF6F9FF))
                                .border(
                                    width = if (active) 3.dp else 1.5.dp,
                                    color = if (active) diff.starColor else SoftBorder,
                                    shape = RoundedCornerShape(18.dp)
                                )
                                .clickable { onSelectDifficulty(diff) }
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = diff.label,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = DeepNavy
                                )
                                Text(
                                    text = diff.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MutedSlate
                                )
                            }
                            Text(
                                text = "+${diff.coinBonus} 🪙",
                                style = MaterialTheme.typography.labelLarge,
                                color = SunshineGold
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // Controls Guide Card (Mobile Touch + PC Mouse & Keyboard)
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CardWhite.copy(alpha = 0.96f),
                shadowElevation = 3.dp,
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .border(2.dp, SoftBorder, RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Controls (Touch, Mouse & Keyboard)",
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepNavy
                    )
                    Text(
                        text = "• Touch / Mouse: Tap, click, or drag shapes directly",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedSlate
                    )
                    Text(
                        text = "• Keyboard: H = Hint  •  P / Esc = Pause  •  R = Restart",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedSlate
                    )
                    Text(
                        text = "• Keyboard: M = Sound  •  1–4 = Answer  •  Enter = Next",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedSlate
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            // Reset Progress Button
            BouncyCartoonButton(
                text = "Reset All Progress",
                icon = Icons.Rounded.DeleteForever,
                color = CoralRed,
                shadowColor = CoralRedDark,
                onClick = { showResetDialog = true },
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth(),
                testTag = "settings_reset_button"
            )

            Spacer(Modifier.height(14.dp))
            Text(
                text = "Brain Master Kids • 300 Levels • Offline & Kid-Safe",
                style = MaterialTheme.typography.bodySmall,
                color = MutedSlate,
                textAlign = TextAlign.Center
            )
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset Progress?", style = MaterialTheme.typography.headlineSmall) },
            text = { Text("This will reset your stars, coins, unlocked hats, and levels back to the beginning.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                    },
                    modifier = Modifier.testTag("confirm_reset_button")
                ) {
                    Text("Reset", color = CoralRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
