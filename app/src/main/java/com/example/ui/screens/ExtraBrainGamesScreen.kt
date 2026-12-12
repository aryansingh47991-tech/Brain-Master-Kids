package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SoundEngine
import com.example.audio.VoiceEngine
import com.example.model.ExtraBrainMode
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

@Composable
fun ExtraBrainGameScreen(
    mode: ExtraBrainMode,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onWinPuzzle: () -> Unit,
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
                .widthIn(max = 740.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PlayfulIconCircleButton(Icons.AutoMirrored.Filled.ArrowBack, "Back", Color.White, InkDark, onClick = onBack)
                Column {
                    Text("${mode.emoji} ${mode.title}", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text(mode.subtitle, style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }

            when (mode) {
                ExtraBrainMode.KIDS_SUDOKU -> KidsSudokuMiniGame(soundEngine, voiceEngine, onWinPuzzle)
                ExtraBrainMode.WORD_SEARCH -> WordSearchMiniGame(soundEngine, voiceEngine, onWinPuzzle)
                ExtraBrainMode.MAZE_ADVENTURE -> MazeExplorerMiniGame(soundEngine, voiceEngine, onWinPuzzle)
                ExtraBrainMode.ODD_ONE_OUT -> OddOneOutMiniGame(soundEngine, voiceEngine, onWinPuzzle)
            }
            Spacer(Modifier.height(14.dp))
        }
    }
}

@Composable
private fun KidsSudokuMiniGame(soundEngine: SoundEngine, voiceEngine: VoiceEngine, onWin: () -> Unit) {
    val solutions = remember {
        listOf(
            listOf(1, 2, 3, 4, 3, 4, 1, 2, 2, 1, 4, 3, 4, 3, 2, 1),
            listOf(2, 4, 1, 3, 1, 3, 2, 4, 4, 2, 3, 1, 3, 1, 4, 2),
            listOf(4, 1, 2, 3, 2, 3, 4, 1, 3, 4, 1, 2, 1, 2, 3, 4)
        )
    }
    var round by remember { mutableIntStateOf(0) }
    val sol = solutions[round % solutions.size]
    val blanks = remember(round) { setOf(1, 4, 6, 9, 11, 14) }
    var board by remember(round) { mutableStateOf(sol.mapIndexed { idx, v -> if (idx in blanks) 0 else v }) }
    var selectedCell by remember(round) { mutableStateOf<Int?>(blanks.first()) }
    var msg by remember(round) { mutableStateOf("Tap an empty box, then pick 1, 2, 3, or 4!") }

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = CreamCard), border = BorderStroke(3.dp, SkyPrimary)) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Sudoku Puzzle #${round + 1}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = InkDark)
            Text(msg, style = MaterialTheme.typography.bodySmall, color = InkMuted, textAlign = TextAlign.Center)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                for (r in 0..3) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                        for (c in 0..3) {
                            val idx = r * 4 + c
                            val editable = idx in blanks
                            val v = board[idx]
                            val isSel = selectedCell == idx
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        when {
                                            isSel -> SunshineGold
                                            editable -> Color.White
                                            else -> Color(0xFFE3F2FD)
                                        }
                                    )
                                    .clickable(enabled = editable) {
                                        soundEngine.playTap()
                                        selectedCell = idx
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (v == 0) "?" else v.toString(),
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (editable) SkyPrimaryDark else InkDark
                                )
                            }
                        }
                    }
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (num in 1..4) {
                    PlayfulButton(
                        text = num.toString(),
                        containerColor = SkyPrimary,
                        shadowColor = SkyPrimaryDark,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            val cell = selectedCell ?: return@PlayfulButton
                            if (sol[cell] == num) {
                                soundEngine.playCorrect()
                                val next = board.toMutableList().apply { this[cell] = num }
                                board = next
                                selectedCell = blanks.firstOrNull { next[it] == 0 }
                                if (next.none { it == 0 }) {
                                    onWin()
                                    voiceEngine.speakHindi("शाबाश! आपने सुडोकू हल कर लिया! पंद्रह कॉइन्स जीते!")
                                    msg = "🎉 Sudoku Solved! +15 Coins! Tap Next Puzzle!"
                                } else {
                                    msg = "Awesome! Keep filling every row & column with 1–4!"
                                }
                            } else {
                                soundEngine.playWrong()
                                msg = "Oops! Try another number so no row or column repeats!"
                            }
                        }
                    )
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PlayfulButton("Hint 💡", Icons.Default.Lightbulb, SunshineGold, TangerineDark, modifier = Modifier.weight(1f), onClick = {
                    val cell = selectedCell ?: blanks.firstOrNull { board[it] == 0 } ?: return@PlayfulButton
                    soundEngine.playHint()
                    msg = "💡 Hint: Try putting ${sol[cell]} in the highlighted box!"
                })
                PlayfulButton("Next Puzzle →", containerColor = MeadowGreen, shadowColor = MeadowGreenDark, modifier = Modifier.weight(1f), onClick = { round++ })
            }
        }
    }
}

@Composable
private fun WordSearchMiniGame(soundEngine: SoundEngine, voiceEngine: VoiceEngine, onWin: () -> Unit) {
    val puzzles = remember {
        listOf(
            Triple("SUN", listOf("S", "U", "N", "B", "C", "A", "T", "R", "D", "O", "G", "P", "S", "T", "A", "R"), listOf("SUN", "CAT", "DOG", "STAR")),
            Triple("TREE", listOf("T", "R", "E", "E", "B", "O", "O", "K", "F", "I", "S", "H", "M", "O", "O", "N"), listOf("TREE", "BOOK", "FISH", "MOON"))
        )
    }
    var pIdx by remember { mutableIntStateOf(0) }
    val puzzle = puzzles[pIdx % puzzles.size]
    val targetWords = puzzle.third
    var foundWords by remember(pIdx) { mutableStateOf(emptySet<String>()) }
    var currentRowSelected by remember(pIdx) { mutableStateOf(emptyList<Int>()) }
    var msg by remember(pIdx) { mutableStateOf("Tap letters in order to spell: ${targetWords.joinToString(", ")}") }

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = CreamCard), border = BorderStroke(3.dp, MeadowGreen)) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Find Words: ${foundWords.size}/${targetWords.size}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = InkDark)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                targetWords.forEach { w ->
                    val done = w in foundWords
                    Surface(shape = RoundedCornerShape(10.dp), color = if (done) MeadowGreen else Color.White, border = BorderStroke(1.5.dp, MeadowGreen)) {
                        Text(if (done) "✓ $w" else w, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), color = if (done) Color.White else InkDark, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
            Text(msg, style = MaterialTheme.typography.bodySmall, color = InkMuted, textAlign = TextAlign.Center)

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                for (r in 0..3) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                        for (c in 0..3) {
                            val idx = r * 4 + c
                            val letter = puzzle.second[idx]
                            val isSel = idx in currentRowSelected
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(if (isSel) SunshineGold else Color.White)
                                    .clickable {
                                        soundEngine.playTap()
                                        val nextSel = if (isSel) currentRowSelected - idx else currentRowSelected + idx
                                        val formed = nextSel.joinToString("") { puzzle.second[it] }
                                        if (formed in targetWords && formed !in foundWords) {
                                            foundWords = foundWords + formed
                                            currentRowSelected = emptyList()
                                            soundEngine.playCorrect()
                                            voiceEngine.speakHindi("वाह! आपने $formed शब्द ढूँढ लिया!")
                                            if (foundWords.size == targetWords.size) {
                                                onWin()
                                                msg = "🎉 All words found! +15 Coins!"
                                            } else {
                                                msg = "Great! Found $formed!"
                                            }
                                        } else {
                                            currentRowSelected = if (nextSel.size >= 4) emptyList() else nextSel
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(letter, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = InkDark)
                            }
                        }
                    }
                }
            }

            PlayfulButton("Next Word Grid →", containerColor = MeadowGreen, shadowColor = MeadowGreenDark, modifier = Modifier.fillMaxWidth(), onClick = { pIdx++ })
        }
    }
}

@Composable
private fun MazeExplorerMiniGame(soundEngine: SoundEngine, voiceEngine: VoiceEngine, onWin: () -> Unit) {
    val walls = remember {
        setOf(1 to 0, 1 to 1, 1 to 2, 3 to 1, 3 to 2, 3 to 3, 2 to 4, 4 to 3)
    }
    var pos by remember { mutableStateOf(0 to 0) }
    val goal = 4 to 4
    var won by remember { mutableStateOf(false) }

    fun move(dx: Int, dy: Int) {
        if (won) return
        val nx = (pos.first + dx).coerceIn(0, 4)
        val ny = (pos.second + dy).coerceIn(0, 4)
        val next = nx to ny
        if (next in walls) {
            soundEngine.playWrong()
            return
        }
        pos = next
        soundEngine.playTap()
        if (next == goal) {
            won = true
            onWin()
            voiceEngine.speakHindi("वाह! फ़ज़ी जादुई भूलभुलैया से बाहर निकल गया!")
        }
    }

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = CreamCard), border = BorderStroke(3.dp, BerryPink)) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(if (won) "🎉 Maze Solved! +15 Coins!" else "Guide 🦊 Fuzzy to the 🏆 Trophy!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = InkDark)
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                for (y in 0..4) {
                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp), modifier = Modifier.fillMaxWidth()) {
                        for (x in 0..4) {
                            val cell = x to y
                            val bg = when {
                                cell == pos -> BerryPink
                                cell == goal -> SunshineGold
                                cell in walls -> Color(0xFF455A64)
                                else -> Color.White
                            }
                            Box(
                                modifier = Modifier.weight(1f).aspectRatio(1f).clip(RoundedCornerShape(10.dp)).background(bg),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(when { cell == pos -> "🦊"; cell == goal -> "🏆"; cell in walls -> "🌲"; else -> "" }, fontSize = 22.sp)
                            }
                        }
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PlayfulButton("⬅️", containerColor = SkyPrimary, shadowColor = SkyPrimaryDark, onClick = { move(-1, 0) })
                PlayfulButton("⬆️", containerColor = MeadowGreen, shadowColor = MeadowGreenDark, onClick = { move(0, -1) })
                PlayfulButton("⬇️", containerColor = GrapeViolet, shadowColor = GrapeDark, onClick = { move(0, 1) })
                PlayfulButton("➡️", containerColor = TangerineOrange, shadowColor = TangerineDark, onClick = { move(1, 0) })
            }
            if (won) {
                PlayfulButton("Play Maze Again 🔄", containerColor = BerryPink, shadowColor = BerryPinkDark, modifier = Modifier.fillMaxWidth(), onClick = { pos = 0 to 0; won = false })
            }
        }
    }
}

@Composable
private fun OddOneOutMiniGame(soundEngine: SoundEngine, voiceEngine: VoiceEngine, onWin: () -> Unit) {
    val rounds = remember {
        listOf(
            Triple("Which ONE is NOT a Fruit?", listOf("Apple" to "apple", "Mango" to "mango", "Car" to "car", "Banana" to "banana"), 2),
            Triple("Which ONE does NOT live on land?", listOf("Lion" to "lion", "Fish" to "fish", "Elephant" to "elephant", "Dog" to "dog"), 1),
            Triple("Which ONE is NOT in Space?", listOf("Earth" to "earth", "Saturn" to "saturn", "Carrot" to "carrot", "Mars" to "mars"), 2),
            Triple("Which ONE is NOT a Computer Part?", listOf("Monitor" to "computer", "Keyboard" to "keyboard", "Mouse" to "mouse_pc", "Watermelon" to "watermelon"), 3)
        )
    }
    var rIdx by remember { mutableIntStateOf(0) }
    var solved by remember(rIdx) { mutableStateOf(false) }
    val round = rounds[rIdx % rounds.size]

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = CreamCard), border = BorderStroke(3.dp, TangerineOrange)) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(round.first, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = InkDark, textAlign = TextAlign.Center)
            round.second.chunked(2).forEachIndexed { rowI, row ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    row.forEachIndexed { colI, (label, artKey) ->
                        val idx = rowI * 2 + colI
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(20.dp))
                                .clickable {
                                    if (idx == round.third) {
                                        if (!solved) {
                                            solved = true
                                            onWin()
                                            voiceEngine.speakHindi("तेज़ नज़र! बिल्कुल सही जवाब! आपने पंद्रह कॉइन्स जीते!")
                                        }
                                    } else {
                                        soundEngine.playWrong()
                                        voiceEngine.speakHindi("कोई बात नहीं! फिर से कोशिश करो!")
                                    }
                                },
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = if (solved && idx == round.third) Color(0xFFC8E6C9) else Color.White),
                            border = BorderStroke(2.5.dp, if (solved && idx == round.third) MeadowGreen else TangerineOrange.copy(alpha = 0.6f))
                        ) {
                            Column(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                CartoonLearningArtwork(artKey, accentColor = TangerineOrange, size = 76.dp, description = label)
                                Spacer(Modifier.height(6.dp))
                                Text(label, fontWeight = FontWeight.ExtraBold, color = InkDark)
                            }
                        }
                    }
                }
            }
            if (solved) {
                PlayfulButton("Next Challenge →", containerColor = MeadowGreen, shadowColor = MeadowGreenDark, modifier = Modifier.fillMaxWidth(), onClick = { rIdx++ })
            }
        }
    }
}
