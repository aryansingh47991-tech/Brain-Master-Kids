package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.audio.HindiVoiceHelper
import com.example.audio.SoundEngine
import com.example.audio.VoiceEngine
import com.example.data.LearningCatalog
import com.example.model.DragMatchPair
import com.example.model.LearningLesson
import com.example.model.LessonCompletionResult
import com.example.model.LessonSpecialTool
import com.example.model.MascotMood
import com.example.model.PlayerProgress
import com.example.ui.components.CartoonLearningArtwork
import com.example.ui.components.ConfettiCelebration
import com.example.ui.components.LearningCategoryBackdrop
import com.example.ui.components.MascotReactionBanner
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
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineDark
import com.example.ui.theme.TangerineOrange
import kotlin.math.roundToInt

@Composable
fun LessonActivityScreen(
    lessonId: String,
    progress: PlayerProgress,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    completionResult: LessonCompletionResult?,
    onToggleVoice: () -> Unit,
    onRecordSeconds: (Long) -> Unit,
    onLessonFinished: (lessonId: String, correct: Int, total: Int) -> Unit,
    onNextLesson: (String) -> Unit,
    onOpenCertificates: () -> Unit,
    onBack: () -> Unit
) {
    val lesson = remember(lessonId) { LearningCatalog.getLesson(lessonId) }
    var stage by remember(lessonId) { mutableIntStateOf(0) } // 0=Learn, 1=Match, 2=Spelling, 3=Quiz
    var mascotMood by remember(lessonId) { mutableStateOf(MascotMood.WELCOMING) }
    var mascotMessage by remember(lessonId) { mutableStateOf("Tap Listen to hear & learn ${lesson.title}!") }
    var sessionStartMs by remember(lessonId) { mutableStateOf(System.currentTimeMillis()) }

    BackHandler { onBack() }

    DisposableEffect(lessonId) {
        sessionStartMs = System.currentTimeMillis()
        onDispose {
            val elapsedSec = ((System.currentTimeMillis() - sessionStartMs) / 1000L).coerceIn(1L, 3600L)
            onRecordSeconds(elapsedSec)
            voiceEngine.stop()
        }
    }

    val stageNames = listOf("1. Learn", "2. Match", "3. Spell", "4. Quiz")

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop(ageGroup = lesson.ageGroup, subject = lesson.subject)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PlayfulIconCircleButton(
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    containerColor = Color.White,
                    iconTint = InkDark,
                    testTag = "lesson_back_button",
                    onClick = onBack
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${lesson.iconEmoji} ${lesson.title}",
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1
                    )
                    Text(
                        text = "${lesson.ageGroup.title} • ${lesson.subject.label}",
                        style = MaterialTheme.typography.labelMedium,
                        color = InkMuted
                    )
                }
                PlayfulIconCircleButton(
                    icon = if (progress.voiceEnabled) Icons.AutoMirrored.Filled.VolumeUp else Icons.AutoMirrored.Filled.VolumeOff,
                    contentDescription = if (progress.voiceEnabled) "Mute voice" else "Enable voice",
                    containerColor = if (progress.voiceEnabled) MeadowGreen else Color(0xFFB0BEC5),
                    iconTint = Color.White,
                    testTag = "lesson_voice_toggle",
                    onClick = onToggleVoice
                )
            }

            Spacer(Modifier.height(10.dp))

            // 4-stage stepper
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                stageNames.forEachIndexed { idx, label ->
                    val active = idx == stage
                    val done = idx < stage
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable {
                                soundEngine.playTap()
                                stage = idx
                            }
                            .testTag("lesson_stage_tab_$idx"),
                        shape = RoundedCornerShape(14.dp),
                        color = when {
                            active -> lesson.accentColor
                            done -> MeadowGreen
                            else -> Color.White.copy(alpha = 0.85f)
                        }
                    ) {
                        Text(
                            text = if (done) "✓ $label" else label,
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                            style = MaterialTheme.typography.labelMedium,
                            color = if (active || done) Color.White else InkDark,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            maxLines = 1
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            MascotReactionBanner(
                mascot = progress.selectedMascot,
                mood = mascotMood,
                message = mascotMessage,
                accessory = progress.equippedAccessory
            )

            Spacer(Modifier.height(10.dp))

            // Active interactive stage content
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (stage) {
                    0 -> LearnFlashcardsStage(
                        lesson = lesson,
                        soundEngine = soundEngine,
                        voiceEngine = voiceEngine,
                        onMascotSay = { mood, msg ->
                            mascotMood = mood
                            mascotMessage = msg
                        },
                        onContinueToMatch = {
                            soundEngine.playCorrect()
                            mascotMood = MascotMood.PLAYING
                            mascotMessage = "Drag or tap each label to match its picture!"
                            stage = 1
                        }
                    )
                    1 -> DragMatchStage(
                        pairs = lesson.matchPairs,
                        accentColor = lesson.accentColor,
                        soundEngine = soundEngine,
                        voiceEngine = voiceEngine,
                        onMascotSay = { mood, msg ->
                            mascotMood = mood
                            mascotMessage = msg
                        },
                        onStageComplete = {
                            soundEngine.playCorrect()
                            mascotMood = MascotMood.SOLVED
                            mascotMessage = "Super matching! Now fill in the missing letters!"
                            stage = 2
                        }
                    )
                    2 -> SpellingStage(
                        items = lesson.spellingItems,
                        accentColor = lesson.accentColor,
                        soundEngine = soundEngine,
                        voiceEngine = voiceEngine,
                        onMascotSay = { mood, msg ->
                            mascotMood = mood
                            mascotMessage = msg
                        },
                        onStageComplete = {
                            soundEngine.playCorrect()
                            mascotMood = MascotMood.PLAYING
                            mascotMessage = "Time for a quick fun quiz to win your stars!"
                            stage = 3
                        }
                    )
                    else -> QuizStage(
                        lesson = lesson,
                        soundEngine = soundEngine,
                        voiceEngine = voiceEngine,
                        onMascotSay = { mood, msg ->
                            mascotMood = mood
                            mascotMessage = msg
                        },
                        onQuizFinished = { correct, total ->
                            mascotMood = MascotMood.REWARD_EARNED
                            mascotMessage = "Woohoo! Lesson complete!"
                            onLessonFinished(lesson.id, correct, total)
                        }
                    )
                }
            }
        }

        // Lesson Completion Victory Overlay
        if (completionResult != null) {
            LessonVictoryOverlay(
                result = completionResult,
                nextLessonId = LearningCatalog.getNextLessonInGroup(lesson.id)?.id,
                onNextLesson = onNextLesson,
                onViewCertificates = onOpenCertificates,
                onBackToDashboard = onBack
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LearnFlashcardsStage(
    lesson: LearningLesson,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onMascotSay: (MascotMood, String) -> Unit,
    onContinueToMatch: () -> Unit
) {
    var cardIndex by remember(lesson.id) { mutableIntStateOf(0) }
    val card = lesson.cards[cardIndex.coerceIn(0, lesson.cards.lastIndex)]
    var selectedTable by remember { mutableIntStateOf(2) }
    var selectedNumberRange by remember { mutableIntStateOf(0) } // 0=1..25, 1=26..50, 2=51..75, 3=76..100

    LaunchedEffect(card.id) {
        voiceEngine.speak(card.spokenText, isHindi = card.isHindi)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Big 3D Picture Flashcard
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            border = BorderStroke(3.dp, card.accentColor.copy(alpha = 0.55f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = card.accentColor.copy(alpha = 0.16f)
                    ) {
                        Text(
                            text = "Card ${cardIndex + 1} / ${lesson.cards.size}",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelLarge,
                            color = card.accentColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (card.isHindi) TangerineOrange.copy(alpha = 0.18f) else SkyPrimary.copy(alpha = 0.16f)
                    ) {
                        Text(
                            text = if (card.isHindi) "🇮🇳 हिंदी Voice" else "🇬🇧 English Voice",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelMedium,
                            color = InkDark,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                CartoonLearningArtwork(
                    artKey = card.artKey,
                    countNumber = card.countNumber,
                    accentColor = card.accentColor,
                    size = 156.dp,
                    description = card.title
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = card.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = InkDark,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = card.subtitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = card.accentColor,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                if (card.extraFact.isNotBlank()) {
                    Spacer(Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = SunshineYellow.copy(alpha = 0.25f)
                    ) {
                        Text(
                            text = "✨ ${card.extraFact}",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkDark,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                // Listen & Repeat Voice buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    PlayfulButton(
                        text = "Listen",
                        icon = Icons.AutoMirrored.Filled.VolumeUp,
                        containerColor = SkyPrimary,
                        shadowColor = SkyPrimaryDark,
                        modifier = Modifier.weight(1f),
                        testTag = "flashcard_listen_button",
                        onClick = {
                            soundEngine.playTap()
                            voiceEngine.speak(card.spokenText, isHindi = card.isHindi)
                            onMascotSay(MascotMood.PLAYING, "Say it out loud: ${card.title}!")
                        }
                    )
                    PlayfulButton(
                        text = "Repeat",
                        icon = Icons.Default.Replay,
                        containerColor = TangerineOrange,
                        shadowColor = TangerineDark,
                        modifier = Modifier.weight(1f),
                        testTag = "flashcard_repeat_button",
                        onClick = {
                            soundEngine.playTap()
                            voiceEngine.repeatLast()
                        }
                    )
                }
            }
        }

        // Prev / Next Card controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PlayfulButton(
                text = "Prev",
                icon = Icons.AutoMirrored.Filled.ArrowBack,
                containerColor = if (cardIndex > 0) GrapeViolet else Color(0xFFB0BEC5),
                shadowColor = if (cardIndex > 0) GrapeDark else Color(0xFF90A4AE),
                enabled = cardIndex > 0,
                modifier = Modifier.weight(1f),
                testTag = "flashcard_prev_button",
                onClick = {
                    soundEngine.playTap()
                    cardIndex = (cardIndex - 1).coerceAtLeast(0)
                }
            )
            if (cardIndex < lesson.cards.lastIndex) {
                PlayfulButton(
                    text = "Next Card",
                    icon = Icons.AutoMirrored.Filled.ArrowForward,
                    containerColor = MeadowGreen,
                    shadowColor = MeadowGreenDark,
                    modifier = Modifier.weight(1f),
                    testTag = "flashcard_next_button",
                    onClick = {
                        soundEngine.playTap()
                        cardIndex = (cardIndex + 1).coerceAtMost(lesson.cards.lastIndex)
                    }
                )
            } else {
                PlayfulButton(
                    text = "Play Match!",
                    icon = Icons.AutoMirrored.Filled.ArrowForward,
                    containerColor = BerryPink,
                    shadowColor = BerryPinkDark,
                    modifier = Modifier.weight(1f),
                    testTag = "flashcard_go_match_button",
                    onClick = onContinueToMatch
                )
            }
        }

        // Interactive Special Tools: 1-100 Number Board OR 1-20 Multiplication Tables!
        if (lesson.specialTool == LessonSpecialTool.NUMBERS_1_TO_100) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(2.dp, MeadowGreen)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "🔢 Interactive 1–100 Sound Board (Tap any number!)",
                        style = MaterialTheme.typography.titleSmall,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf("1–25", "26–50", "51–75", "76–100").forEachIndexed { idx, label ->
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        soundEngine.playTap()
                                        selectedNumberRange = idx
                                    },
                                color = if (selectedNumberRange == idx) MeadowGreen else Color(0xFFE8F5E9),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = label,
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    textAlign = TextAlign.Center,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selectedNumberRange == idx) Color.White else InkDark,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    val startNum = selectedNumberRange * 25 + 1
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        maxItemsInEachRow = 5
                    ) {
                        for (n in startNum until startNum + 25) {
                            Surface(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable {
                                        soundEngine.playTap()
                                        val wordEn = LearningCatalog.numberToEnglishWord(n)
                                        val wordHi = HindiVoiceHelper.numberToHindiWord(n)
                                        voiceEngine.speakHindi(wordHi)
                                        onMascotSay(MascotMood.SOLVED, "$n — $wordHi ($wordEn)!")
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0xFFE1F5FE),
                                border = BorderStroke(1.5.dp, SkyPrimary.copy(alpha = 0.5f))
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = n.toString(),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = InkDark
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else if (lesson.specialTool == LessonSpecialTool.TABLES_1_TO_20) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(2.dp, SkyPrimary)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "📊 Interactive Multiplication Tables (1–20)",
                        style = MaterialTheme.typography.titleSmall,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items((1..20).toList()) { num ->
                            Surface(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .clickable {
                                        soundEngine.playTap()
                                        selectedTable = num
                                        voiceEngine.speakHindi(HindiVoiceHelper.tableHeaderHindi(num))
                                    },
                                shape = CircleShape,
                                color = if (selectedTable == num) SkyPrimary else Color(0xFFE3F2FD)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = num.toString(),
                                        color = if (selectedTable == num) Color.White else InkDark,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        maxItemsInEachRow = 2
                    ) {
                        for (m in 1..10) {
                            val ans = selectedTable * m
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth(0.47f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable {
                                        soundEngine.playCorrect()
                                        voiceEngine.speakHindi(HindiVoiceHelper.tableStepHindi(selectedTable, m, ans))
                                        onMascotSay(MascotMood.SOLVED, "$selectedTable × $m = $ans!")
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0xFFFFF8E1),
                                border = BorderStroke(1.5.dp, SunshineGold)
                            ) {
                                Text(
                                    text = "$selectedTable × $m = $ans",
                                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 10.dp),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = InkDark,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }

        // Jump straight to activities button
        PlayfulButton(
            text = "Jump to Activities →",
            containerColor = BerryPink,
            shadowColor = BerryPinkDark,
            modifier = Modifier.fillMaxWidth(),
            testTag = "lesson_jump_activities",
            onClick = onContinueToMatch
        )
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun DragMatchStage(
    pairs: List<DragMatchPair>,
    accentColor: Color,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onMascotSay: (MascotMood, String) -> Unit,
    onStageComplete: () -> Unit
) {
    val shuffledTargets = remember(pairs) { pairs.shuffled() }
    var matchedIndices by remember(pairs) { mutableStateOf(emptySet<Int>()) }
    var selectedPromptIndex by remember(pairs) { mutableStateOf<Int?>(null) }
    val targetBounds = remember(pairs) { mutableStateMapOf<Int, Rect>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "✋ Drag (or tap!) each card onto its matching picture!",
            style = MaterialTheme.typography.titleSmall,
            color = InkDark,
            fontWeight = FontWeight.ExtraBold
        )

        // Draggable / Tappable prompt labels
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            pairs.forEachIndexed { idx, pair ->
                val isMatched = idx in matchedIndices
                val isSelected = selectedPromptIndex == idx
                var dragOffset by remember(pairs, idx) { mutableStateOf(Offset.Zero) }
                var originInRoot by remember(pairs, idx) { mutableStateOf(Offset.Zero) }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .zIndex(if (dragOffset != Offset.Zero) 5f else 1f)
                        .offset { IntOffset(dragOffset.x.roundToInt(), dragOffset.y.roundToInt()) }
                        .onGloballyPositioned { coords ->
                            val b = coords.boundsInRoot()
                            originInRoot = Offset(b.center.x, b.center.y)
                        }
                        .pointerInput(isMatched, pairs) {
                            if (!isMatched) {
                                detectDragGestures(
                                    onDragEnd = {
                                        val dropCenter = originInRoot + dragOffset
                                        val hitTargetIdx = targetBounds.entries.firstOrNull { (_, rect) ->
                                            rect.contains(dropCenter)
                                        }?.key
                                        if (hitTargetIdx != null) {
                                            val targetPair = shuffledTargets[hitTargetIdx]
                                            if (targetPair.promptLabel == pair.promptLabel) {
                                                soundEngine.playMatch()
                                                voiceEngine.speak(pair.targetLabel, pair.isHindi)
                                                matchedIndices = matchedIndices + idx
                                                selectedPromptIndex = null
                                                onMascotSay(MascotMood.SOLVED, "Awesome match! ${pair.promptLabel} → ${pair.targetLabel}!")
                                            } else {
                                                soundEngine.playWrong()
                                                onMascotSay(MascotMood.WRONG, "Nice try! Look closely at the picture!")
                                            }
                                        }
                                        dragOffset = Offset.Zero
                                    },
                                    onDragCancel = { dragOffset = Offset.Zero },
                                    onDrag = { change, amount ->
                                        change.consume()
                                        dragOffset += amount
                                    }
                                )
                            }
                        }
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(enabled = !isMatched) {
                            soundEngine.playTap()
                            selectedPromptIndex = idx
                            voiceEngine.speak(pair.promptLabel, pair.isHindi)
                        }
                        .testTag("match_prompt_$idx"),
                    shape = RoundedCornerShape(18.dp),
                    color = when {
                        isMatched -> MeadowGreen.copy(alpha = 0.2f)
                        isSelected -> accentColor
                        else -> Color.White
                    },
                    border = BorderStroke(
                        2.5.dp,
                        when {
                            isMatched -> MeadowGreen
                            isSelected -> InkDark
                            else -> accentColor
                        }
                    ),
                    shadowElevation = if (dragOffset != Offset.Zero) 10.dp else 3.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (isMatched) "✓ ${pair.promptLabel} = ${pair.targetLabel}" else "✋ ${pair.promptLabel}",
                            style = MaterialTheme.typography.titleMedium,
                            color = if (isSelected && !isMatched) Color.White else InkDark,
                            fontWeight = FontWeight.ExtraBold
                        )
                        if (isMatched) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "Matched", tint = MeadowGreen)
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(4.dp))

        // Picture Drop Targets (2x2 grid)
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            shuffledTargets.chunked(2).forEachIndexed { rowIdx, rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    rowItems.forEachIndexed { colIdx, targetPair ->
                        val tIdx = rowIdx * 2 + colIdx
                        val promptIdx = pairs.indexOfFirst { it.promptLabel == targetPair.promptLabel }
                        val isMatched = promptIdx in matchedIndices

                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .onGloballyPositioned { coords ->
                                    targetBounds[tIdx] = coords.boundsInRoot()
                                }
                                .clip(RoundedCornerShape(22.dp))
                                .clickable(enabled = !isMatched) {
                                    val sel = selectedPromptIndex
                                    if (sel != null) {
                                        if (pairs[sel].promptLabel == targetPair.promptLabel) {
                                            soundEngine.playMatch()
                                            voiceEngine.speak(targetPair.targetLabel, targetPair.isHindi)
                                            matchedIndices = matchedIndices + sel
                                            selectedPromptIndex = null
                                            onMascotSay(MascotMood.SOLVED, "Great job! ${targetPair.targetLabel}!")
                                        } else {
                                            soundEngine.playWrong()
                                            onMascotSay(MascotMood.WRONG, "Try matching another picture!")
                                        }
                                    } else {
                                        voiceEngine.speak(targetPair.targetLabel, targetPair.isHindi)
                                    }
                                }
                                .testTag("match_target_$tIdx"),
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isMatched) Color(0xFFE8F5E9) else Color.White
                            ),
                            border = BorderStroke(
                                2.5.dp,
                                if (isMatched) MeadowGreen else SkyPrimary.copy(alpha = 0.5f)
                            )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                CartoonLearningArtwork(
                                    artKey = targetPair.targetArtKey,
                                    accentColor = if (isMatched) MeadowGreen else accentColor,
                                    size = 78.dp,
                                    description = targetPair.targetLabel
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = targetPair.targetLabel,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = InkDark,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }

        if (matchedIndices.size == pairs.size) {
            PlayfulButton(
                text = "Next: Missing Letter Challenge →",
                containerColor = MeadowGreen,
                shadowColor = MeadowGreenDark,
                modifier = Modifier.fillMaxWidth(),
                testTag = "match_next_stage_button",
                onClick = onStageComplete
            )
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun SpellingStage(
    items: List<com.example.model.SpellingChallengeItem>,
    accentColor: Color,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onMascotSay: (MascotMood, String) -> Unit,
    onStageComplete: () -> Unit
) {
    var index by remember(items) { mutableIntStateOf(0) }
    var solvedCurrent by remember(items, index) { mutableStateOf(false) }
    val item = items[index.coerceIn(0, items.lastIndex)]

    LaunchedEffect(index, items) {
        voiceEngine.speak(item.spokenWord, item.isHindi)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            border = BorderStroke(3.dp, accentColor)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Fill in the Missing Letter (${index + 1}/${items.size})",
                    style = MaterialTheme.typography.titleSmall,
                    color = InkMuted,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(12.dp))
                CartoonLearningArtwork(
                    artKey = item.artKey,
                    accentColor = accentColor,
                    size = 132.dp,
                    description = item.word
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = if (solvedCurrent) item.word else item.displayWithBlank,
                    style = MaterialTheme.typography.headlineLarge,
                    letterSpacing = 4.sp,
                    color = if (solvedCurrent) MeadowGreen else InkDark,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(Modifier.height(10.dp))
                PlayfulButton(
                    text = "Hear Word",
                    icon = Icons.AutoMirrored.Filled.VolumeUp,
                    containerColor = SkyPrimary,
                    shadowColor = SkyPrimaryDark,
                    onClick = { voiceEngine.speak(item.spokenWord, item.isHindi) }
                )
            }
        }

        // Letter Choice Tiles
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item.letterChoices.forEachIndexed { idx, letter ->
                PlayfulButton(
                    text = letter,
                    containerColor = if (solvedCurrent && letter == item.missingLetter) MeadowGreen else TangerineOrange,
                    shadowColor = if (solvedCurrent && letter == item.missingLetter) MeadowGreenDark else TangerineDark,
                    modifier = Modifier.weight(1f),
                    testTag = "spelling_choice_$idx",
                    onClick = {
                        if (letter == item.missingLetter) {
                            solvedCurrent = true
                            soundEngine.playCorrect()
                            voiceEngine.speak(item.spokenWord, item.isHindi)
                            onMascotSay(MascotMood.SOLVED, "Spot on! ${item.word}!")
                        } else {
                            soundEngine.playWrong()
                            voiceEngine.speakHindi("कोई बात नहीं! फिर से कोशिश करो!")
                            onMascotSay(MascotMood.WRONG, "Good try! Listen to the word and try another letter!")
                        }
                    }
                )
            }
        }

        if (solvedCurrent) {
            PlayfulButton(
                text = if (index < items.lastIndex) "Next Word →" else "Start Fun Quiz →",
                containerColor = MeadowGreen,
                shadowColor = MeadowGreenDark,
                modifier = Modifier.fillMaxWidth(),
                testTag = "spelling_next_button",
                onClick = {
                    if (index < items.lastIndex) {
                        index++
                    } else {
                        onStageComplete()
                    }
                }
            )
        }
    }
}

@Composable
private fun QuizStage(
    lesson: LearningLesson,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onMascotSay: (MascotMood, String) -> Unit,
    onQuizFinished: (correct: Int, total: Int) -> Unit
) {
    val questions = lesson.quizItems
    var qIndex by remember(lesson.id) { mutableIntStateOf(0) }
    var correctFirstTry by remember(lesson.id) { mutableIntStateOf(0) }
    var wrongTriedOnCurrent by remember(lesson.id, qIndex) { mutableStateOf(false) }
    var answeredCorrectly by remember(lesson.id, qIndex) { mutableStateOf(false) }
    var showHint by remember(lesson.id, qIndex) { mutableStateOf(false) }

    val q = questions[qIndex.coerceIn(0, questions.lastIndex)]

    LaunchedEffect(qIndex, lesson.id) {
        voiceEngine.speak(q.spokenPrompt, q.isHindi)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        LinearProgressIndicator(
            progress = { (qIndex + 1).toFloat() / questions.size.coerceAtLeast(1) },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp)),
            color = MeadowGreen,
            trackColor = Color.White
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            border = BorderStroke(3.dp, lesson.accentColor)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Quiz Question ${qIndex + 1} of ${questions.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = lesson.accentColor,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                if (q.artKey != null) {
                    CartoonLearningArtwork(
                        artKey = q.artKey,
                        accentColor = lesson.accentColor,
                        size = 112.dp,
                        description = q.prompt
                    )
                    Spacer(Modifier.height(8.dp))
                }
                Text(
                    text = q.prompt,
                    style = MaterialTheme.typography.titleLarge,
                    color = InkDark,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PlayfulButton(
                        text = "Listen",
                        icon = Icons.AutoMirrored.Filled.VolumeUp,
                        containerColor = SkyPrimary,
                        shadowColor = SkyPrimaryDark,
                        onClick = { voiceEngine.speak(q.spokenPrompt, q.isHindi) }
                    )
                    PlayfulButton(
                        text = "Hint",
                        icon = Icons.Default.Lightbulb,
                        containerColor = SunshineGold,
                        shadowColor = TangerineDark,
                        onClick = {
                            soundEngine.playHint()
                            showHint = true
                            onMascotSay(MascotMood.PLAYING, "Hint: ${q.hintText}")
                        }
                    )
                }
                if (showHint) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "💡 ${q.hintText}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TangerineDark,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // 2x2 Option Grid (with optional picture illustrations!)
        q.options.chunked(2).forEachIndexed { rIdx, rowOpts ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rowOpts.forEachIndexed { cIdx, opt ->
                    val optIdx = rIdx * 2 + cIdx
                    val isRight = optIdx == q.correctIndex
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(20.dp))
                            .clickable(enabled = !answeredCorrectly) {
                                if (isRight) {
                                    answeredCorrectly = true
                                    if (!wrongTriedOnCurrent) correctFirstTry++
                                    soundEngine.playCorrect()
                                    voiceEngine.speakHindi("शाबाश! बिल्कुल सही जवाब!")
                                    onMascotSay(MascotMood.SOLVED, "Bravo! You got it right! ⭐")
                                } else {
                                    wrongTriedOnCurrent = true
                                    soundEngine.playWrong()
                                    voiceEngine.speakHindi("कोई बात नहीं! फिर से कोशिश करो!")
                                    onMascotSay(MascotMood.WRONG, "Almost! You can try again — no worries! 💛")
                                }
                            }
                            .testTag("quiz_option_$optIdx"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (answeredCorrectly && isRight) Color(0xFFC8E6C9) else Color.White
                        ),
                        border = BorderStroke(
                            2.5.dp,
                            if (answeredCorrectly && isRight) MeadowGreen else SkyPrimary.copy(alpha = 0.5f)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            if (opt.artKey != null) {
                                CartoonLearningArtwork(
                                    artKey = opt.artKey,
                                    accentColor = lesson.accentColor,
                                    size = 64.dp,
                                    description = opt.label
                                )
                                Spacer(Modifier.height(6.dp))
                            }
                            Text(
                                text = opt.label,
                                style = MaterialTheme.typography.titleMedium,
                                color = InkDark,
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }

        if (answeredCorrectly) {
            PlayfulButton(
                text = if (qIndex < questions.lastIndex) "Next Question →" else "Finish & Claim Rewards! 🏆",
                containerColor = MeadowGreen,
                shadowColor = MeadowGreenDark,
                modifier = Modifier.fillMaxWidth(),
                testTag = "quiz_next_button",
                onClick = {
                    if (qIndex < questions.lastIndex) {
                        qIndex++
                    } else {
                        onQuizFinished(correctFirstTry, questions.size)
                    }
                }
            )
        }
        Spacer(Modifier.height(14.dp))
    }
}

@Composable
private fun LessonVictoryOverlay(
    result: LessonCompletionResult,
    nextLessonId: String?,
    onNextLesson: (String) -> Unit,
    onViewCertificates: () -> Unit,
    onBackToDashboard: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xAA101B33)),
        contentAlignment = Alignment.Center
    ) {
        ConfettiCelebration(modifier = Modifier.fillMaxSize())
        Card(
            modifier = Modifier
                .padding(22.dp)
                .widthIn(max = 460.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            border = BorderStroke(4.dp, SunshineGold)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🎉 Lesson Complete! 🎉",
                    style = MaterialTheme.typography.headlineSmall,
                    color = InkDark,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = result.lessonTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = SkyPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (i in 1..3) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Star",
                            tint = if (i <= result.starsEarned) SunshineGold else Color(0xFFE0E0E0),
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = SunshineYellow.copy(alpha = 0.25f)
                ) {
                    Text(
                        text = "Quiz Score: ${result.quizScorePercent}%  •  +${result.coinsEarned} Coins 🪙",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.titleSmall,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                if (result.isDailyLearningBonus) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "🌟 Daily Learning Challenge Bonus (+30 Coins)!",
                        style = MaterialTheme.typography.labelLarge,
                        color = BerryPink,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                if (result.nextUnlockedLessonTitle != null) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "🔓 Unlocked: ${result.nextUnlockedLessonTitle}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MeadowGreenDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Spacer(Modifier.height(18.dp))
                if (nextLessonId != null) {
                    PlayfulButton(
                        text = "Next Lesson →",
                        containerColor = MeadowGreen,
                        shadowColor = MeadowGreenDark,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "lesson_victory_next",
                        onClick = { onNextLesson(nextLessonId) }
                    )
                    Spacer(Modifier.height(10.dp))
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    PlayfulButton(
                        text = "Certificates 🏆",
                        containerColor = SunshineGold,
                        shadowColor = TangerineDark,
                        modifier = Modifier.weight(1f),
                        onClick = onViewCertificates
                    )
                    PlayfulButton(
                        text = "Dashboard",
                        containerColor = SkyPrimary,
                        shadowColor = SkyPrimaryDark,
                        modifier = Modifier.weight(1f),
                        onClick = onBackToDashboard
                    )
                }
            }
        }
    }
}
