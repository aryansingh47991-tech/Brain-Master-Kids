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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SoundEngine
import com.example.audio.VoiceEngine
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

private data class PianoKey(
    val note: String,
    val solfege: String,
    val hindiNote: String,
    val freqHz: Double,
    val color: Color
)

@Composable
fun MusicStudioScreen(
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onChallengeWon: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val scope = rememberCoroutineScope()

    val keys = remember {
        listOf(
            PianoKey("C", "Do", "सा", 261.63, Color(0xFFFF5252)),
            PianoKey("D", "Re", "रे", 293.66, Color(0xFFFF9100)),
            PianoKey("E", "Mi", "ग", 329.63, Color(0xFFFFD600)),
            PianoKey("F", "Fa", "म", 349.23, Color(0xFF4CAF50)),
            PianoKey("G", "Sol", "प", 392.00, Color(0xFF1CB0F6)),
            PianoKey("A", "La", "ध", 440.00, Color(0xFF5C6BC0)),
            PianoKey("B", "Ti", "नि", 493.88, Color(0xFFAB47BC)),
            PianoKey("C5", "Do!", "सां", 523.25, Color(0xFFEC407A))
        )
    }

    val originalMelodies = remember {
        listOf(
            "⭐ Happy Stars" to listOf(0, 2, 4, 7, 4, 2, 0),
            "🐰 Bouncing Bunny" to listOf(0, 1, 2, 0, 2, 3, 4),
            "🌞 Sunny Morning" to listOf(4, 4, 5, 4, 2, 1, 0)
        )
    }

    var activeKeyIndex by remember { mutableIntStateOf(-1) }
    var memorySequence by remember { mutableStateOf<List<Int>>(emptyList()) }
    var playerStep by remember { mutableIntStateOf(0) }
    var isPlayingDemo by remember { mutableStateOf(false) }
    var feedback by remember { mutableStateOf("Tap the rainbow piano keys or start a Music Memory Challenge! 🎵") }
    var beatHits by remember { mutableIntStateOf(0) }

    fun triggerKey(idx: Int) {
        activeKeyIndex = idx
        soundEngine.playPianoNote(keys[idx].freqHz)
        scope.launch {
            delay(220)
            if (activeKeyIndex == idx) activeKeyIndex = -1
        }
    }

    fun playSequence(seq: List<Int>, onDone: () -> Unit = {}) {
        scope.launch {
            isPlayingDemo = true
            for (k in seq) {
                activeKeyIndex = k
                soundEngine.playPianoNote(keys[k].freqHz, 320)
                delay(420)
                activeKeyIndex = -1
                delay(110)
            }
            isPlayingDemo = false
            onDone()
        }
    }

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
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PlayfulIconCircleButton(
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    containerColor = Color.White,
                    iconTint = InkDark,
                    testTag = "music_back",
                    onClick = onBack
                )
                Column {
                    Text(
                        text = "🎹 Music & Rhythm Studio",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Rainbow Piano • Sa-Re-Ga / Do-Re-Mi • Memory Beats",
                        style = MaterialTheme.typography.labelMedium,
                        color = InkMuted
                    )
                }
            }

            // Status banner
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = CreamCard,
                border = BorderStroke(2.dp, GrapeViolet.copy(alpha = 0.5f))
            ) {
                Text(
                    text = feedback,
                    modifier = Modifier.padding(14.dp),
                    style = MaterialTheme.typography.titleSmall,
                    color = InkDark,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            // 8-Key Playable Rainbow Piano
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1F2A44)),
                border = BorderStroke(3.dp, SunshineGold)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    keys.forEachIndexed { idx, key ->
                        val lit = activeKeyIndex == idx
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(if (lit) 172.dp else 180.dp)
                                .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp, topStart = 8.dp, topEnd = 8.dp))
                                .background(
                                    Brush.verticalGradient(
                                        if (lit) listOf(Color.White, key.color) else listOf(key.color.copy(alpha = 0.85f), key.color)
                                    )
                                )
                                .clickable(enabled = !isPlayingDemo) {
                                    triggerKey(idx)
                                    if (memorySequence.isNotEmpty()) {
                                        if (memorySequence[playerStep] == idx) {
                                            playerStep++
                                            if (playerStep >= memorySequence.size) {
                                                feedback = "🎉 Bravo Maestro! You played the melody! +15 Coins 🪙"
                                                memorySequence = emptyList()
                                                playerStep = 0
                                                onChallengeWon()
                                                voiceEngine.speakHindi("शाबाश! बहुत सुंदर संगीत बजाया! आपने पंद्रह कॉइन्स जीते!")
                                            } else {
                                                feedback = "Nice! ${memorySequence.size - playerStep} notes left!"
                                            }
                                        } else {
                                            soundEngine.playWrong()
                                            playerStep = 0
                                            feedback = "Oops! Watch again and tap the matching notes!"
                                            playSequence(memorySequence)
                                        }
                                    } else {
                                        feedback = "🎵 Note ${key.note} • ${key.solfege} (${key.hindiNote})"
                                    }
                                }
                                .testTag("piano_key_$idx"),
                            contentAlignment = Alignment.BottomCenter
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(bottom = 12.dp)
                            ) {
                                Text(key.note, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                                Text(key.solfege, color = Color.White.copy(alpha = 0.92f), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                Text(key.hindiNote, color = Color.White.copy(alpha = 0.92f), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Original Melodies Player
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(2.dp, SkyPrimary.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "🎶 Original Kids Melodies (Listen & Play Along!)",
                        style = MaterialTheme.typography.titleSmall,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                    originalMelodies.forEach { (title, seq) ->
                        PlayfulButton(
                            text = "Play $title",
                            icon = Icons.Default.PlayArrow,
                            containerColor = SkyPrimary,
                            shadowColor = SkyPrimaryDark,
                            enabled = !isPlayingDemo,
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                memorySequence = emptyList()
                                feedback = "Playing $title! Watch the rainbow keys glow!"
                                playSequence(seq)
                            }
                        )
                    }
                }
            }

            // Music Memory Challenge & Rhythm Drum Pads
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PlayfulButton(
                    text = "Memory Game 🧠",
                    icon = Icons.Default.MusicNote,
                    containerColor = GrapeViolet,
                    shadowColor = GrapeDark,
                    enabled = !isPlayingDemo,
                    modifier = Modifier.weight(1f),
                    testTag = "music_memory_start",
                    onClick = {
                        val seq = List(4) { (0..7).random() }
                        memorySequence = seq
                        playerStep = 0
                        feedback = "Watch the 4 glowing keys, then repeat them!"
                        playSequence(seq)
                    }
                )
                PlayfulButton(
                    text = "Drum Beat ($beatHits) 🥁",
                    containerColor = TangerineOrange,
                    shadowColor = TangerineDark,
                    modifier = Modifier.weight(1f),
                    testTag = "music_drum_pad",
                    onClick = {
                        beatHits++
                        soundEngine.playDrumBeat(high = beatHits % 2 == 0)
                        if (beatHits % 8 == 0) {
                            onChallengeWon()
                            voiceEngine.speakHindi("वाह! शानदार ताल बजाया! आपने पंद्रह कॉइन्स जीते!")
                            feedback = "🥁 Awesome 8-Beat Rhythm Combo! +15 Coins 🪙"
                        } else {
                            feedback = "🥁 Boom-Tap! Hit 8 beats for a rhythm reward ($beatHits/8)!"
                        }
                    }
                )
            }
            Spacer(Modifier.height(14.dp))
        }
    }
}
