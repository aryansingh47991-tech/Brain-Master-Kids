package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.HindiVoiceHelper
import com.example.audio.SoundEngine
import com.example.audio.VoiceEngine
import com.example.data.LearningCatalog
import com.example.data.LevelCatalog
import com.example.data.ProgressRepository
import com.example.model.AppLanguageMode
import com.example.model.Difficulty
import com.example.model.LessonCompletionResult
import com.example.model.MascotAccessory
import com.example.model.MascotCharacter
import com.example.model.PlayerProgress
import com.example.model.Screen
import com.example.model.VictoryResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BrainMasterViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProgressRepository(application.applicationContext)
    val soundEngine = SoundEngine()
    val voiceEngine = VoiceEngine(application.applicationContext)

    private val _progress = MutableStateFlow(PlayerProgress())
    val progress: StateFlow<PlayerProgress> = _progress.asStateFlow()

    private val _backStack = MutableStateFlow<List<Screen>>(listOf(Screen.Home))
    val currentScreen: StateFlow<Screen> = MutableStateFlow<Screen>(Screen.Home).also { flow ->
        viewModelScope.launch {
            _backStack.collect { stack ->
                flow.value = stack.lastOrNull() ?: Screen.Home
            }
        }
    }

    private val _victoryResult = MutableStateFlow<VictoryResult?>(null)
    val victoryResult: StateFlow<VictoryResult?> = _victoryResult.asStateFlow()

    private val _lessonCompletionResult = MutableStateFlow<LessonCompletionResult?>(null)
    val lessonCompletionResult: StateFlow<LessonCompletionResult?> = _lessonCompletionResult.asStateFlow()

    private val _dailyLevels = MutableStateFlow(LevelCatalog.getDailyChallengeLevels())
    val dailyLevels: StateFlow<List<com.example.model.LevelConfig>> = _dailyLevels.asStateFlow()

    init {
        viewModelScope.launch {
            repository.progressFlow.collect { loaded ->
                _progress.value = loaded
                soundEngine.isEnabled = loaded.soundEnabled
                soundEngine.updateMusicEnabled(loaded.musicEnabled)
                voiceEngine.isEnabled = loaded.voiceEnabled
                voiceEngine.forceHindi = loaded.languageMode != AppLanguageMode.ENGLISH
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        soundEngine.setAppForeground(false)
        voiceEngine.shutdown()
    }

    fun onAppForegroundChanged(inForeground: Boolean) {
        soundEngine.setAppForeground(inForeground)
        if (!inForeground) voiceEngine.stop()
    }

    fun navigateTo(screen: Screen) {
        soundEngine.playTap()
        voiceEngine.stop()
        _victoryResult.value = null
        _lessonCompletionResult.value = null
        _backStack.update { it + screen }
    }

    fun navigateBack() {
        soundEngine.playTap()
        voiceEngine.stop()
        _victoryResult.value = null
        _lessonCompletionResult.value = null
        _backStack.update { stack ->
            if (stack.size > 1) stack.dropLast(1) else stack
        }
    }

    fun goHome() {
        soundEngine.playTap()
        voiceEngine.stop()
        _victoryResult.value = null
        _lessonCompletionResult.value = null
        _backStack.value = listOf(Screen.Home)
    }

    fun startPlayNextLevel() {
        val nextId = _progress.value.nextPlayableLevel
        navigateTo(Screen.Gameplay(levelId = nextId))
    }

    fun startDailyChallenge() {
        val today = LevelCatalog.todayDateKey()
        val stages = LevelCatalog.getDailyChallengeLevels(today)
        _dailyLevels.value = stages
        val first = stages.first()
        navigateTo(
            Screen.Gameplay(
                levelId = first.id,
                isDailyChallenge = true,
                dailyStageIndex = 0
            )
        )
    }

    fun startDailyLearningChallenge() {
        val dailyLesson = LearningCatalog.getDailyLearningLesson()
        updateProgress { prev ->
            prev.copy(unlockedLessonIds = prev.unlockedLessonIds + dailyLesson.id)
        }
        navigateTo(Screen.LessonActivity(dailyLesson.id))
    }

    fun isDailyLearningCompletedToday(): Boolean {
        return _progress.value.lastDailyLearningDate == LevelCatalog.todayDateKey()
    }

    fun launchNextLesson(nextLessonId: String) {
        voiceEngine.stop()
        _lessonCompletionResult.value = null
        _backStack.update { stack ->
            stack.dropLast(1) + Screen.LessonActivity(lessonId = nextLessonId)
        }
    }

    fun clearLessonCompletion() {
        _lessonCompletionResult.value = null
    }

    fun recordLearningSeconds(deltaSeconds: Long) {
        if (deltaSeconds <= 0L) return
        updateProgress { prev ->
            prev.copy(learningSecondsTotal = prev.learningSecondsTotal + deltaSeconds)
        }
    }

    fun onLessonCompleted(
        lessonId: String,
        correctAnswers: Int,
        totalQuestions: Int
    ) {
        soundEngine.playVictory()
        voiceEngine.speakHindi("शाबाश! बहुत बढ़िया! आपने पाठ पूरा कर लिया!")
        val lesson = LearningCatalog.getLesson(lessonId)
        val safeTotal = totalQuestions.coerceAtLeast(1)
        val safeCorrect = correctAnswers.coerceIn(0, safeTotal)
        val scorePercent = ((safeCorrect * 100f) / safeTotal).toInt().coerceIn(0, 100)
        val stars = when {
            scorePercent >= 90 -> 3
            scorePercent >= 60 -> 2
            else -> 1
        }

        val today = LevelCatalog.todayDateKey()
        val dailyLesson = LearningCatalog.getDailyLearningLesson(today)
        val isDailyBonus = lesson.id == dailyLesson.id && _progress.value.lastDailyLearningDate != today
        val coinsEarned = lesson.rewardCoins + (stars * 5) + if (isDailyBonus) 30 else 0
        val nextLesson = LearningCatalog.getNextLessonInGroup(lessonId)

        var newlyUnlockedTitle: String? = null
        updateProgress { prev ->
            val updatedUnlocked = prev.unlockedLessonIds.toMutableSet()
            if (nextLesson != null && updatedUnlocked.add(nextLesson.id)) {
                newlyUnlockedTitle = nextLesson.title
            }
            val updatedCompleted = prev.completedLessonIds + lessonId
            val updatedScores = prev.lessonScores.toMutableMap()
            updatedScores[lessonId] = maxOf(updatedScores[lessonId] ?: 0, scorePercent)

            val updatedStars = prev.lessonStars.toMutableMap()
            updatedStars[lessonId] = maxOf(updatedStars[lessonId] ?: 0, stars)

            val subjKey = lesson.subject.name
            val updatedSubjCorrect = prev.subjectCorrect.toMutableMap()
            updatedSubjCorrect[subjKey] = (updatedSubjCorrect[subjKey] ?: 0) + safeCorrect
            val updatedSubjAttempts = prev.subjectAttempts.toMutableMap()
            updatedSubjAttempts[subjKey] = (updatedSubjAttempts[subjKey] ?: 0) + safeTotal

            val updatedDailyCounts = prev.dailyLearningCounts.toMutableMap()
            updatedDailyCounts[today] = (updatedDailyCounts[today] ?: 0) + 1

            val updatedMissed = prev.missedLessonIds.toMutableSet()
            if (scorePercent < 80) {
                updatedMissed.add(lessonId)
            } else {
                updatedMissed.remove(lessonId)
            }

            prev.copy(
                coins = prev.coins + coinsEarned,
                xpPoints = prev.xpPoints + 30 + (stars * 10),
                totalScore = prev.totalScore + scorePercent * 2 + coinsEarned,
                completedLessonIds = updatedCompleted,
                unlockedLessonIds = updatedUnlocked,
                lessonScores = updatedScores,
                lessonStars = updatedStars,
                subjectCorrect = updatedSubjCorrect,
                subjectAttempts = updatedSubjAttempts,
                dailyLearningCounts = updatedDailyCounts,
                lastDailyLearningDate = if (isDailyBonus) today else prev.lastDailyLearningDate,
                missedLessonIds = updatedMissed
            )
        }

        _lessonCompletionResult.value = LessonCompletionResult(
            lessonId = lesson.id,
            lessonTitle = lesson.title,
            quizScorePercent = scorePercent,
            starsEarned = stars,
            coinsEarned = coinsEarned,
            nextUnlockedLessonTitle = newlyUnlockedTitle,
            isDailyLearningBonus = isDailyBonus
        )
    }

    fun updateParentPin(newPin: String) {
        if (newPin.length == 4 && newPin.all { it.isDigit() }) {
            soundEngine.playMatch()
            updateProgress { it.copy(parentPin = newPin) }
        }
    }

    fun setLanguageMode(mode: AppLanguageMode) {
        soundEngine.playTap()
        voiceEngine.forceHindi = mode != AppLanguageMode.ENGLISH
        if (voiceEngine.forceHindi) {
            voiceEngine.speakHindi("अब सारी आवाज़ हिंदी में आएगी!")
        } else {
            voiceEngine.speak("English voice mode selected!", isHindi = false)
        }
        updateProgress { it.copy(languageMode = mode) }
    }

    fun setScreenTimeLimit(minutes: Int) {
        soundEngine.playTap()
        updateProgress { it.copy(screenTimeLimitMinutes = minutes.coerceIn(10, 120)) }
    }

    fun awardActivityReward(
        coins: Int = 15,
        xp: Int = 25,
        incrementDrawings: Boolean = false,
        incrementStories: Boolean = false,
        incrementRecipes: Boolean = false,
        incrementCoding: Boolean = false,
        incrementPuzzles: Boolean = false
    ) {
        soundEngine.playCoin()
        val today = LevelCatalog.todayDateKey()
        updateProgress { prev ->
            val updatedDaily = prev.dailyLearningCounts.toMutableMap()
            updatedDaily[today] = (updatedDaily[today] ?: 0) + 1
            prev.copy(
                coins = prev.coins + coins,
                xpPoints = prev.xpPoints + xp,
                totalScore = prev.totalScore + xp * 2,
                drawingsSavedCount = prev.drawingsSavedCount + if (incrementDrawings) 1 else 0,
                storiesFinishedCount = prev.storiesFinishedCount + if (incrementStories) 1 else 0,
                recipesCookedCount = prev.recipesCookedCount + if (incrementRecipes) 1 else 0,
                codingLevelsSolved = prev.codingLevelsSolved + if (incrementCoding) 1 else 0,
                totalPuzzlesSolved = prev.totalPuzzlesSolved + if (incrementPuzzles) 1 else 0,
                dailyLearningCounts = updatedDaily
            )
        }
    }

    fun addPiggyBankRupees(amount: Int) {
        soundEngine.playCoin()
        updateProgress { it.copy(piggyBankRupees = (it.piggyBankRupees + amount).coerceAtLeast(0), xpPoints = it.xpPoints + 10) }
    }

    fun updateAvatarStyle(outfitIdx: Int, bgIdx: Int) {
        soundEngine.playMatch()
        updateProgress { it.copy(avatarOutfitColorIndex = outfitIdx, avatarBgIndex = bgIdx) }
    }

    fun claimDailyMission(missionKey: String, coinReward: Int, xpReward: Int): Boolean {
        if (missionKey in _progress.value.claimedMissionKeys) return false
        soundEngine.playVictory()
        voiceEngine.speakHindi("शाबाश! आज का मिशन पूरा हुआ!")
        updateProgress { prev ->
            prev.copy(
                coins = prev.coins + coinReward,
                xpPoints = prev.xpPoints + xpReward,
                claimedMissionKeys = prev.claimedMissionKeys + missionKey
            )
        }
        return true
    }

    fun launchNextDailyStage(currentStageIndex: Int) {
        val stages = _dailyLevels.value
        val nextIndex = currentStageIndex + 1
        if (nextIndex < stages.size) {
            _victoryResult.value = null
            _backStack.update { stack ->
                stack.dropLast(1) + Screen.Gameplay(
                    levelId = stages[nextIndex].id,
                    isDailyChallenge = true,
                    dailyStageIndex = nextIndex
                )
            }
        } else {
            goHome()
        }
    }

    fun launchNextLevel(nextLevelId: Int) {
        _victoryResult.value = null
        _backStack.update { stack ->
            stack.dropLast(1) + Screen.Gameplay(levelId = nextLevelId)
        }
    }

    fun clearVictoryResult() {
        _victoryResult.value = null
    }

    fun toggleSound() {
        val next = !_progress.value.soundEnabled
        soundEngine.isEnabled = next
        if (next) soundEngine.playTap()
        updateProgress { it.copy(soundEnabled = next) }
    }

    fun toggleMusic() {
        val next = !_progress.value.musicEnabled
        soundEngine.updateMusicEnabled(next)
        if (_progress.value.soundEnabled) soundEngine.playTap()
        updateProgress { it.copy(musicEnabled = next) }
    }

    fun toggleVoice() {
        val next = !_progress.value.voiceEnabled
        voiceEngine.isEnabled = next
        if (_progress.value.soundEnabled) soundEngine.playTap()
        if (next) {
            voiceEngine.speakHindi("हिंदी आवाज़ चालू हो गई है! चलो सीखें!")
        } else {
            voiceEngine.stop()
        }
        updateProgress { it.copy(voiceEnabled = next) }
    }

    fun selectMascot(mascot: MascotCharacter) {
        soundEngine.playMatch()
        voiceEngine.speakHindi(HindiVoiceHelper.mascotGreetingHindi(mascot))
        updateProgress { it.copy(selectedMascot = mascot) }
    }

    fun setDifficulty(difficulty: Difficulty) {
        soundEngine.playTap()
        updateProgress { it.copy(difficulty = difficulty) }
    }

    fun spendHintCoins(cost: Int): Boolean {
        val current = _progress.value
        if (current.coins < cost) return false
        updateProgress { it.copy(coins = (it.coins - cost).coerceAtLeast(0)) }
        return true
    }

    fun buyOrEquipAccessory(accessory: MascotAccessory): Boolean {
        val current = _progress.value
        if (accessory in current.unlockedAccessories) {
            soundEngine.playTap()
            updateProgress { it.copy(equippedAccessory = accessory) }
            return true
        }
        if (current.coins >= accessory.costCoins) {
            soundEngine.playCoin()
            updateProgress {
                it.copy(
                    coins = it.coins - accessory.costCoins,
                    unlockedAccessories = it.unlockedAccessories + accessory,
                    equippedAccessory = accessory
                )
            }
            return true
        }
        soundEngine.playWrong()
        return false
    }

    fun onLevelCompleted(
        levelId: Int,
        mistakes: Int,
        hintsUsed: Int,
        isDailyChallenge: Boolean,
        dailyStageIndex: Int
    ) {
        soundEngine.playVictory()
        voiceEngine.speakHindi("शाबाश! आपने लेवल जीत लिया! बहुत बढ़िया!")
        val config = LevelCatalog.getLevel(levelId)
        val current = _progress.value

        val stars = when {
            mistakes <= 1 && hintsUsed == 0 -> 3
            mistakes <= 3 && hintsUsed <= 1 -> 2
            else -> 1
        }
        val baseCoins = config.baseCoins + current.difficulty.coinBonus
        val starBonus = stars * 5
        val today = LevelCatalog.todayDateKey()
        val isDailyComplete = isDailyChallenge && dailyStageIndex >= 2
        val dailyBonusCoins = if (isDailyComplete && current.lastDailyDate != today) 50 else 0
        val coinsEarned = baseCoins + starBonus + dailyBonusCoins
        val scoreEarned = stars * 100 + coinsEarned * 2

        val nextLevelId = if (!isDailyChallenge && levelId < PlayerProgress.TOTAL_LEVELS) levelId + 1 else null
        var newlyUnlockedId: Int? = null

        updateProgress { prev ->
            val updatedStars = prev.levelStars.toMutableMap()
            val previousBest = updatedStars[levelId] ?: 0
            if (stars > previousBest) {
                updatedStars[levelId] = stars
            }

            val updatedUnlocked = prev.unlockedLevels.toMutableSet()
            if (levelId < PlayerProgress.TOTAL_LEVELS) {
                if (updatedUnlocked.add(levelId + 1)) {
                    newlyUnlockedId = levelId + 1
                }
            }
            val modeLevels = LevelCatalog.getLevelsForMode(config.mode)
            val idxInMode = modeLevels.indexOfFirst { it.id == levelId }
            if (idxInMode in 0 until modeLevels.lastIndex) {
                val nextModeLevel = modeLevels[idxInMode + 1].id
                if (updatedUnlocked.add(nextModeLevel) && newlyUnlockedId == null) {
                    newlyUnlockedId = nextModeLevel
                }
            }

            val newStreak = if (isDailyComplete && prev.lastDailyDate != today) {
                prev.dailyStreak + 1
            } else {
                prev.dailyStreak
            }
            val newDailyDate = if (isDailyComplete) today else prev.lastDailyDate

            prev.copy(
                coins = prev.coins + coinsEarned,
                levelStars = updatedStars,
                unlockedLevels = updatedUnlocked,
                dailyStreak = newStreak,
                lastDailyDate = newDailyDate,
                totalScore = prev.totalScore + scoreEarned,
                totalPuzzlesSolved = prev.totalPuzzlesSolved + 1
            )
        }

        _victoryResult.value = VictoryResult(
            levelId = levelId,
            levelTitle = config.title,
            starsEarned = stars,
            coinsEarned = coinsEarned,
            scoreEarned = scoreEarned,
            newlyUnlockedLevelId = newlyUnlockedId,
            isDailyChallenge = isDailyChallenge,
            dailyStageIndex = dailyStageIndex,
            isDailyComplete = isDailyComplete,
            nextLevelId = nextLevelId
        )
    }

    fun isDailyCompletedToday(): Boolean {
        return _progress.value.lastDailyDate == LevelCatalog.todayDateKey()
    }

    fun resetProgress() {
        soundEngine.playTap()
        viewModelScope.launch {
            repository.resetAll()
        }
    }

    private fun updateProgress(transform: (PlayerProgress) -> PlayerProgress) {
        val updated = transform(_progress.value)
        _progress.value = updated
        viewModelScope.launch {
            repository.saveProgress(updated)
        }
    }
}
