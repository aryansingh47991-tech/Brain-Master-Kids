package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.BerryPale
import com.example.ui.theme.BerryPink
import com.example.ui.theme.BerryPinkDark
import com.example.ui.theme.GrapeDark
import com.example.ui.theme.GrapePale
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenDark
import com.example.ui.theme.MeadowPale
import com.example.ui.theme.SkyLight
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SkyPrimaryDark
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshinePale
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineDark
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.TangerinePale

enum class GameMode(
    val title: String,
    val worldName: String,
    val shortTitle: String,
    val description: String,
    val accentColor: Color,
    val darkColor: Color,
    val paleColor: Color,
    val badgeEmoji: String
) {
    NUMBER_PUZZLE(
        title = "Number Puzzle",
        worldName = "Magical Maths Castle",
        shortTitle = "Maths Castle",
        description = "Order numbers & solve fun math spells",
        accentColor = TangerineOrange,
        darkColor = TangerineDark,
        paleColor = TangerinePale,
        badgeEmoji = "🏰"
    ),
    MEMORY_MATCH(
        title = "Memory Match",
        worldName = "Animal Jungle",
        shortTitle = "Jungle",
        description = "Flip cards to match jungle friends & fruits",
        accentColor = BerryPink,
        darkColor = BerryPinkDark,
        paleColor = BerryPale,
        badgeEmoji = "🌴"
    ),
    SHAPE_PUZZLE(
        title = "Shape Puzzle",
        worldName = "Colorful Shape Kingdom",
        shortTitle = "Shape Kingdom",
        description = "Match circles, squares, triangles & stars",
        accentColor = MeadowGreen,
        darkColor = MeadowGreenDark,
        paleColor = MeadowPale,
        badgeEmoji = "🌈"
    ),
    FIND_DIFFERENCE(
        title = "Find the Difference",
        worldName = "Cartoon Adventure Village",
        shortTitle = "Village",
        description = "Compare two scenes & spot 5 differences",
        accentColor = SkyPrimary,
        darkColor = SkyPrimaryDark,
        paleColor = SkyLight,
        badgeEmoji = "🏡"
    ),
    PICTURE_PUZZLE(
        title = "Picture Puzzle",
        worldName = "Creative Toy Workshop",
        shortTitle = "Toy Workshop",
        description = "Unscramble pieces to build cute scenes",
        accentColor = GrapeViolet,
        darkColor = GrapeDark,
        paleColor = GrapePale,
        badgeEmoji = "🧸"
    ),
    LOGIC_CHALLENGE(
        title = "Logic Challenge",
        worldName = "Magical Brain Galaxy",
        shortTitle = "Brain Galaxy",
        description = "Crack cosmic patterns & clever riddles",
        accentColor = SunshineYellow,
        darkColor = SunshineGold,
        paleColor = SunshinePale,
        badgeEmoji = "🪐"
    )
}

enum class MascotCharacter(
    val displayName: String,
    val species: String,
    val tagline: String,
    val accentColor: Color
) {
    FUZZY("Fuzzy", "Clever Fox", "Ready for a puzzle adventure!", TangerineOrange),
    PANDI("Pandi", "Baby Panda", "Yay! Let's play and learn!", MeadowGreen),
    BOBO("Bobo", "Cute Bunny", "Hop into fun brain games!", BerryPink),
    LEO("Leo", "Baby Lion", "Roar! You are a Brain Master!", SunshineGold)
}

enum class MascotMood(val defaultBubble: String) {
    WELCOMING("Hi friend! Let's play! ✨"),
    PLAYING("You can do it! Tap & think! 💡"),
    SOLVED("Woohoo! Super smart! 🎉"),
    WRONG("Oops! Try again, you got this! 💛"),
    LEVEL_UNLOCKED("New level unlocked! 🌟"),
    REWARD_EARNED("Yay! Shiny new reward! 🪙")
}

enum class Difficulty(
    val label: String,
    val subtitle: String,
    val coinBonus: Int,
    val starColor: Color
) {
    EASY("Easy", "Ages 5–7 • Gentle pace", 10, MeadowGreen),
    MEDIUM("Medium", "Ages 7–10 • Fun challenge", 20, TangerineOrange),
    HARD("Hard", "Ages 9–12 • Brain master", 35, BerryPink)
}

data class LevelConfig(
    val id: Int,
    val mode: GameMode,
    val title: String,
    val subtitle: String,
    val variantIndex: Int,
    val baseCoins: Int
)

enum class MascotAccessory(
    val title: String,
    val costCoins: Int,
    val emoji: String
) {
    GRAD_CAP("Scholar Cap", 0, "🎓"),
    GOLD_CROWN("Royal Crown", 60, "👑"),
    WIZARD_HAT("Magic Hat", 100, "🎩"),
    STAR_GLASSES("Star Shades", 140, "🕶️"),
    PARTY_HAT("Party Hat", 180, "🥳"),
    SUPER_BOW("Super Hero", 240, "⚡")
}

enum class AppLanguageMode(val label: String, val badge: String) {
    BILINGUAL("Hindi + English", "🇮🇳🇬🇧"),
    ENGLISH("English Only", "🇬🇧"),
    HINDI("हिंदी (Hindi)", "🇮🇳")
}

enum class ExtraBrainMode(
    val title: String,
    val subtitle: String,
    val emoji: String,
    val accentColor: Color
) {
    KIDS_SUDOKU("Sudoku for Kids", "Fill 1–4 in every row & column!", "🔢", SkyPrimary),
    WORD_SEARCH("Word Search", "Spot hidden words in the letter grid!", "🔎", MeadowGreen),
    MAZE_ADVENTURE("Maze Explorer", "Guide Fuzzy through the magic maze!", "🌀", BerryPink),
    ODD_ONE_OUT("Odd One Out", "Find the item that doesn't belong!", "🧐", TangerineOrange)
}

data class PlayerProgress(
    val coins: Int = 30,
    val levelStars: Map<Int, Int> = emptyMap(),
    val unlockedLevels: Set<Int> = setOf(1, 2, 3, 4, 5, 6),
    val soundEnabled: Boolean = true,
    val musicEnabled: Boolean = true,
    val voiceEnabled: Boolean = true,
    val difficulty: Difficulty = Difficulty.EASY,
    val selectedMascot: MascotCharacter = MascotCharacter.FUZZY,
    val dailyStreak: Int = 0,
    val lastDailyDate: String = "",
    val totalScore: Int = 0,
    val totalPuzzlesSolved: Int = 0,
    val unlockedAccessories: Set<MascotAccessory> = setOf(MascotAccessory.GRAD_CAP),
    val equippedAccessory: MascotAccessory = MascotAccessory.GRAD_CAP,
    // Learning World progress
    val completedLessonIds: Set<String> = emptySet(),
    val unlockedLessonIds: Set<String> = DEFAULT_UNLOCKED_LESSONS,
    val lessonScores: Map<String, Int> = emptyMap(),
    val lessonStars: Map<String, Int> = emptyMap(),
    val subjectCorrect: Map<String, Int> = emptyMap(),
    val subjectAttempts: Map<String, Int> = emptyMap(),
    val learningSecondsTotal: Long = 0L,
    val dailyLearningCounts: Map<String, Int> = emptyMap(),
    val lastDailyLearningDate: String = "",
    val parentPin: String = "1234",
    // Super App progress
    val xpPoints: Int = 0,
    val missedLessonIds: Set<String> = emptySet(),
    val claimedMissionKeys: Set<String> = emptySet(),
    val storiesFinishedCount: Int = 0,
    val drawingsSavedCount: Int = 0,
    val recipesCookedCount: Int = 0,
    val codingLevelsSolved: Int = 0,
    val piggyBankRupees: Int = 25,
    val avatarOutfitColorIndex: Int = 0,
    val avatarBgIndex: Int = 0,
    val languageMode: AppLanguageMode = AppLanguageMode.HINDI,
    val screenTimeLimitMinutes: Int = 30
) {
    companion object {
        const val TOTAL_LEVELS = 300
        const val MAX_TOTAL_STARS = TOTAL_LEVELS * 3
        val DEFAULT_UNLOCKED_LESSONS = setOf(
            "a_abc_az", "a_hindi_swar", "a_numbers_1_100", "a_colors_shapes",
            "b_english_vocab", "b_hindi_reading", "b_numbers_10000", "b_science_kids", "b_general_knowledge"
        )
    }

    val totalStars: Int get() = levelStars.values.sum() + lessonStars.values.sum()
    val completedLevelCount: Int get() = levelStars.count { it.value > 0 }
    val highestUnlockedLevel: Int get() = unlockedLevels.maxOrNull() ?: 1
    val averageQuizScore: Int
        get() = if (lessonScores.isEmpty()) 0 else lessonScores.values.average().toInt()
    val nextPlayableLevel: Int
        get() {
            for (i in 1..TOTAL_LEVELS) {
                if (i in unlockedLevels && (levelStars[i] ?: 0) == 0) return i
            }
            return highestUnlockedLevel.coerceAtMost(TOTAL_LEVELS)
        }
}

sealed interface Screen {
    data object Home : Screen
    data object ModeSelect : Screen
    data class LevelMap(val filterMode: GameMode? = null) : Screen
    data class Gameplay(
        val levelId: Int,
        val isDailyChallenge: Boolean = false,
        val dailyStageIndex: Int = 0
    ) : Screen
    data object ProgressRewards : Screen
    data object Settings : Screen
    // Learning World & Parent Dashboard routes
    data object LearningHome : Screen
    data class AgeGroupDashboard(val ageGroup: AgeGroup) : Screen
    data class LessonActivity(val lessonId: String) : Screen
    data object Certificates : Screen
    data object ParentDashboard : Screen
    // Kids Super App Studios & Academies
    data object DrawingStudio : Screen
    data object MusicStudio : Screen
    data object StoryWorld : Screen
    data object LittleChef : Screen
    data object CodingWorld : Screen
    data object SmartMoney : Screen
    data object ScienceLab : Screen
    data object WorldExplorer : Screen
    data object LifeSkills : Screen
    data object AdventureWorlds : Screen
    data object AvatarStudio : Screen
    data object DailyMissions : Screen
    data object SmartRevision : Screen
    data class ExtraBrainGame(val mode: ExtraBrainMode) : Screen
}

data class VictoryResult(
    val levelId: Int,
    val levelTitle: String,
    val starsEarned: Int,
    val coinsEarned: Int,
    val scoreEarned: Int,
    val newlyUnlockedLevelId: Int? = null,
    val isDailyChallenge: Boolean = false,
    val dailyStageIndex: Int = 0,
    val isDailyComplete: Boolean = false,
    val nextLevelId: Int? = null
)
