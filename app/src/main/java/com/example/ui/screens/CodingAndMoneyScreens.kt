package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SoundEngine
import com.example.audio.VoiceEngine
import com.example.ui.components.CartoonLearningArtwork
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private enum class CodeBlock(val label: String, val dx: Int, val dy: Int, val color: Color) {
    UP("⬆️ Up", 0, -1, SkyPrimary),
    DOWN("⬇️ Down", 0, 1, GrapeViolet),
    LEFT("⬅️ Left", -1, 0, TangerineOrange),
    RIGHT("➡️ Right", 1, 0, MeadowGreen)
}

private data class CodingLevel(
    val title: String,
    val start: Pair<Int, Int>,
    val goal: Pair<Int, Int>,
    val rocks: Set<Pair<Int, Int>>
)

private val CodingLevels = listOf(
    CodingLevel("Level 1: First Steps", 0 to 2, 3 to 2, setOf(1 to 1, 2 to 3)),
    CodingLevel("Level 2: Corner Turn", 0 to 0, 2 to 2, setOf(1 to 1, 0 to 2, 2 to 0)),
    CodingLevel("Level 3: Rock Maze", 0 to 4, 4 to 2, setOf(1 to 4, 1 to 3, 3 to 2, 3 to 1)),
    CodingLevel("Level 4: Zig-Zag Bot", 0 to 0, 4 to 4, setOf(1 to 0, 1 to 1, 3 to 2, 3 to 3, 3 to 4)),
    CodingLevel("Level 5: Space Path", 4 to 0, 0 to 4, setOf(3 to 0, 3 to 1, 1 to 2, 1 to 3, 2 to 3))
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CodingWorldScreen(
    codingLevelsSolved: Int,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onCodingLevelWon: () -> Unit,
    onOpenComputerLesson: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val scope = rememberCoroutineScope()

    var levelIdx by remember { mutableIntStateOf(0) }
    val level = CodingLevels[levelIdx % CodingLevels.size]
    var botPos by remember(levelIdx) { mutableStateOf(level.start) }
    val program = remember(levelIdx) { mutableStateListOf<CodeBlock>() }
    var isRunning by remember { mutableStateOf(false) }
    var message by remember(levelIdx) { mutableStateOf("Tap arrow blocks to guide 🤖 to the ⭐ Treasure!") }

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
                Column(modifier = Modifier.weight(1f)) {
                    Text("💻 Computer & Coding World", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("${level.title} • Solved: $codingLevelsSolved", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }

            Surface(shape = RoundedCornerShape(16.dp), color = CreamCard, border = BorderStroke(2.dp, GrapeViolet)) {
                Text(message, modifier = Modifier.fillMaxWidth().padding(12.dp), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, color = InkDark)
            }

            // 5x5 Visual Coding Grid
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(3.dp, SkyPrimary)
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    for (y in 0..4) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                            for (x in 0..4) {
                                val cell = x to y
                                val bg = when {
                                    cell == botPos -> SkyPrimary
                                    cell == level.goal -> SunshineGold
                                    cell in level.rocks -> Color(0xFFCFD8DC)
                                    else -> Color(0xFFF1F8E9)
                                }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(bg),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = when {
                                            cell == botPos -> "🤖"
                                            cell == level.goal -> "⭐"
                                            cell in level.rocks -> "🪨"
                                            else -> ""
                                        },
                                        fontSize = 24.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Command Block Palette
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                CodeBlock.entries.forEach { blk ->
                    PlayfulButton(
                        text = blk.label,
                        containerColor = blk.color,
                        shadowColor = InkDark.copy(alpha = 0.35f),
                        enabled = !isRunning && program.size < 14,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            soundEngine.playTap()
                            program.add(blk)
                        }
                    )
                }
            }

            // Program Queue Display
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Your Code Blocks (${program.size}/14):", style = MaterialTheme.typography.labelLarge, color = InkMuted, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    if (program.isEmpty()) {
                        Text("Tap Up / Down / Left / Right above to build your code!", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                    } else {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            program.forEachIndexed { idx, blk ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = blk.color,
                                    modifier = Modifier.clickable(enabled = !isRunning) {
                                        program.removeAt(idx)
                                    }
                                ) {
                                    Text(blk.label, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), color = Color.White, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }

            // Run / Clear Controls
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PlayfulButton(
                    text = "Run Code ▶",
                    icon = Icons.Default.PlayArrow,
                    containerColor = MeadowGreen,
                    shadowColor = MeadowGreenDark,
                    enabled = !isRunning && program.isNotEmpty(),
                    modifier = Modifier.weight(1f),
                    testTag = "coding_run_button",
                    onClick = {
                        scope.launch {
                            isRunning = true
                            botPos = level.start
                            var hitObstacle = false
                            for (stepBlk in program) {
                                delay(280)
                                val nx = (botPos.first + stepBlk.dx).coerceIn(0, 4)
                                val ny = (botPos.second + stepBlk.dy).coerceIn(0, 4)
                                val next = nx to ny
                                if (next in level.rocks) {
                                    hitObstacle = true
                                    soundEngine.playWrong()
                                    message = "🪨 Bonk! Robot bumped into a rock! Edit your code & retry!"
                                    break
                                }
                                botPos = next
                                soundEngine.playTap()
                            }
                            if (!hitObstacle) {
                                if (botPos == level.goal) {
                                    onCodingLevelWon()
                                    voiceEngine.speakHindi("शानदार कोडिंग! आपने रोबोट को स्टार तक पहुँचा दिया! बीस कॉइन्स मिले!")
                                    message = "🎉 Code Success! +20 Coins! Loading next puzzle..."
                                    delay(900)
                                    levelIdx = (levelIdx + 1) % CodingLevels.size
                                } else {
                                    soundEngine.playWrong()
                                    voiceEngine.speakHindi("रोबोट स्टार तक नहीं पहुँचा! कुछ ब्लॉक बदलकर फिर कोशिश करो!")
                                    message = "Almost reached the Star! Add or change a few blocks!"
                                }
                            }
                            isRunning = false
                        }
                    }
                )
                PlayfulButton(
                    text = "Reset",
                    icon = Icons.Default.Delete,
                    containerColor = BerryPink,
                    shadowColor = BerryPinkDark,
                    enabled = !isRunning,
                    modifier = Modifier.weight(0.6f),
                    onClick = {
                        program.clear()
                        botPos = level.start
                        message = "Code cleared! Try a fresh path!"
                    }
                )
            }

            // Internet Safety & Computer Basics Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                border = BorderStroke(2.dp, SkyPrimary)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🛡️ Kid Internet Safety Rules", style = MaterialTheme.typography.titleSmall, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("• Never share your home address, phone number, or passwords online.\n• Always ask a parent before clicking unknown links.\n• Be kind and respectful in every message!", style = MaterialTheme.typography.bodySmall, color = InkDark)
                    PlayfulButton(
                        text = "Open Computer Parts Lesson 💻",
                        containerColor = SkyPrimary,
                        shadowColor = SkyPrimaryDark,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = onOpenComputerLesson
                    )
                }
            }
            Spacer(Modifier.height(14.dp))
        }
    }
}

private data class ShopItem(val name: String, val priceRupees: Int, val artKey: String, val isNeed: Boolean)

private val VirtualShopItems = listOf(
    ShopItem("Fresh Apples", 15, "apple", true),
    ShopItem("Story Book", 35, "book", true),
    ShopItem("Healthy Carrots", 12, "carrot", true),
    ShopItem("Toy Rocket", 65, "rocket", false),
    ShopItem("Beach Ball", 25, "ball", false),
    ShopItem("Ice Cream Cone", 20, "icecream", false)
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SmartMoneyScreen(
    piggyBankRupees: Int,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onSaveToPiggyBank: (Int) -> Unit,
    onChallengeWon: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    var shopIdx by remember { mutableIntStateOf(0) }
    var paidAmount by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf("Tap Indian Rupee coins & notes to pay the exact virtual amount!") }
    var needWantIdx by remember { mutableIntStateOf(0) }

    val item = VirtualShopItems[shopIdx % VirtualShopItems.size]
    val nwItem = VirtualShopItems[needWantIdx % VirtualShopItems.size]
    val rupeeDenominations = listOf(1, 2, 5, 10, 20, 50)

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
                    Text("💰 Smart Money Game (₹)", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Virtual Indian Rupees • Virtual Play Only", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }

            // Virtual Piggy Bank Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
                border = BorderStroke(3.dp, SunshineGold)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("🐷 Virtual Piggy Bank", style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                        Text("Saved: ₹$piggyBankRupees (Goal: ₹100)", style = MaterialTheme.typography.titleSmall, color = TangerineDark, fontWeight = FontWeight.Bold)
                    }
                    PlayfulButton(
                        text = "Save +₹10",
                        containerColor = MeadowGreen,
                        shadowColor = MeadowGreenDark,
                        onClick = {
                            onSaveToPiggyBank(10)
                            voiceEngine.speakHindi("शाबाश! आपने अपनी गुल्लक में दस रुपये बचाए!")
                        }
                    )
                }
            }

            // Virtual Shop Counting Game
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(3.dp, SkyPrimary)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("🛒 Virtual Shop: Pay Exact ₹${item.priceRupees}", style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    CartoonLearningArtwork(item.artKey, accentColor = SkyPrimary, size = 100.dp, description = item.name)
                    Text("${item.name} — Price: ₹${item.priceRupees}", style = MaterialTheme.typography.titleMedium, color = SkyPrimaryDark, fontWeight = FontWeight.ExtraBold)
                    Text("Paid so far: ₹$paidAmount", style = MaterialTheme.typography.headlineSmall, color = if (paidAmount == item.priceRupees) MeadowGreen else BerryPink, fontWeight = FontWeight.ExtraBold)
                    Text(feedback, style = MaterialTheme.typography.bodySmall, color = InkMuted, textAlign = TextAlign.Center)

                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        rupeeDenominations.forEach { denom ->
                            PlayfulButton(
                                text = "+₹$denom",
                                containerColor = if (denom >= 10) MeadowGreen else SunshineGold,
                                shadowColor = if (denom >= 10) MeadowGreenDark else TangerineDark,
                                onClick = {
                                    soundEngine.playCoin()
                                    val next = paidAmount + denom
                                    if (next == item.priceRupees) {
                                        paidAmount = 0
                                        shopIdx++
                                        onChallengeWon()
                                        feedback = "🎉 Exact change ₹${item.priceRupees}! +15 Coins! Try the next item!"
                                        voiceEngine.speakHindi("बहुत बढ़िया गिनती! आपने बिल्कुल सही रुपये दिए!")
                                    } else if (next > item.priceRupees) {
                                        soundEngine.playWrong()
                                        voiceEngine.speakHindi("अरे! रुपये ज़्यादा हो गए, फिर से गिनो!")
                                        paidAmount = 0
                                        feedback = "Oops! ₹$next is more than ₹${item.priceRupees}. Let's recount!"
                                    } else {
                                        paidAmount = next
                                        feedback = "Need ₹${item.priceRupees - next} more!"
                                    }
                                }
                            )
                        }
                    }
                    PlayfulButton(
                        text = "Clear Tray",
                        containerColor = BerryPink,
                        shadowColor = BerryPinkDark,
                        onClick = { paidAmount = 0; feedback = "Tray cleared! Count again!" }
                    )
                }
            }

            // Needs vs Wants Mini-Game
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(2.5.dp, GrapeViolet)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("🤔 Needs vs Wants Challenge", style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Is '${nwItem.name}' a NEED (essential) or a WANT (fun extra)?", textAlign = TextAlign.Center, color = InkMuted)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        PlayfulButton(
                            text = "NEED ✅",
                            containerColor = MeadowGreen,
                            shadowColor = MeadowGreenDark,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                if (nwItem.isNeed) {
                                    onChallengeWon()
                                    needWantIdx++
                                    voiceEngine.speakHindi("बिल्कुल सही! यह हमारी ज़रूरत है!")
                                } else {
                                    soundEngine.playWrong()
                                    voiceEngine.speakHindi("यह मज़े के लिए है, इसलिए यह चाहत है!")
                                }
                            }
                        )
                        PlayfulButton(
                            text = "WANT 🎁",
                            containerColor = GrapeViolet,
                            shadowColor = GrapeDark,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                if (!nwItem.isNeed) {
                                    onChallengeWon()
                                    needWantIdx++
                                    voiceEngine.speakHindi("शाबाश! यह एक मज़ेदार चाहत है!")
                                } else {
                                    soundEngine.playWrong()
                                    voiceEngine.speakHindi("स्वस्थ भोजन और किताबें हमारी ज़रूरत हैं!")
                                }
                            }
                        )
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
        }
    }
}
