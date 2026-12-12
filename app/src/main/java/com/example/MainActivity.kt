package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.Screen
import com.example.ui.screens.AdventureWorldsScreen
import com.example.ui.screens.AgeGroupDashboardScreen
import com.example.ui.screens.AvatarStudioScreen
import com.example.ui.screens.CertificatesScreen
import com.example.ui.screens.CodingWorldScreen
import com.example.ui.screens.DailyMissionsScreen
import com.example.ui.screens.DrawingStudioScreen
import com.example.ui.screens.ExtraBrainGameScreen
import com.example.ui.screens.GameplayScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearningHomeScreen
import com.example.ui.screens.LessonActivityScreen
import com.example.ui.screens.LevelMapScreen
import com.example.ui.screens.LifeSkillsScreen
import com.example.ui.screens.LittleChefScreen
import com.example.ui.screens.ModeSelectScreen
import com.example.ui.screens.MusicStudioScreen
import com.example.ui.screens.ParentDashboardScreen
import com.example.ui.screens.ProgressRewardsScreen
import com.example.ui.screens.ScienceLabScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SmartMoneyScreen
import com.example.ui.screens.SmartRevisionScreen
import com.example.ui.screens.StoryWorldScreen
import com.example.ui.screens.WorldExplorerScreen
import com.example.ui.theme.BrainMasterKidsTheme
import com.example.viewmodel.BrainMasterViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BrainMasterKidsTheme {
                BrainMasterKidsApp()
            }
        }
    }
}

@Composable
fun BrainMasterKidsApp(
    viewModel: BrainMasterViewModel = viewModel()
) {
    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val victoryResult by viewModel.victoryResult.collectAsStateWithLifecycle()
    val lessonCompletionResult by viewModel.lessonCompletionResult.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> viewModel.onAppForegroundChanged(true)
                Lifecycle.Event.ON_PAUSE -> viewModel.onAppForegroundChanged(false)
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    when (val screen = currentScreen) {
        is Screen.Home -> HomeScreen(
            progress = progress,
            isDailyCompletedToday = viewModel.isDailyCompletedToday(),
            onPlayClick = { viewModel.startPlayNextLevel() },
            onQuickPlayWorld = { levelId -> viewModel.navigateTo(Screen.Gameplay(levelId = levelId)) },
            onBrowseWorldLevels = { mode -> viewModel.navigateTo(Screen.LevelMap(mode)) },
            onLevelMapClick = { viewModel.navigateTo(Screen.LevelMap(null)) },
            onDailyChallengeClick = { viewModel.startDailyChallenge() },
            onProgressClick = { viewModel.navigateTo(Screen.ProgressRewards) },
            onSettingsClick = { viewModel.navigateTo(Screen.Settings) },
            onOpenScreen = { target -> viewModel.navigateTo(target) },
            onToggleSound = { viewModel.toggleSound() },
            onToggleMusic = { viewModel.toggleMusic() },
            onSelectMascot = { viewModel.selectMascot(it) },
            onSelectDifficulty = { viewModel.setDifficulty(it) }
        )

        is Screen.ModeSelect -> ModeSelectScreen(
            progress = progress,
            onSelectDifficulty = { viewModel.setDifficulty(it) },
            onModeChosen = { mode -> viewModel.navigateTo(Screen.LevelMap(mode)) },
            onQuickPlayMode = { levelId -> viewModel.navigateTo(Screen.Gameplay(levelId = levelId)) },
            onOpenExtraGame = { extra -> viewModel.navigateTo(Screen.ExtraBrainGame(extra)) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.LevelMap -> LevelMapScreen(
            initialFilter = screen.filterMode,
            progress = progress,
            onSelectLevel = { levelId -> viewModel.navigateTo(Screen.Gameplay(levelId = levelId)) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.Gameplay -> GameplayScreen(
            levelId = screen.levelId,
            isDailyChallenge = screen.isDailyChallenge,
            dailyStageIndex = screen.dailyStageIndex,
            progress = progress,
            victoryResult = victoryResult,
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onToggleSound = { viewModel.toggleSound() },
            onToggleMusic = { viewModel.toggleMusic() },
            onSpendHintCoins = { cost -> viewModel.spendHintCoins(cost) },
            onCompleteLevel = { mistakes, hintsUsed ->
                viewModel.onLevelCompleted(
                    levelId = screen.levelId,
                    mistakes = mistakes,
                    hintsUsed = hintsUsed,
                    isDailyChallenge = screen.isDailyChallenge,
                    dailyStageIndex = screen.dailyStageIndex
                )
            },
            onNextAction = {
                val res = victoryResult
                if (res != null) {
                    when {
                        res.isDailyChallenge && !res.isDailyComplete -> {
                            viewModel.launchNextDailyStage(res.dailyStageIndex)
                        }
                        res.isDailyComplete -> viewModel.goHome()
                        res.nextLevelId != null -> viewModel.launchNextLevel(res.nextLevelId)
                        else -> viewModel.goHome()
                    }
                } else {
                    viewModel.goHome()
                }
            },
            onClearVictory = { viewModel.clearVictoryResult() },
            onQuitHome = { viewModel.goHome() }
        )

        is Screen.ProgressRewards -> ProgressRewardsScreen(
            progress = progress,
            onSelectMascot = { viewModel.selectMascot(it) },
            onBuyOrEquipAccessory = { acc -> viewModel.buyOrEquipAccessory(acc) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.Settings -> SettingsScreen(
            progress = progress,
            onToggleSound = { viewModel.toggleSound() },
            onToggleMusic = { viewModel.toggleMusic() },
            onToggleVoice = { viewModel.toggleVoice() },
            onOpenParentDashboard = { viewModel.navigateTo(Screen.ParentDashboard) },
            onSelectDifficulty = { viewModel.setDifficulty(it) },
            onResetProgress = { viewModel.resetProgress() },
            onBack = { viewModel.navigateBack() }
        )

        // Learning World & Bilingual Academies
        is Screen.LearningHome -> LearningHomeScreen(
            progress = progress,
            isDailyLearningDone = viewModel.isDailyLearningCompletedToday(),
            onSelectAgeGroup = { age -> viewModel.navigateTo(Screen.AgeGroupDashboard(age)) },
            onStartDailyLearning = { viewModel.startDailyLearningChallenge() },
            onOpenScreen = { target -> viewModel.navigateTo(target) },
            onToggleVoice = { viewModel.toggleVoice() },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.AgeGroupDashboard -> AgeGroupDashboardScreen(
            ageGroup = screen.ageGroup,
            progress = progress,
            onOpenLesson = { id -> viewModel.navigateTo(Screen.LessonActivity(id)) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.LessonActivity -> LessonActivityScreen(
            lessonId = screen.lessonId,
            progress = progress,
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            completionResult = lessonCompletionResult,
            onToggleVoice = { viewModel.toggleVoice() },
            onRecordSeconds = { sec -> viewModel.recordLearningSeconds(sec) },
            onLessonFinished = { id, correct, total -> viewModel.onLessonCompleted(id, correct, total) },
            onNextLesson = { nextId -> viewModel.launchNextLesson(nextId) },
            onOpenCertificates = {
                viewModel.clearLessonCompletion()
                viewModel.navigateTo(Screen.Certificates)
            },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.Certificates -> CertificatesScreen(
            progress = progress,
            onBack = { viewModel.navigateBack() }
        )

        is Screen.ParentDashboard -> ParentDashboardScreen(
            progress = progress,
            onToggleSound = { viewModel.toggleSound() },
            onToggleMusic = { viewModel.toggleMusic() },
            onToggleVoice = { viewModel.toggleVoice() },
            onSetLanguageMode = { viewModel.setLanguageMode(it) },
            onSetScreenTimeLimit = { viewModel.setScreenTimeLimit(it) },
            onUpdatePin = { viewModel.updateParentPin(it) },
            onResetProgress = { viewModel.resetProgress() },
            onBack = { viewModel.navigateBack() }
        )

        // Creative & Super App Studios
        is Screen.DrawingStudio -> DrawingStudioScreen(
            drawingsSavedCount = progress.drawingsSavedCount,
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onArtworkSaved = { viewModel.awardActivityReward(coins = 15, xp = 25, incrementDrawings = true) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.MusicStudio -> MusicStudioScreen(
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onChallengeWon = { viewModel.awardActivityReward(coins = 15, xp = 25) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.StoryWorld -> StoryWorldScreen(
            storiesFinishedCount = progress.storiesFinishedCount,
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onStoryFinished = { viewModel.awardActivityReward(coins = 20, xp = 30, incrementStories = true) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.LittleChef -> LittleChefScreen(
            recipesCookedCount = progress.recipesCookedCount,
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onRecipeCompleted = { viewModel.awardActivityReward(coins = 20, xp = 25, incrementRecipes = true) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.CodingWorld -> CodingWorldScreen(
            codingLevelsSolved = progress.codingLevelsSolved,
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onCodingLevelWon = { viewModel.awardActivityReward(coins = 20, xp = 35, incrementCoding = true) },
            onOpenComputerLesson = { viewModel.navigateTo(Screen.LessonActivity("b_computer_basics")) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.SmartMoney -> SmartMoneyScreen(
            piggyBankRupees = progress.piggyBankRupees,
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onSaveToPiggyBank = { amt -> viewModel.addPiggyBankRupees(amt) },
            onChallengeWon = { viewModel.awardActivityReward(coins = 15, xp = 25) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.ScienceLab -> ScienceLabScreen(
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onExperimentReward = { viewModel.awardActivityReward(coins = 10, xp = 15) },
            onOpenLesson = { id -> viewModel.navigateTo(Screen.LessonActivity(id)) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.WorldExplorer -> WorldExplorerScreen(
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onQuizCorrect = { viewModel.awardActivityReward(coins = 15, xp = 25) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.LifeSkills -> LifeSkillsScreen(
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onSkillMastered = { viewModel.awardActivityReward(coins = 20, xp = 30) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.AdventureWorlds -> AdventureWorldsScreen(
            progress = progress,
            onEnterWorld = { target -> viewModel.navigateTo(target) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.AvatarStudio -> AvatarStudioScreen(
            progress = progress,
            onSelectMascot = { viewModel.selectMascot(it) },
            onBuyOrEquipAccessory = { viewModel.buyOrEquipAccessory(it) },
            onUpdateStyle = { outfit, bg -> viewModel.updateAvatarStyle(outfit, bg) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.DailyMissions -> DailyMissionsScreen(
            progress = progress,
            onClaimMission = { key, c, xp -> viewModel.claimDailyMission(key, c, xp) },
            onOpenScreen = { target -> viewModel.navigateTo(target) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.SmartRevision -> SmartRevisionScreen(
            progress = progress,
            onOpenLesson = { id -> viewModel.navigateTo(Screen.LessonActivity(id)) },
            onBack = { viewModel.navigateBack() }
        )

        is Screen.ExtraBrainGame -> ExtraBrainGameScreen(
            mode = screen.mode,
            soundEngine = viewModel.soundEngine,
            voiceEngine = viewModel.voiceEngine,
            onWinPuzzle = { viewModel.awardActivityReward(coins = 15, xp = 25, incrementPuzzles = true) },
            onBack = { viewModel.navigateBack() }
        )
    }
}
