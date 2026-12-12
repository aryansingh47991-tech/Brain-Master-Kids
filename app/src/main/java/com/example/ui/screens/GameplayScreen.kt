package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.unit.dp
import com.example.audio.SoundEngine
import com.example.data.LevelCatalog
import com.example.model.GameMode
import com.example.model.MascotMood
import com.example.model.PlayerProgress
import com.example.model.VictoryResult
import com.example.ui.components.GameWorldBackdrop
import com.example.ui.components.GameplayTopHud
import com.example.ui.components.MascotReactionBanner
import com.example.ui.components.PauseDialogOverlay
import com.example.ui.components.VictoryOverlay
import com.example.ui.games.FindDifferenceGame
import com.example.ui.games.LogicChallengeGame
import com.example.ui.games.MemoryMatchGame
import com.example.ui.games.NumberPuzzleGame
import com.example.audio.VoiceEngine
import com.example.ui.games.PicturePuzzleGame
import com.example.ui.games.ShapePuzzleGame
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun GameplayScreen(
    levelId: Int,
    isDailyChallenge: Boolean,
    dailyStageIndex: Int,
    progress: PlayerProgress,
    victoryResult: VictoryResult?,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onToggleSound: () -> Unit,
    onToggleMusic: () -> Unit,
    onSpendHintCoins: (Int) -> Boolean,
    onCompleteLevel: (mistakes: Int, hintsUsed: Int) -> Unit,
    onNextAction: () -> Unit,
    onClearVictory: () -> Unit,
    onQuitHome: () -> Unit
) {
    val level = remember(levelId) { LevelCatalog.getLevel(levelId) }
    var restartKey by remember(levelId, dailyStageIndex) { mutableIntStateOf(0) }
    var hintTrigger by remember(levelId, dailyStageIndex, restartKey) { mutableIntStateOf(0) }
    var freeHintsLeft by remember(levelId, dailyStageIndex, restartKey) { mutableIntStateOf(1) }
    var mistakes by remember(levelId, dailyStageIndex, restartKey) { mutableIntStateOf(0) }
    var hintsUsed by remember(levelId, dailyStageIndex, restartKey) { mutableIntStateOf(0) }
    var isPaused by remember(levelId, dailyStageIndex) { mutableStateOf(false) }
    var keyboardChoiceEvent by remember(levelId, dailyStageIndex, restartKey) { mutableStateOf<Pair<Int, Int>?>(null) }
    var keyboardEventSeq by remember { mutableIntStateOf(0) }

    // Live Mascot Reaction State
    var mascotMood by remember(levelId, dailyStageIndex, restartKey) { mutableStateOf(MascotMood.PLAYING) }
    var mascotMessage by remember(levelId, dailyStageIndex, restartKey) {
        mutableStateOf("Welcome to ${level.mode.worldName}! ${level.subtitle}")
    }
    var reactionCounter by remember(levelId, dailyStageIndex, restartKey) { mutableIntStateOf(0) }

    val focusRequester = remember { FocusRequester() }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(levelId, dailyStageIndex, restartKey, isPaused, victoryResult) {
        runCatching { focusRequester.requestFocus() }
    }

    // Gently return mascot from WRONG encouragement back to happy PLAYING after 1.8s
    LaunchedEffect(reactionCounter) {
        if (mascotMood == MascotMood.WRONG) {
            delay(1800)
            if (victoryResult == null) {
                mascotMood = MascotMood.PLAYING
                mascotMessage = "Take your time — you've got this! ✨"
            }
        }
    }

    BackHandler {
        if (victoryResult != null) {
            onQuitHome()
        } else {
            isPaused = !isPaused
        }
    }

    fun triggerRestart() {
        soundEngine.playTap()
        isPaused = false
        onClearVictory()
        restartKey++
    }

    fun handleMistake() {
        mistakes++
        mascotMood = MascotMood.WRONG
        mascotMessage = listOf(
            "Oops! Almost there — try again! 💛",
            "Good try! Let's look closely! 🔍",
            "No worries! You can solve this! 🌟"
        )[mistakes % 3]
        voiceEngine.speakHindi(
            listOf(
                "कोई बात नहीं! फिर से कोशिश करो!",
                "बहुत अच्छी कोशिश! ध्यान से देखो!",
                "तुम यह कर सकते हो! फिर से प्रयास करो!"
            )[mistakes % 3]
        )
        reactionCounter++
    }

    fun handleSolved() {
        mascotMood = MascotMood.SOLVED
        mascotMessage = "Woohoo! Amazing brain power! 🎉"
        onCompleteLevel(mistakes, hintsUsed)
    }

    fun handleHintClick() {
        if (victoryResult != null || isPaused) return
        if (freeHintsLeft > 0) {
            freeHintsLeft--
            hintsUsed++
            hintTrigger++
            mascotMood = MascotMood.PLAYING
            mascotMessage = "Here's a magic sparkle hint! 💡"
            voiceEngine.speakHindi("यह रहा आपका जादुई हिंट!")
        } else if (onSpendHintCoins(5)) {
            hintsUsed++
            hintTrigger++
            mascotMood = MascotMood.PLAYING
            mascotMessage = "Magic clue unlocked! You got this! ✨"
            voiceEngine.speakHindi("जादुई हिंट खुल गया! शाबाश!")
        } else {
            soundEngine.playWrong()
            voiceEngine.speakHindi("अतिरिक्त हिंट के लिए पाँच कॉइन्स चाहिए!")
            scope.launch {
                snackbarHostState.showSnackbar("Need 5 coins for an extra hint! Win puzzles to earn coins!")
            }
        }
    }

    GameWorldBackdrop(mode = level.mode) {
        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .focusRequester(focusRequester)
                    .focusable()
                    .onPreviewKeyEvent { event ->
                        if (event.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
                        when (event.key) {
                            Key.H -> {
                                handleHintClick()
                                true
                            }
                            Key.R -> {
                                triggerRestart()
                                true
                            }
                            Key.M -> {
                                onToggleSound()
                                true
                            }
                            Key.P, Key.Escape -> {
                                if (victoryResult == null) {
                                    soundEngine.playTap()
                                    isPaused = !isPaused
                                    true
                                } else false
                            }
                            Key.Enter, Key.Spacebar -> {
                                if (victoryResult != null) {
                                    onNextAction()
                                    true
                                } else if (isPaused) {
                                    soundEngine.playTap()
                                    isPaused = false
                                    true
                                } else false
                            }
                            Key.One, Key.NumPad1 -> {
                                if (!isPaused && victoryResult == null) {
                                    keyboardEventSeq++
                                    keyboardChoiceEvent = 0 to keyboardEventSeq
                                    true
                                } else false
                            }
                            Key.Two, Key.NumPad2 -> {
                                if (!isPaused && victoryResult == null) {
                                    keyboardEventSeq++
                                    keyboardChoiceEvent = 1 to keyboardEventSeq
                                    true
                                } else false
                            }
                            Key.Three, Key.NumPad3 -> {
                                if (!isPaused && victoryResult == null) {
                                    keyboardEventSeq++
                                    keyboardChoiceEvent = 2 to keyboardEventSeq
                                    true
                                } else false
                            }
                            Key.Four, Key.NumPad4 -> {
                                if (!isPaused && victoryResult == null) {
                                    keyboardEventSeq++
                                    keyboardChoiceEvent = 3 to keyboardEventSeq
                                    true
                                } else false
                            }
                            else -> false
                        }
                    }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding()
                        .navigationBarsPadding(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val headerTitle = if (isDailyChallenge) {
                        "Daily ${dailyStageIndex + 1}/3 • ${level.title}"
                    } else {
                        "Level ${level.id}: ${level.title}"
                    }
                    val headerSubtitle = "${level.mode.worldName} • ${progress.difficulty.label}"

                    GameplayTopHud(
                        title = headerTitle,
                        subtitle = headerSubtitle,
                        accentColor = level.mode.darkColor,
                        coins = progress.coins,
                        freeHintsLeft = freeHintsLeft,
                        soundEnabled = progress.soundEnabled,
                        musicEnabled = progress.musicEnabled,
                        onHintClick = ::handleHintClick,
                        onSoundToggle = onToggleSound,
                        onMusicToggle = onToggleMusic,
                        onRestartClick = ::triggerRestart,
                        onPauseClick = {
                            soundEngine.playTap()
                            isPaused = true
                        }
                    )

                    // Live Reactive Mascot Companion Banner
                    MascotReactionBanner(
                        character = progress.selectedMascot,
                        accessory = progress.equippedAccessory,
                        mood = mascotMood,
                        message = mascotMessage,
                        modifier = Modifier
                            .widthIn(max = 580.dp)
                            .padding(horizontal = 14.dp, vertical = 2.dp)
                    )

                    Box(modifier = Modifier.weight(1f)) {
                        when (level.mode) {
                            GameMode.NUMBER_PUZZLE -> NumberPuzzleGame(
                                levelId = level.id,
                                variantIndex = level.variantIndex,
                                difficulty = progress.difficulty,
                                restartKey = restartKey,
                                hintTrigger = hintTrigger,
                                keyboardChoiceEvent = keyboardChoiceEvent,
                                soundEngine = soundEngine,
                                onMistake = ::handleMistake,
                                onComplete = ::handleSolved
                            )
                            GameMode.MEMORY_MATCH -> MemoryMatchGame(
                                levelId = level.id,
                                variantIndex = level.variantIndex,
                                difficulty = progress.difficulty,
                                restartKey = restartKey,
                                hintTrigger = hintTrigger,
                                soundEngine = soundEngine,
                                onMistake = ::handleMistake,
                                onComplete = ::handleSolved
                            )
                            GameMode.SHAPE_PUZZLE -> ShapePuzzleGame(
                                levelId = level.id,
                                variantIndex = level.variantIndex,
                                difficulty = progress.difficulty,
                                restartKey = restartKey,
                                hintTrigger = hintTrigger,
                                soundEngine = soundEngine,
                                onMistake = ::handleMistake,
                                onComplete = ::handleSolved
                            )
                            GameMode.FIND_DIFFERENCE -> FindDifferenceGame(
                                levelId = level.id,
                                variantIndex = level.variantIndex,
                                difficulty = progress.difficulty,
                                restartKey = restartKey,
                                hintTrigger = hintTrigger,
                                soundEngine = soundEngine,
                                onMistake = ::handleMistake,
                                onComplete = ::handleSolved
                            )
                            GameMode.PICTURE_PUZZLE -> PicturePuzzleGame(
                                levelId = level.id,
                                variantIndex = level.variantIndex,
                                difficulty = progress.difficulty,
                                restartKey = restartKey,
                                hintTrigger = hintTrigger,
                                soundEngine = soundEngine,
                                onMistake = ::handleMistake,
                                onComplete = ::handleSolved
                            )
                            GameMode.LOGIC_CHALLENGE -> LogicChallengeGame(
                                levelId = level.id,
                                variantIndex = level.variantIndex,
                                difficulty = progress.difficulty,
                                restartKey = restartKey,
                                hintTrigger = hintTrigger,
                                keyboardChoiceEvent = keyboardChoiceEvent,
                                soundEngine = soundEngine,
                                onMistake = ::handleMistake,
                                onComplete = ::handleSolved
                            )
                        }
                    }
                }

                if (isPaused && victoryResult == null) {
                    PauseDialogOverlay(
                        soundEnabled = progress.soundEnabled,
                        musicEnabled = progress.musicEnabled,
                        onResume = {
                            soundEngine.playTap()
                            isPaused = false
                        },
                        onRestart = ::triggerRestart,
                        onToggleSound = onToggleSound,
                        onToggleMusic = onToggleMusic,
                        onQuitHome = onQuitHome
                    )
                }

                if (victoryResult != null) {
                    VictoryOverlay(
                        result = victoryResult,
                        selectedMascot = progress.selectedMascot,
                        equippedAccessory = progress.equippedAccessory,
                        onNextAction = onNextAction,
                        onReplay = ::triggerRestart,
                        onBackToMap = onQuitHome
                    )
                }
            }
        }
    }
}
