package com.example.ui.games

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SoundEngine
import com.example.model.Difficulty
import com.example.ui.theme.BerryPink
import com.example.ui.theme.CardWhite
import com.example.ui.theme.CoralRed
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowPale
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.SkyLight
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SoftBorder
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshinePale
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.TangerinePale
import kotlinx.coroutines.delay
import kotlin.random.Random

private data class MathQuestion(
    val prompt: String,
    val visualEmoji: String?,
    val visualA: Int,
    val visualB: Int,
    val visualOp: String,
    val correctAnswer: Int,
    val choices: List<Int>
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NumberPuzzleGame(
    levelId: Int,
    variantIndex: Int,
    difficulty: Difficulty,
    restartKey: Int,
    hintTrigger: Int,
    keyboardChoiceEvent: Pair<Int, Int>? = null,
    soundEngine: SoundEngine,
    onMistake: () -> Unit,
    onComplete: () -> Unit
) {
    // Alternate between Number Ordering puzzles (even variants) and Math Puzzles (odd variants)
    val isMathMode = variantIndex % 2 == 1

    if (isMathMode) {
        MathPuzzleSubGame(
            levelId = levelId,
            variantIndex = variantIndex,
            difficulty = difficulty,
            restartKey = restartKey,
            hintTrigger = hintTrigger,
            keyboardChoiceEvent = keyboardChoiceEvent,
            soundEngine = soundEngine,
            onMistake = onMistake,
            onComplete = onComplete
        )
    } else {
        NumberOrderSubGame(
            levelId = levelId,
            variantIndex = variantIndex,
            difficulty = difficulty,
            restartKey = restartKey,
            hintTrigger = hintTrigger,
            soundEngine = soundEngine,
            onMistake = onMistake,
            onComplete = onComplete
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun NumberOrderSubGame(
    levelId: Int,
    variantIndex: Int,
    difficulty: Difficulty,
    restartKey: Int,
    hintTrigger: Int,
    soundEngine: SoundEngine,
    onMistake: () -> Unit,
    onComplete: () -> Unit
) {
    val count = when (difficulty) {
        Difficulty.EASY -> 6
        Difficulty.MEDIUM -> 8
        Difficulty.HARD -> 10
    }
    val v = variantIndex % 10
    val descending = v == 6
    val step = when (v) {
        0 -> 1
        2 -> 2
        4 -> 5
        6 -> 1
        8 -> 10
        else -> 1
    }
    val startBase = when (difficulty) {
        Difficulty.EASY -> if (step == 1) 1 + (variantIndex / 10) * 3 else step
        Difficulty.MEDIUM -> if (step == 1) 5 + variantIndex else step * 2
        Difficulty.HARD -> if (step == 1) 12 + variantIndex * 2 else step * 3
    }

    val targetSequence = remember(levelId, difficulty, restartKey) {
        val list = List(count) { i -> startBase + i * step }
        if (descending) list.reversed() else list
    }

    val scrambledNumbers = remember(levelId, difficulty, restartKey) {
        val rng = Random(levelId * 97 + difficulty.ordinal * 31 + restartKey * 13)
        var shuffled = targetSequence.shuffled(rng)
        if (shuffled == targetSequence) {
            shuffled = targetSequence.reversed()
        }
        shuffled
    }

    val placed = remember(levelId, difficulty, restartKey) { mutableStateListOf<Int>() }
    var wrongFlashNumber by remember(levelId, difficulty, restartKey) { mutableStateOf<Int?>(null) }
    var hintedNumber by remember(levelId, difficulty, restartKey) { mutableStateOf<Int?>(null) }
    var completed by remember(levelId, difficulty, restartKey) { mutableStateOf(false) }

    LaunchedEffect(hintTrigger) {
        if (hintTrigger > 0 && !completed) {
            val nextExpected = targetSequence.getOrNull(placed.size)
            if (nextExpected != null) {
                hintedNumber = nextExpected
                soundEngine.playHint()
            }
        }
    }

    LaunchedEffect(wrongFlashNumber) {
        if (wrongFlashNumber != null) {
            delay(450)
            wrongFlashNumber = null
        }
    }

    val tileColors = remember {
        listOf(SkyPrimary, TangerineOrange, MeadowGreen, BerryPink, GrapeViolet, SunshineGold)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = TangerinePale,
            modifier = Modifier
                .widthIn(max = 560.dp)
                .fillMaxWidth()
                .border(2.dp, TangerineOrange.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (descending) {
                        "Tap numbers from BIGGEST to SMALLEST!"
                    } else if (step > 1) {
                        "Count by ${step}s! Tap in order:"
                    } else {
                        "Tap numbers from SMALLEST to BIGGEST!"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepNavy,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = { placed.size.toFloat() / targetSequence.size.coerceAtLeast(1) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(50)),
                    color = MeadowGreen,
                    trackColor = CardWhite
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // Answer Train Slots
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = CardWhite,
            shadowElevation = 3.dp,
            modifier = Modifier
                .widthIn(max = 560.dp)
                .fillMaxWidth()
                .border(2.dp, SoftBorder, RoundedCornerShape(24.dp))
        ) {
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                targetSequence.forEachIndexed { idx, _ ->
                    val value = placed.getOrNull(idx)
                    val isCurrentSlot = idx == placed.size
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                when {
                                    value != null -> MeadowGreen
                                    isCurrentSlot -> SunshinePale
                                    else -> Color(0xFFF1F5FC)
                                }
                            )
                            .border(
                                width = if (isCurrentSlot) 3.dp else 2.dp,
                                color = when {
                                    value != null -> Color.White
                                    isCurrentSlot -> SunshineYellow
                                    else -> SoftBorder
                                },
                                shape = RoundedCornerShape(16.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = value?.toString() ?: "?",
                            style = MaterialTheme.typography.titleLarge.copy(fontSize = 22.sp),
                            color = if (value != null) Color.White else MutedSlate
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(22.dp))

        Text(
            text = "Pick the next number:",
            style = MaterialTheme.typography.titleSmall,
            color = MutedSlate
        )

        Spacer(Modifier.height(12.dp))

        // Scrambled Number Buttons
        FlowRow(
            modifier = Modifier
                .widthIn(max = 560.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            scrambledNumbers.forEachIndexed { idx, num ->
                val isAlreadyPlaced = num in placed
                val isHinted = hintedNumber == num
                val isWrong = wrongFlashNumber == num
                val scale by animateFloatAsState(
                    targetValue = when {
                        isAlreadyPlaced -> 0.85f
                        isHinted -> 1.12f
                        else -> 1f
                    },
                    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                    label = "num_scale"
                )
                val bg by animateColorAsState(
                    targetValue = when {
                        isAlreadyPlaced -> Color(0xFFE6ECF7)
                        isWrong -> CoralRed
                        isHinted -> SunshineYellow
                        else -> tileColors[idx % tileColors.size]
                    },
                    label = "num_bg"
                )

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = bg,
                    shadowElevation = if (isAlreadyPlaced) 0.dp else 5.dp,
                    modifier = Modifier
                        .testTag("number_tile_$num")
                        .size(72.dp)
                        .scale(scale)
                        .border(
                            width = if (isHinted) 4.dp else 2.dp,
                            color = if (isHinted) DeepNavy else Color.White.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .clickable(enabled = !isAlreadyPlaced && !completed) {
                            val expected = targetSequence[placed.size]
                            if (num == expected) {
                                placed.add(num)
                                hintedNumber = null
                                soundEngine.playCorrect()
                                if (placed.size == targetSequence.size) {
                                    completed = true
                                    onComplete()
                                }
                            } else {
                                wrongFlashNumber = num
                                soundEngine.playWrong()
                                onMistake()
                            }
                        }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = num.toString(),
                            style = MaterialTheme.typography.headlineLarge.copy(fontSize = 26.sp),
                            color = when {
                                isAlreadyPlaced -> Color(0xFFA8B4CA)
                                isHinted -> DeepNavy
                                else -> Color.White
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MathPuzzleSubGame(
    levelId: Int,
    variantIndex: Int,
    difficulty: Difficulty,
    restartKey: Int,
    hintTrigger: Int,
    keyboardChoiceEvent: Pair<Int, Int>? = null,
    soundEngine: SoundEngine,
    onMistake: () -> Unit,
    onComplete: () -> Unit
) {
    val totalRounds = when (difficulty) {
        Difficulty.EASY -> 3
        Difficulty.MEDIUM -> 4
        Difficulty.HARD -> 5
    }

    val questions = remember(levelId, difficulty, restartKey) {
        generateMathQuestions(levelId, variantIndex, difficulty, totalRounds, restartKey)
    }

    var currentIndex by remember(levelId, difficulty, restartKey) { mutableIntStateOf(0) }
    var feedbackState by remember(levelId, difficulty, restartKey) { mutableStateOf<String?>(null) }
    var wrongChoice by remember(levelId, difficulty, restartKey) { mutableStateOf<Int?>(null) }
    var eliminatedChoices by remember(levelId, difficulty, restartKey) { mutableStateOf<Set<Int>>(emptySet()) }
    var locked by remember(levelId, difficulty, restartKey) { mutableStateOf(false) }

    val question = questions[currentIndex.coerceIn(0, questions.lastIndex)]

    LaunchedEffect(keyboardChoiceEvent) {
        val evt = keyboardChoiceEvent ?: return@LaunchedEffect
        val choice = question.choices.getOrNull(evt.first) ?: return@LaunchedEffect
        if (!locked && choice !in eliminatedChoices) {
            if (choice == question.correctAnswer) {
                locked = true
                feedbackState = "correct"
                soundEngine.playCorrect()
            } else {
                wrongChoice = choice
                soundEngine.playWrong()
                onMistake()
            }
        }
    }

    LaunchedEffect(hintTrigger) {
        if (hintTrigger > 0 && !locked) {
            val wrongOnes = question.choices.filter { it != question.correctAnswer }
            eliminatedChoices = wrongOnes.take(2).toSet()
            soundEngine.playHint()
        }
    }

    LaunchedEffect(wrongChoice) {
        if (wrongChoice != null) {
            delay(450)
            wrongChoice = null
        }
    }

    LaunchedEffect(feedbackState) {
        if (feedbackState == "correct") {
            delay(520)
            feedbackState = null
            eliminatedChoices = emptySet()
            if (currentIndex + 1 >= questions.size) {
                onComplete()
            } else {
                currentIndex++
                locked = false
            }
        }
    }

    val choiceColors = listOf(SkyPrimary, MeadowGreen, GrapeViolet, TangerineOrange)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Question ${currentIndex + 1} of ${questions.size}",
                style = MaterialTheme.typography.titleSmall,
                color = MutedSlate
            )
            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / questions.size },
                modifier = Modifier
                    .widthIn(max = 200.dp)
                    .height(10.dp)
                    .clip(RoundedCornerShape(50)),
                color = TangerineOrange,
                trackColor = CardWhite
            )
        }

        Spacer(Modifier.height(14.dp))

        // Equation Card
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = CardWhite,
            shadowElevation = 5.dp,
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth()
                .border(3.dp, TangerineOrange.copy(alpha = 0.55f), RoundedCornerShape(28.dp))
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = question.prompt,
                    style = MaterialTheme.typography.displayMedium.copy(fontSize = 36.sp),
                    color = DeepNavy,
                    textAlign = TextAlign.Center
                )

                // Cute visual emoji helper for Easy & small numbers!
                if (question.visualEmoji != null && question.visualA <= 8 && question.visualB <= 8) {
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(SunshinePale, RoundedCornerShape(16.dp))
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = question.visualEmoji.repeat(question.visualA),
                            fontSize = 22.sp
                        )
                        Text(
                            text = "  ${question.visualOp}  ",
                            style = MaterialTheme.typography.titleLarge,
                            color = TangerineOrange
                        )
                        Text(
                            text = question.visualEmoji.repeat(question.visualB),
                            fontSize = 22.sp
                        )
                    }
                }

                if (feedbackState == "correct") {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "🎉 Correct! Great math!",
                        style = MaterialTheme.typography.titleMedium,
                        color = MeadowGreen
                    )
                }
            }
        }

        Spacer(Modifier.height(22.dp))

        // 2x2 Big Colorful Answer Buttons
        Column(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            question.choices.chunked(2).forEachIndexed { rowIdx, rowChoices ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowChoices.forEachIndexed { colIdx, choice ->
                        val idx = rowIdx * 2 + colIdx
                        val isEliminated = choice in eliminatedChoices
                        val isWrong = wrongChoice == choice
                        val isCorrectShown = feedbackState == "correct" && choice == question.correctAnswer
                        val bgColor = when {
                            isEliminated -> Color(0xFFE1E7F2)
                            isCorrectShown -> MeadowGreen
                            isWrong -> CoralRed
                            else -> choiceColors[idx % choiceColors.size]
                        }

                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = bgColor,
                            shadowElevation = if (isEliminated) 0.dp else 5.dp,
                            modifier = Modifier
                                .testTag("math_choice_$choice")
                                .weight(1f)
                                .defaultMinSize(minHeight = 76.dp)
                                .border(3.dp, Color.White.copy(alpha = 0.6f), RoundedCornerShape(22.dp))
                                .clickable(enabled = !locked && !isEliminated) {
                                    if (choice == question.correctAnswer) {
                                        locked = true
                                        feedbackState = "correct"
                                        soundEngine.playCorrect()
                                    } else {
                                        wrongChoice = choice
                                        soundEngine.playWrong()
                                        onMistake()
                                    }
                                }
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = if (isEliminated) "✕" else choice.toString(),
                                    style = MaterialTheme.typography.displayMedium.copy(fontSize = 30.sp),
                                    color = if (isEliminated) MutedSlate else Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun generateMathQuestions(
    levelId: Int,
    variantIndex: Int,
    difficulty: Difficulty,
    count: Int,
    restartKey: Int
): List<MathQuestion> {
    val rng = Random(levelId * 131 + difficulty.ordinal * 41 + restartKey * 17)
    val emojis = listOf("🍎", "⭐", "🍓", "🍪", "🎈")

    return List(count) { i ->
        val emoji = emojis[(levelId + i) % emojis.size]
        val v = variantIndex % 10
        val (prompt, answer, visEmoji, visA, visB, visOp) = when {
            // Variant 1: Cheerful Addition
            v == 1 -> {
                val maxVal = when (difficulty) {
                    Difficulty.EASY -> 6
                    Difficulty.MEDIUM -> 14
                    Difficulty.HARD -> 28
                }
                val a = rng.nextInt(1, maxVal + 1)
                val b = rng.nextInt(1, maxVal + 1)
                val ans = a + b
                MathTuple("$a + $b = ?", ans, if (difficulty == Difficulty.EASY) emoji else null, a, b, "+")
            }
            // Variant 3: Berry Subtraction
            v == 3 -> {
                val maxVal = when (difficulty) {
                    Difficulty.EASY -> 8
                    Difficulty.MEDIUM -> 18
                    Difficulty.HARD -> 35
                }
                val a = rng.nextInt(3, maxVal + 1)
                val b = rng.nextInt(1, a)
                val ans = a - b
                MathTuple("$a − $b = ?", ans, if (difficulty == Difficulty.EASY) emoji else null, a, b, "−")
            }
            // Variant 5: Missing Operand (? + b = total)
            v == 5 -> {
                val maxVal = when (difficulty) {
                    Difficulty.EASY -> 7
                    Difficulty.MEDIUM -> 14
                    Difficulty.HARD -> 25
                }
                val missing = rng.nextInt(1, maxVal + 1)
                val b = rng.nextInt(1, maxVal + 1)
                val total = missing + b
                MathTuple("? + $b = $total", missing, null, 0, 0, "+")
            }
            // Variant 7+: Mixed Add / Sub / Multiply
            else -> {
                val opPick = (i + variantIndex) % 3
                when (opPick) {
                    0 -> {
                        val a = rng.nextInt(2, if (difficulty == Difficulty.EASY) 6 else 10)
                        val b = rng.nextInt(2, if (difficulty == Difficulty.EASY) 4 else if (difficulty == Difficulty.MEDIUM) 6 else 9)
                        MathTuple("$a × $b = ?", a * b, null, 0, 0, "×")
                    }
                    1 -> {
                        val a = rng.nextInt(6, if (difficulty == Difficulty.EASY) 12 else 26)
                        val b = rng.nextInt(2, a)
                        MathTuple("$a − $b = ?", a - b, null, 0, 0, "−")
                    }
                    else -> {
                        val a = rng.nextInt(4, if (difficulty == Difficulty.EASY) 10 else 25)
                        val b = rng.nextInt(3, if (difficulty == Difficulty.EASY) 9 else 20)
                        MathTuple("$a + $b = ?", a + b, null, 0, 0, "+")
                    }
                }
            }
        }

        val distractors = mutableSetOf(answer)
        var tries = 0
        while (distractors.size < 4 && tries < 40) {
            tries++
            val delta = rng.nextInt(-5, 6)
            val candidate = (answer + delta).coerceAtLeast(0)
            if (candidate != answer) distractors.add(candidate)
        }
        var fallback = answer + 1
        while (distractors.size < 4) {
            distractors.add(fallback++)
        }

        MathQuestion(
            prompt = prompt,
            visualEmoji = visEmoji,
            visualA = visA,
            visualB = visB,
            visualOp = visOp,
            correctAnswer = answer,
            choices = distractors.shuffled(rng)
        )
    }
}

private data class MathTuple(
    val prompt: String,
    val answer: Int,
    val visEmoji: String?,
    val visA: Int,
    val visB: Int,
    val visOp: String
)
