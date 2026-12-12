package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.LearningCatalog
import com.example.data.LevelCatalog
import com.example.model.LearningSubject
import com.example.model.MascotAccessory
import com.example.model.MascotCharacter
import com.example.model.MascotMood
import com.example.model.PlayerProgress
import com.example.model.Screen
import com.example.ui.components.CartoonLearningArtwork
import com.example.ui.components.CartoonMascot
import com.example.ui.components.LearningCategoryBackdrop
import com.example.ui.components.PlayfulButton
import com.example.ui.components.PlayfulIconCircleButton
import com.example.ui.theme.BerryPink
import com.example.ui.theme.BerryPinkDark
import com.example.ui.theme.CreamCard
import com.example.ui.theme.GrapeDark
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenDark
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SkyPrimaryDark
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.TangerineDark
import com.example.ui.theme.TangerineOrange

private data class AdventureWorldInfo(
    val title: String,
    val emoji: String,
    val artKey: String,
    val starsRequired: Int,
    val color: Color,
    val targetScreen: Screen
)

private val NineAdventureWorlds = listOf(
    AdventureWorldInfo("Magical Forest", "🌳", "tree", 0, MeadowGreen, Screen.LessonActivity("a_animals_birds")),
    AdventureWorldInfo("Candy Land", "🍭", "icecream", 0, BerryPink, Screen.LessonActivity("a_colors_shapes")),
    AdventureWorldInfo("Rainbow Mountain", "🌈", "sun", 2, SunshineGold, Screen.DrawingStudio),
    AdventureWorldInfo("Animal Safari", "🦁", "lion", 4, TangerineOrange, Screen.StoryWorld),
    AdventureWorldInfo("Underwater Kingdom", "🐠", "fish", 6, SkyPrimary, Screen.WorldExplorer),
    AdventureWorldInfo("Space Galaxy", "🪐", "saturn", 8, GrapeViolet, Screen.LessonActivity("b_solar_system")),
    AdventureWorldInfo("Dinosaur Island", "🦕", "leaf", 10, MeadowGreenDark, Screen.ScienceLab),
    AdventureWorldInfo("Vehicle City", "🚗", "car", 12, BerryPinkDark, Screen.LifeSkills),
    AdventureWorldInfo("Sports & Code Arena", "🤖", "rocket", 15, SkyPrimaryDark, Screen.CodingWorld)
)

@Composable
fun AdventureWorldsScreen(
    progress: PlayerProgress,
    onEnterWorld: (Screen) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PlayfulIconCircleButton(Icons.AutoMirrored.Filled.ArrowBack, "Back", Color.White, InkDark, onClick = onBack)
                Column {
                    Text("🗺️ Adventure Worlds", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Your Stars: ⭐ ${progress.totalStars} • Unlock all 9 magical worlds!", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }
            Spacer(Modifier.height(12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                items(NineAdventureWorlds) { world ->
                    val unlocked = progress.totalStars >= world.starsRequired
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(24.dp))
                            .clickable(enabled = unlocked) { onEnterWorld(world.targetScreen) },
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = if (unlocked) Color.White else Color(0xFFF0F4F8)),
                        border = BorderStroke(2.5.dp, if (unlocked) world.color else Color(0xFFCFD8DC))
                    ) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            CartoonLearningArtwork(world.artKey, accentColor = world.color, size = 68.dp, description = world.title)
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${world.emoji} ${world.title}", style = MaterialTheme.typography.titleMedium, color = if (unlocked) InkDark else InkMuted, fontWeight = FontWeight.ExtraBold)
                                Text(
                                    text = if (unlocked) "✨ Unlocked! Tap to explore this world!" else "🔒 Earn ${world.starsRequired} Stars to unlock!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (unlocked) MeadowGreenDark else InkMuted,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            if (!unlocked) {
                                Icon(Icons.Default.Lock, contentDescription = "Locked", tint = InkMuted)
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(12.dp)) }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AvatarStudioScreen(
    progress: PlayerProgress,
    onSelectMascot: (MascotCharacter) -> Unit,
    onBuyOrEquipAccessory: (MascotAccessory) -> Unit,
    onUpdateStyle: (outfitIdx: Int, bgIdx: Int) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val bgGradients = listOf(
        "Rainbow Sky" to listOf(Color(0xFF81D4FA), Color(0xFFFCE4EC)),
        "Magic Forest" to listOf(Color(0xFFA5D6A7), Color(0xFFFFF59D)),
        "Cosmic Galaxy" to listOf(Color(0xFF7E57C2), Color(0xFF283593)),
        "Candy Sunset" to listOf(Color(0xFFFFAB91), Color(0xFFF48FB1))
    )
    val outfitColors = listOf(BerryPink, SkyPrimary, MeadowGreen, TangerineOrange, GrapeViolet, SunshineGold)
    val activeBg = bgGradients[progress.avatarBgIndex % bgGradients.size].second
    val activeBorder = outfitColors[progress.avatarOutfitColorIndex % outfitColors.size]

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PlayfulIconCircleButton(Icons.AutoMirrored.Filled.ArrowBack, "Back", Color.White, InkDark, onClick = onBack)
                Column {
                    Text("🧑‍🎨 Avatar Customization", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Coins: 🪙 ${progress.coins} • Unlock items with earned coins only!", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }

            // Live Avatar Preview Stage
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                border = BorderStroke(4.dp, activeBorder)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.verticalGradient(activeBg))
                        .padding(22.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CartoonMascot(
                            mascot = progress.selectedMascot,
                            mood = MascotMood.SOLVED,
                            accessory = progress.equippedAccessory,
                            size = 136.dp
                        )
                        Spacer(Modifier.height(8.dp))
                        Surface(shape = RoundedCornerShape(14.dp), color = Color.White.copy(alpha = 0.9f)) {
                            Text(
                                text = "${progress.selectedMascot.displayName} • ${progress.equippedAccessory.emoji} ${progress.equippedAccessory.title}",
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                fontWeight = FontWeight.ExtraBold,
                                color = InkDark
                            )
                        }
                    }
                }
            }

            // Pick Mascot Guide
            Text("1. Pick Your Cartoon Companion", style = MaterialTheme.typography.titleSmall, color = InkDark, fontWeight = FontWeight.ExtraBold)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MascotCharacter.entries.forEach { m ->
                    val sel = progress.selectedMascot == m
                    Surface(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(16.dp)).clickable { onSelectMascot(m) },
                        shape = RoundedCornerShape(16.dp),
                        color = if (sel) m.accentColor else Color.White,
                        border = BorderStroke(2.dp, m.accentColor)
                    ) {
                        Text(m.displayName, modifier = Modifier.padding(vertical = 10.dp), textAlign = TextAlign.Center, color = if (sel) Color.White else InkDark, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }

            // Hats, Glasses & Accessories
            Text("2. Hats, Glasses & Super Accessories", style = MaterialTheme.typography.titleSmall, color = InkDark, fontWeight = FontWeight.ExtraBold)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp), maxItemsInEachRow = 2) {
                MascotAccessory.entries.forEach { acc ->
                    val owned = acc in progress.unlockedAccessories
                    val equipped = progress.equippedAccessory == acc
                    Surface(
                        modifier = Modifier.fillMaxWidth(0.47f).clip(RoundedCornerShape(18.dp)).clickable { onBuyOrEquipAccessory(acc) },
                        shape = RoundedCornerShape(18.dp),
                        color = if (equipped) MeadowGreen else Color.White,
                        border = BorderStroke(2.dp, if (owned) MeadowGreen else SunshineGold)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("${acc.emoji} ${acc.title}", fontWeight = FontWeight.ExtraBold, color = if (equipped) Color.White else InkDark)
                            Text(
                                text = when {
                                    equipped -> "Equipped ✓"
                                    owned -> "Tap to Wear"
                                    else -> "Unlock ${acc.costCoins} 🪙"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (equipped) Color.White else InkMuted
                            )
                        }
                    }
                }
            }

            // Outfit Accent Colors & Backgrounds
            Text("3. Frame Color & Magical Background", style = MaterialTheme.typography.titleSmall, color = InkDark, fontWeight = FontWeight.ExtraBold)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                outfitColors.forEachIndexed { idx, col ->
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(col)
                            .border(if (progress.avatarOutfitColorIndex == idx) 4.dp else 2.dp, InkDark, CircleShape)
                            .clickable { onUpdateStyle(idx, progress.avatarBgIndex) }
                    )
                }
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                bgGradients.forEachIndexed { idx, (name, _) ->
                    val sel = progress.avatarBgIndex == idx
                    Surface(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(14.dp)).clickable { onUpdateStyle(progress.avatarOutfitColorIndex, idx) },
                        shape = RoundedCornerShape(14.dp),
                        color = if (sel) GrapeViolet else Color.White,
                        border = BorderStroke(2.dp, GrapeViolet)
                    ) {
                        Text(name, modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp), textAlign = TextAlign.Center, style = MaterialTheme.typography.labelSmall, color = if (sel) Color.White else InkDark, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
        }
    }
}

@Composable
fun DailyMissionsScreen(
    progress: PlayerProgress,
    onClaimMission: (key: String, coins: Int, xp: Int) -> Unit,
    onOpenScreen: (Screen) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val today = LevelCatalog.todayDateKey()

    data class Mission(val id: String, val title: String, val current: Int, val target: Int, val coins: Int, val xp: Int, val goScreen: Screen)

    val missions = listOf(
        Mission("${today}_lesson", "📚 Complete 1 Learning Lesson", progress.completedLessonIds.size, 1, 25, 40, Screen.LearningHome),
        Mission("${today}_puzzle", "🧩 Solve 1 Brain Puzzle", progress.totalPuzzlesSolved, 1, 20, 30, Screen.ModeSelect),
        Mission("${today}_story", "📖 Finish 1 Read-Along Story", progress.storiesFinishedCount, 1, 25, 35, Screen.StoryWorld),
        Mission("${today}_draw", "🎨 Save 1 Creative Drawing", progress.drawingsSavedCount, 1, 20, 30, Screen.DrawingStudio),
        Mission("${today}_chef", "👨‍🍳 Cook 1 Healthy Virtual Dish", progress.recipesCookedCount, 1, 20, 30, Screen.LittleChef),
        Mission("${today}_code", "💻 Solve 1 Robot Coding Level", progress.codingLevelsSolved, 1, 30, 50, Screen.CodingWorld)
    )

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PlayfulIconCircleButton(Icons.AutoMirrored.Filled.ArrowBack, "Back", Color.White, InkDark, onClick = onBack)
                Column {
                    Text("🎯 Daily Learning Missions", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Complete fun tasks & claim bonus Coins + XP!", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }
            Spacer(Modifier.height(12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.weight(1f)) {
                items(missions, key = { it.id }) { m ->
                    val done = m.current >= m.target
                    val claimed = m.id in progress.claimedMissionKeys
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = if (claimed) Color(0xFFE8F5E9) else Color.White),
                        border = BorderStroke(2.dp, if (done) MeadowGreen else SkyPrimary.copy(alpha = 0.5f))
                    ) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(m.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.ExtraBold, color = InkDark)
                                Text("Reward: +${m.coins} 🪙  +${m.xp} XP", style = MaterialTheme.typography.labelMedium, color = TangerineDark, fontWeight = FontWeight.Bold)
                            }
                            when {
                                claimed -> Surface(shape = RoundedCornerShape(12.dp), color = MeadowGreen) {
                                    Text("Claimed ✓", modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), color = Color.White, fontWeight = FontWeight.Bold)
                                }
                                done -> PlayfulButton("Claim!", containerColor = SunshineGold, shadowColor = TangerineDark, onClick = { onClaimMission(m.id, m.coins, m.xp) })
                                else -> PlayfulButton("Go →", containerColor = SkyPrimary, shadowColor = SkyPrimaryDark, onClick = { onOpenScreen(m.goScreen) })
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(12.dp)) }
            }
        }
    }
}

@Composable
fun SmartRevisionScreen(
    progress: PlayerProgress,
    onOpenLesson: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val missedLessons = progress.missedLessonIds.map { LearningCatalog.getLesson(it) }
    val weakestSubject = LearningSubject.entries.minByOrNull { subj ->
        val att = progress.subjectAttempts[subj.name] ?: 0
        if (att == 0) 50f else ((progress.subjectCorrect[subj.name] ?: 0) * 100f / att)
    } ?: LearningSubject.ENGLISH
    val recommended = LearningCatalog.allLessons.filter { it.subject == weakestSubject }.take(3)

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PlayfulIconCircleButton(Icons.AutoMirrored.Filled.ArrowBack, "Back", Color.White, InkDark, onClick = onBack)
                Column {
                    Text("🧠 Smart Revision Center", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Practice tricky topics & boost mastery gently!", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }

            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = CreamCard), border = BorderStroke(2.5.dp, SkyPrimary)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🔁 Topics to Revisit (${missedLessons.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = InkDark)
                    if (missedLessons.isEmpty()) {
                        Text("🎉 Amazing! You have zero missed topics right now. Keep practicing recommended lessons below!", style = MaterialTheme.typography.bodyMedium, color = MeadowGreenDark, fontWeight = FontWeight.Bold)
                    } else {
                        missedLessons.forEach { lesson ->
                            PlayfulButton(
                                text = "Revise: ${lesson.iconEmoji} ${lesson.title}",
                                containerColor = BerryPink,
                                shadowColor = BerryPinkDark,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = { onOpenLesson(lesson.id) }
                            )
                        }
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(2.5.dp, MeadowGreen)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("✨ Recommended Booster (${weakestSubject.emoji} ${weakestSubject.label})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = InkDark)
                    recommended.forEach { lesson ->
                        PlayfulButton(
                            text = "Practice: ${lesson.iconEmoji} ${lesson.title}",
                            containerColor = SkyPrimary,
                            shadowColor = SkyPrimaryDark,
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { onOpenLesson(lesson.id) }
                        )
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
        }
    }
}
