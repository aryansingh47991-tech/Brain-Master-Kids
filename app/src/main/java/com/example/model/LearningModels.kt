package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.BerryPink
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.TangerineOrange

enum class AgeGroup(
    val title: String,
    val badgeTitle: String,
    val ageRange: String,
    val emoji: String,
    val tagline: String,
    val primaryColor: Color,
    val secondaryColor: Color
) {
    LITTLE_LEARNERS(
        title = "Little Learners",
        badgeTitle = "LITTLE LEARNERS (AGE 5–7)",
        ageRange = "Age 5–7",
        emoji = "🧸",
        tagline = "ABC, Hindi अ–ज्ञ, Numbers 1–100, Colors, Shapes & Animals!",
        primaryColor = BerryPink,
        secondaryColor = TangerineOrange
    ),
    SMART_LEARNERS(
        title = "Smart Learners",
        badgeTitle = "SMART LEARNERS (AGE 8–10)",
        ageRange = "Age 8–10",
        emoji = "🚀",
        tagline = "Spelling, Hindi, Tables 1–20, Fractions, Space, Science & GK!",
        primaryColor = SkyPrimary,
        secondaryColor = GrapeViolet
    )
}

enum class LearningSubject(
    val label: String,
    val emoji: String,
    val color: Color
) {
    ENGLISH("English", "🔤", SkyPrimary),
    HINDI("Hindi", "🪷", TangerineOrange),
    MATHS("Maths", "🔢", MeadowGreen),
    SCIENCE("Science", "🔬", GrapeViolet),
    WORLD_GK("GK & More", "🌍", BerryPink)
}

data class LearningCard(
    val id: String,
    val title: String,
    val subtitle: String,
    val spokenText: String,
    val isHindi: Boolean = false,
    val artKey: String,
    val countNumber: Int = 0,
    val accentColor: Color = SkyPrimary,
    val extraFact: String = ""
)

data class DragMatchPair(
    val promptLabel: String,
    val targetArtKey: String,
    val targetLabel: String,
    val isHindi: Boolean = false
)

data class SpellingChallengeItem(
    val word: String,
    val displayWithBlank: String,
    val missingLetter: String,
    val artKey: String,
    val spokenWord: String,
    val isHindi: Boolean = false,
    val letterChoices: List<String>
)

data class QuizOption(
    val label: String,
    val artKey: String? = null
)

data class LearningQuizItem(
    val prompt: String,
    val spokenPrompt: String,
    val isHindi: Boolean = false,
    val artKey: String? = null,
    val options: List<QuizOption>,
    val correctIndex: Int,
    val hintText: String
)

enum class LessonSpecialTool {
    NONE,
    NUMBERS_1_TO_100,
    TABLES_1_TO_20
}

data class LearningLesson(
    val id: String,
    val orderIndex: Int,
    val ageGroup: AgeGroup,
    val subject: LearningSubject,
    val title: String,
    val subtitle: String,
    val iconEmoji: String,
    val accentColor: Color,
    val artKey: String,
    val cards: List<LearningCard>,
    val matchPairs: List<DragMatchPair>,
    val spellingItems: List<SpellingChallengeItem>,
    val quizItems: List<LearningQuizItem>,
    val rewardCoins: Int = 25,
    val specialTool: LessonSpecialTool = LessonSpecialTool.NONE
)

data class LearningCertificate(
    val id: String,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val accentColor: Color,
    val isUnlocked: Boolean,
    val requirementText: String
)

data class LessonCompletionResult(
    val lessonId: String,
    val lessonTitle: String,
    val quizScorePercent: Int,
    val starsEarned: Int,
    val coinsEarned: Int,
    val nextUnlockedLessonTitle: String? = null,
    val isDailyLearningBonus: Boolean = false
)
