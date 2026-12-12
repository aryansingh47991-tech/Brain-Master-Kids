package com.example.ui.games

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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.example.model.Difficulty
import com.example.ui.theme.BerryPink
import com.example.ui.theme.CardWhite
import com.example.ui.theme.CoralRed
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshinePale
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange
import kotlinx.coroutines.delay

private data class LogicQuestion(
    val categoryTag: String,
    val prompt: String,
    val patternTiles: List<String>,
    val choices: List<String>,
    val correctIndex: Int,
    val hintClue: String
)

private object LogicQuestionBank {
    val allQuestions: List<LogicQuestion> = listOf(
        // Pattern questions
        LogicQuestion(
            categoryTag = "Missing Pattern",
            prompt = "What comes next in the pattern?",
            patternTiles = listOf("🔴", "🔵", "🔴", "🔵", "🔴", "?"),
            choices = listOf("🔵", "🟡", "🟢", "🔴"),
            correctIndex = 0,
            hintClue = "It switches Red, Blue, Red, Blue!"
        ),
        LogicQuestion(
            categoryTag = "Missing Pattern",
            prompt = "Complete the sunny sequence!",
            patternTiles = listOf("🌞", "🌙", "⭐", "🌞", "🌙", "?"),
            choices = listOf("☁️", "⭐", "🌞", "🌙"),
            correctIndex = 1,
            hintClue = "Sun, Moon, Star repeats every 3!"
        ),
        LogicQuestion(
            categoryTag = "Guess What Comes Next",
            prompt = "Look at the growing stars:",
            patternTiles = listOf("⭐", "⭐⭐", "⭐⭐⭐", "?"),
            choices = listOf("⭐⭐⭐⭐", "⭐⭐", "⭐", "🌙"),
            correctIndex = 0,
            hintClue = "Each box adds 1 more star!"
        ),
        LogicQuestion(
            categoryTag = "Number Pattern",
            prompt = "What number comes next?",
            patternTiles = listOf("2", "4", "6", "8", "?"),
            choices = listOf("9", "10", "12", "7"),
            correctIndex = 1,
            hintClue = "Count forward by 2 each step!"
        ),
        LogicQuestion(
            categoryTag = "Odd One Out",
            prompt = "Which one does NOT belong?",
            patternTiles = listOf("🍎", "🍌", "🍓", "🚗"),
            choices = listOf("🍎 Apple", "🍌 Banana", "🚗 Car", "🍓 Berry"),
            correctIndex = 2,
            hintClue = "Three of them are yummy fruits!"
        ),
        LogicQuestion(
            categoryTag = "Clever Riddle",
            prompt = "A frog has 4 legs. How many legs do 2 frogs have?",
            patternTiles = listOf("🐸", "+", "🐸", "=", "?"),
            choices = listOf("6 legs", "8 legs", "4 legs", "10 legs"),
            correctIndex = 1,
            hintClue = "Add 4 + 4 together!"
        ),
        LogicQuestion(
            categoryTag = "Direction Dance",
            prompt = "Which arrow comes next?",
            patternTiles = listOf("⬆️", "➡️", "⬇️", "⬅️", "⬆️", "?"),
            choices = listOf("➡️", "⬇️", "⬅️", "⬆️"),
            correctIndex = 0,
            hintClue = "The arrow turns clockwise each time!"
        ),
        LogicQuestion(
            categoryTag = "Missing Pattern",
            prompt = "Fill the missing fruit!",
            patternTiles = listOf("🍉", "🍉", "🍇", "🍉", "🍉", "?"),
            choices = listOf("🍉", "🍎", "🍇", "🍌"),
            correctIndex = 2,
            hintClue = "Two melons, then one grape!"
        ),
        LogicQuestion(
            categoryTag = "Tall & Small",
            prompt = "Mia is taller than Sam. Leo is taller than Mia. Who is tallest?",
            patternTiles = listOf("Sam", "<", "Mia", "<", "Leo"),
            choices = listOf("Sam", "Mia", "Leo", "Same height"),
            correctIndex = 2,
            hintClue = "Look at the very right end of the chain!"
        ),
        LogicQuestion(
            categoryTag = "Number Pattern",
            prompt = "What comes next?",
            patternTiles = listOf("5", "10", "15", "20", "?"),
            choices = listOf("22", "25", "30", "21"),
            correctIndex = 1,
            hintClue = "Jump forward by 5!"
        ),
        LogicQuestion(
            categoryTag = "Odd One Out",
            prompt = "Which creature CANNOT fly?",
            patternTiles = listOf("🦅", "🦋", "🐝", "🐢"),
            choices = listOf("🦅 Eagle", "🦋 Butterfly", "🐢 Turtle", "🐝 Bee"),
            correctIndex = 2,
            hintClue = "Look for the animal with a shell and no wings!"
        ),
        LogicQuestion(
            categoryTag = "Guess What Comes Next",
            prompt = "What comes after Thursday?",
            patternTiles = listOf("Tue", "Wed", "Thu", "?"),
            choices = listOf("Monday", "Friday", "Sunday", "Wednesday"),
            correctIndex = 1,
            hintClue = "Say the days of the week aloud!"
        ),
        LogicQuestion(
            categoryTag = "Number Pattern",
            prompt = "Spot the mystery middle number:",
            patternTiles = listOf("10", "20", "?", "40", "50"),
            choices = listOf("25", "30", "35", "15"),
            correctIndex = 1,
            hintClue = "Count by tens: 10, 20, ..."
        ),
        LogicQuestion(
            categoryTag = "Clever Logic",
            prompt = "A bicycle has 2 wheels. How many wheels on 3 bicycles?",
            patternTiles = listOf("🚲", "🚲", "🚲"),
            choices = listOf("4", "5", "6", "8"),
            correctIndex = 2,
            hintClue = "Count 2 + 2 + 2!"
        ),
        LogicQuestion(
            categoryTag = "Shape Pattern",
            prompt = "What shape completes the row?",
            patternTiles = listOf("🔺", "🟦", "⭐", "🔺", "🟦", "?"),
            choices = listOf("🔺", "⭐", "🟦", "🟢"),
            correctIndex = 1,
            hintClue = "Triangle, Square, Star!"
        ),
        LogicQuestion(
            categoryTag = "Clever Riddle",
            prompt = "If today is sunny and every sunny day has clouds, what is in the sky?",
            patternTiles = listOf("☀️", "➜", "?"),
            choices = listOf("Snow", "Clouds ☁️", "Fireworks", "Leaves"),
            correctIndex = 1,
            hintClue = "Re-read: every sunny day has..."
        ),
        LogicQuestion(
            categoryTag = "Number Pattern",
            prompt = "Count backwards! What's next?",
            patternTiles = listOf("12", "10", "8", "6", "?"),
            choices = listOf("5", "4", "3", "2"),
            correctIndex = 1,
            hintClue = "Subtract 2 each time!"
        ),
        LogicQuestion(
            categoryTag = "Guess What Comes Next",
            prompt = "Complete the cozy rhythm:",
            patternTiles = listOf("🐱", "🐶", "🐶", "🐱", "🐶", "?"),
            choices = listOf("🐱", "🐸", "🐶", "🦊"),
            correctIndex = 2,
            hintClue = "One cat, then TWO puppies!"
        )
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LogicChallengeGame(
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
    val roundCount = when (difficulty) {
        Difficulty.EASY -> 3
        Difficulty.MEDIUM -> 4
        Difficulty.HARD -> 5
    }

    val questions = remember(levelId, variantIndex, difficulty, restartKey) {
        val bank = LogicQuestionBank.allQuestions
        val start = (variantIndex * 3 + levelId) % bank.size
        List(roundCount) { idx -> bank[(start + idx) % bank.size] }
    }

    var currentIndex by remember(levelId, difficulty, restartKey) { mutableIntStateOf(0) }
    var wrongIndex by remember(levelId, difficulty, restartKey) { mutableStateOf<Int?>(null) }
    var eliminated by remember(levelId, difficulty, restartKey) { mutableStateOf<Set<Int>>(emptySet()) }
    var showClue by remember(levelId, difficulty, restartKey) { mutableStateOf(false) }
    var solvedCurrent by remember(levelId, difficulty, restartKey) { mutableStateOf(false) }

    val question = questions[currentIndex.coerceIn(0, questions.lastIndex)]

    LaunchedEffect(keyboardChoiceEvent) {
        val evt = keyboardChoiceEvent ?: return@LaunchedEffect
        val choiceIdx = evt.first
        if (choiceIdx in question.choices.indices && !solvedCurrent && choiceIdx !in eliminated) {
            if (choiceIdx == question.correctIndex) {
                solvedCurrent = true
                soundEngine.playCorrect()
            } else {
                wrongIndex = choiceIdx
                soundEngine.playWrong()
                onMistake()
            }
        }
    }

    LaunchedEffect(hintTrigger) {
        if (hintTrigger > 0 && !solvedCurrent) {
            showClue = true
            val wrongIndices = question.choices.indices.filter { it != question.correctIndex }
            eliminated = wrongIndices.take(2).toSet()
            soundEngine.playHint()
        }
    }

    LaunchedEffect(wrongIndex) {
        if (wrongIndex != null) {
            delay(450)
            wrongIndex = null
        }
    }

    LaunchedEffect(solvedCurrent) {
        if (solvedCurrent) {
            delay(560)
            solvedCurrent = false
            showClue = false
            eliminated = emptySet()
            if (currentIndex + 1 >= questions.size) {
                onComplete()
            } else {
                currentIndex++
            }
        }
    }

    val buttonColors = listOf(SkyPrimary, BerryPink, MeadowGreen, GrapeViolet)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .widthIn(max = 540.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Brain Teaser ${currentIndex + 1} / ${questions.size}",
                style = MaterialTheme.typography.titleSmall,
                color = MutedSlate
            )
            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / questions.size },
                modifier = Modifier
                    .widthIn(max = 180.dp)
                    .height(10.dp)
                    .clip(RoundedCornerShape(50)),
                color = SunshineGold,
                trackColor = CardWhite
            )
        }

        Spacer(Modifier.height(12.dp))

        // Logic Question Card
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = CardWhite,
            shadowElevation = 5.dp,
            modifier = Modifier
                .widthIn(max = 540.dp)
                .fillMaxWidth()
                .border(3.dp, SunshineYellow, RoundedCornerShape(28.dp))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(SunshinePale)
                        .padding(horizontal = 14.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = "💡 ${question.categoryTag}",
                        style = MaterialTheme.typography.labelMedium,
                        color = DeepNavy
                    )
                }

                Spacer(Modifier.height(12.dp))

                Text(
                    text = question.prompt,
                    style = MaterialTheme.typography.headlineSmall,
                    color = DeepNavy,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(16.dp))

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    question.patternTiles.forEach { tile ->
                        val isMystery = tile == "?"
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(if (isMystery) SunshineYellow else Color(0xFFF2F6FF))
                                .border(
                                    width = 2.dp,
                                    color = if (isMystery) TangerineOrange else Color(0xFFDCE6F7),
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = tile,
                                style = MaterialTheme.typography.titleLarge.copy(fontSize = 22.sp),
                                color = DeepNavy
                            )
                        }
                    }
                }

                if (showClue) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Hint: ${question.hintClue}",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = TangerineOrange,
                        textAlign = TextAlign.Center
                    )
                }

                if (solvedCurrent) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "🌟 Brilliant Thinking!",
                        style = MaterialTheme.typography.titleMedium,
                        color = MeadowGreen
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        // 2x2 Big Choice Cards
        Column(
            modifier = Modifier
                .widthIn(max = 540.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            question.choices.chunked(2).forEachIndexed { rIdx, pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    pair.forEachIndexed { cIdx, label ->
                        val choiceIdx = rIdx * 2 + cIdx
                        val isElim = choiceIdx in eliminated
                        val isWrong = wrongIndex == choiceIdx
                        val isRight = solvedCurrent && choiceIdx == question.correctIndex
                        val bg = when {
                            isElim -> Color(0xFFE1E7F2)
                            isRight -> MeadowGreen
                            isWrong -> CoralRed
                            else -> buttonColors[choiceIdx % buttonColors.size]
                        }

                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = bg,
                            shadowElevation = if (isElim) 0.dp else 5.dp,
                            modifier = Modifier
                                .testTag("logic_choice_$choiceIdx")
                                .weight(1f)
                                .defaultMinSize(minHeight = 76.dp)
                                .border(3.dp, Color.White.copy(alpha = 0.6f), RoundedCornerShape(22.dp))
                                .clickable(enabled = !solvedCurrent && !isElim) {
                                    if (choiceIdx == question.correctIndex) {
                                        solvedCurrent = true
                                        soundEngine.playCorrect()
                                    } else {
                                        wrongIndex = choiceIdx
                                        soundEngine.playWrong()
                                        onMistake()
                                    }
                                }
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(14.dp)
                            ) {
                                Text(
                                    text = if (isElim) "✕" else label,
                                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 21.sp),
                                    color = if (isElim) MutedSlate else Color.White,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
