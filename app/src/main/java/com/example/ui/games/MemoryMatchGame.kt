package com.example.ui.games

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SoundEngine
import com.example.model.Difficulty
import com.example.ui.theme.BerryPale
import com.example.ui.theme.BerryPink
import com.example.ui.theme.CardWhite
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowPale
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.SkyLight
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SunshinePale
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.TangerinePale
import kotlinx.coroutines.delay
import kotlin.random.Random

private data class MemoryItem(
    val pairId: Int,
    val emoji: String,
    val label: String,
    val bgTint: Color
)

private data class MemoryCardState(
    val uid: Int,
    val item: MemoryItem,
    val isFaceUp: Boolean = false,
    val isMatched: Boolean = false
)

private object MemoryDecks {
    val animals = listOf(
        MemoryItem(1, "🦁", "Lion", TangerinePale),
        MemoryItem(2, "🐼", "Panda", SkyLight),
        MemoryItem(3, "🐸", "Frog", MeadowPale),
        MemoryItem(4, "🦊", "Fox", TangerinePale),
        MemoryItem(5, "🐧", "Penguin", SkyLight),
        MemoryItem(6, "🦋", "Butterfly", BerryPale),
        MemoryItem(7, "🐘", "Elephant", Color(0xFFEDE4FF)),
        MemoryItem(8, "🐝", "Bee", SunshinePale)
    )

    val fruits = listOf(
        MemoryItem(11, "🍎", "Apple", BerryPale),
        MemoryItem(12, "🍓", "Berry", BerryPale),
        MemoryItem(13, "🍌", "Banana", SunshinePale),
        MemoryItem(14, "🍉", "Melon", MeadowPale),
        MemoryItem(15, "🍇", "Grapes", Color(0xFFEDE4FF)),
        MemoryItem(16, "🍍", "Pineapple", SunshinePale),
        MemoryItem(17, "🍑", "Peach", TangerinePale),
        MemoryItem(18, "🥝", "Kiwi", MeadowPale)
    )

    val objects = listOf(
        MemoryItem(21, "🚀", "Rocket", SkyLight),
        MemoryItem(22, "👑", "Crown", SunshinePale),
        MemoryItem(23, "🌈", "Rainbow", BerryPale),
        MemoryItem(24, "🎈", "Balloon", TangerinePale),
        MemoryItem(25, "🎸", "Guitar", Color(0xFFEDE4FF)),
        MemoryItem(26, "🚲", "Bike", MeadowPale),
        MemoryItem(27, "🏆", "Trophy", SunshinePale),
        MemoryItem(28, "💎", "Gem", SkyLight)
    )
}

@Composable
fun MemoryMatchGame(
    levelId: Int,
    variantIndex: Int,
    difficulty: Difficulty,
    restartKey: Int,
    hintTrigger: Int,
    soundEngine: SoundEngine,
    onMistake: () -> Unit,
    onComplete: () -> Unit
) {
    val pairCount = when (difficulty) {
        Difficulty.EASY -> if (variantIndex == 0) 3 else 4
        Difficulty.MEDIUM -> 6
        Difficulty.HARD -> 8
    }
    val columns = when (pairCount) {
        3 -> 3
        4 -> 4
        6 -> 3
        else -> 4
    }

    val deck = remember(levelId, variantIndex, difficulty, restartKey) {
        val source = when (variantIndex % 4) {
            0 -> MemoryDecks.animals
            1 -> MemoryDecks.fruits
            2 -> MemoryDecks.objects
            else -> (MemoryDecks.animals.take(3) + MemoryDecks.fruits.take(3) + MemoryDecks.objects.take(3))
        }
        val rng = Random(levelId * 71 + difficulty.ordinal * 29 + restartKey * 11)
        val chosen = source.shuffled(rng).take(pairCount)
        val doubled = (chosen + chosen).shuffled(rng)
        doubled.mapIndexed { idx, item -> MemoryCardState(uid = idx, item = item) }
    }

    var cards by remember(levelId, difficulty, restartKey) { mutableStateOf(deck) }
    var firstFlippedIndex by remember(levelId, difficulty, restartKey) { mutableStateOf<Int?>(null) }
    var secondFlippedIndex by remember(levelId, difficulty, restartKey) { mutableStateOf<Int?>(null) }
    var isChecking by remember(levelId, difficulty, restartKey) { mutableStateOf(false) }
    var peekIndices by remember(levelId, difficulty, restartKey) { mutableStateOf<Set<Int>>(emptySet()) }
    var moves by remember(levelId, difficulty, restartKey) { mutableIntStateOf(0) }
    var matchedPairs by remember(levelId, difficulty, restartKey) { mutableIntStateOf(0) }
    var completed by remember(levelId, difficulty, restartKey) { mutableStateOf(false) }

    // Hint: peek an unmatched pair briefly!
    LaunchedEffect(hintTrigger) {
        if (hintTrigger > 0 && !completed && !isChecking) {
            val unmatched = cards.withIndex().filter { !it.value.isMatched && !it.value.isFaceUp }
            val pairGroup = unmatched.groupBy { it.value.item.pairId }.values.firstOrNull { it.size == 2 }
            if (pairGroup != null) {
                soundEngine.playHint()
                peekIndices = pairGroup.map { it.index }.toSet()
                delay(1400)
                peekIndices = emptySet()
            }
        }
    }

    // Check match whenever two cards are flipped
    LaunchedEffect(firstFlippedIndex, secondFlippedIndex) {
        val i1 = firstFlippedIndex
        val i2 = secondFlippedIndex
        if (i1 != null && i2 != null) {
            isChecking = true
            moves++
            val c1 = cards[i1]
            val c2 = cards[i2]
            if (c1.item.pairId == c2.item.pairId) {
                delay(280)
                soundEngine.playMatch()
                cards = cards.mapIndexed { idx, card ->
                    if (idx == i1 || idx == i2) card.copy(isMatched = true, isFaceUp = true) else card
                }
                matchedPairs++
                firstFlippedIndex = null
                secondFlippedIndex = null
                isChecking = false
                if (matchedPairs == pairCount && !completed) {
                    completed = true
                    delay(300)
                    onComplete()
                }
            } else {
                delay(720)
                soundEngine.playWrong()
                onMistake()
                cards = cards.mapIndexed { idx, card ->
                    if (idx == i1 || idx == i2) card.copy(isFaceUp = false) else card
                }
                firstFlippedIndex = null
                secondFlippedIndex = null
                isChecking = false
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = BerryPale,
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth()
                .border(2.dp, BerryPink.copy(alpha = 0.45f), RoundedCornerShape(22.dp))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Pairs: $matchedPairs / $pairCount",
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepNavy
                )
                Text(
                    text = "Moves: $moves",
                    style = MaterialTheme.typography.titleSmall,
                    color = BerryPink
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        val rows = cards.chunked(columns)
        Column(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            rows.forEachIndexed { rIdx, rowCards ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
                ) {
                    rowCards.forEachIndexed { cIdx, card ->
                        val flatIndex = rIdx * columns + cIdx
                        val isRevealed = card.isFaceUp || card.isMatched || flatIndex in peekIndices
                        MemoryCardTile(
                            card = card,
                            isRevealed = isRevealed,
                            isHintPeek = flatIndex in peekIndices,
                            modifier = Modifier
                                .testTag("memory_card_$flatIndex")
                                .weight(1f)
                                .aspectRatio(0.86f),
                            onClick = {
                                if (!isChecking && !card.isFaceUp && !card.isMatched && !completed) {
                                    soundEngine.playFlip()
                                    cards = cards.mapIndexed { idx, c ->
                                        if (idx == flatIndex) c.copy(isFaceUp = true) else c
                                    }
                                    if (firstFlippedIndex == null) {
                                        firstFlippedIndex = flatIndex
                                    } else if (secondFlippedIndex == null && firstFlippedIndex != flatIndex) {
                                        secondFlippedIndex = flatIndex
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MemoryCardTile(
    card: MemoryCardState,
    isRevealed: Boolean,
    isHintPeek: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val rotation by animateFloatAsState(
        targetValue = if (isRevealed) 180f else 0f,
        animationSpec = tween(durationMillis = 320),
        label = "card_flip"
    )
    val matchScale by animateFloatAsState(
        targetValue = if (card.isMatched) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "match_scale"
    )

    Box(
        modifier = modifier
            .scale(matchScale)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            }
            .clip(RoundedCornerShape(20.dp))
            .clickable(enabled = !card.isMatched, onClick = onClick)
    ) {
        if (rotation <= 90f) {
            // Card Back — vibrant berry-violet star pattern
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            listOf(BerryPink, GrapeViolet)
                        )
                    )
                    .border(3.dp, Color.White, RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "★",
                    fontSize = 30.sp,
                    color = SunshineYellow
                )
            }
        } else {
            // Card Front (un-mirrored with rotationY = 180f)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { rotationY = 180f }
                    .background(if (card.isMatched) MeadowPale else card.item.bgTint)
                    .border(
                        width = if (isHintPeek) 4.dp else 3.dp,
                        color = when {
                            card.isMatched -> MeadowGreen
                            isHintPeek -> SunshineYellow
                            else -> Color.White
                        },
                        shape = RoundedCornerShape(20.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text(
                        text = card.item.emoji,
                        fontSize = 34.sp
                    )
                    Text(
                        text = card.item.label,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = DeepNavy,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
