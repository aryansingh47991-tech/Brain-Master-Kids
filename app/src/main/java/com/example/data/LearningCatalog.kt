package com.example.data

import com.example.model.AgeGroup
import com.example.model.LearningCertificate
import com.example.model.LearningLesson
import com.example.model.LearningSubject
import com.example.model.PlayerProgress
import com.example.ui.theme.BerryPink
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.TangerineOrange

object LearningCatalog {

    val allLessons: List<LearningLesson> =
        LittleLearnersCatalog.lessons + SmartLearnersCatalog.lessons

    fun getLessonsForAgeGroup(ageGroup: AgeGroup): List<LearningLesson> =
        allLessons.filter { it.ageGroup == ageGroup }.sortedBy { it.orderIndex }

    fun getLesson(lessonId: String): LearningLesson =
        allLessons.firstOrNull { it.id == lessonId } ?: allLessons.first()

    fun getNextLessonInGroup(lessonId: String): LearningLesson? {
        val current = getLesson(lessonId)
        val groupLessons = getLessonsForAgeGroup(current.ageGroup)
        val idx = groupLessons.indexOfFirst { it.id == lessonId }
        return if (idx in 0 until groupLessons.lastIndex) groupLessons[idx + 1] else null
    }

    fun getDailyLearningLesson(dateKey: String = LevelCatalog.todayDateKey()): LearningLesson {
        val hash = dateKey.fold(17) { acc, c -> acc * 31 + c.code }.let { kotlin.math.abs(it) }
        return allLessons[hash % allLessons.size]
    }

    fun getCertificates(progress: PlayerProgress): List<LearningCertificate> {
        val littleDone = LittleLearnersCatalog.lessons.count { it.id in progress.completedLessonIds }
        val smartDone = SmartLearnersCatalog.lessons.count { it.id in progress.completedLessonIds }
        val englishDone = allLessons.count { it.subject == LearningSubject.ENGLISH && it.id in progress.completedLessonIds }
        val hindiDone = allLessons.count { it.subject == LearningSubject.HINDI && it.id in progress.completedLessonIds }
        val mathsDone = allLessons.count { it.subject == LearningSubject.MATHS && it.id in progress.completedLessonIds }
        val scienceDone = allLessons.count { it.subject == LearningSubject.SCIENCE && it.id in progress.completedLessonIds }

        return listOf(
            LearningCertificate(
                id = "cert_starter",
                title = "Super Star Learner",
                subtitle = "Completed first interactive lesson in My Learning World!",
                emoji = "🌟",
                accentColor = SunshineGold,
                isUnlocked = progress.completedLessonIds.isNotEmpty(),
                requirementText = if (progress.completedLessonIds.isNotEmpty()) "Unlocked!" else "Complete 1 lesson"
            ),
            LearningCertificate(
                id = "cert_little",
                title = "Little Learners Explorer",
                subtitle = "Completed 4+ Little Learners (Age 5–7) lessons!",
                emoji = "🧸",
                accentColor = BerryPink,
                isUnlocked = littleDone >= 4,
                requirementText = "$littleDone / 4 Little Learners lessons"
            ),
            LearningCertificate(
                id = "cert_smart",
                title = "Smart Learners Scholar",
                subtitle = "Completed 5+ Smart Learners (Age 8–10) lessons!",
                emoji = "🚀",
                accentColor = SkyPrimary,
                isUnlocked = smartDone >= 5,
                requirementText = "$smartDone / 5 Smart Learners lessons"
            ),
            LearningCertificate(
                id = "cert_english",
                title = "English Word Champion",
                subtitle = "Mastered 3+ English reading & spelling lessons!",
                emoji = "🔤",
                accentColor = GrapeViolet,
                isUnlocked = englishDone >= 3,
                requirementText = "$englishDone / 3 English lessons"
            ),
            LearningCertificate(
                id = "cert_hindi",
                title = "Hindi Vidya Ratna",
                subtitle = "Completed 2+ Hindi Swar, Vyanjan & Reading lessons!",
                emoji = "🪷",
                accentColor = TangerineOrange,
                isUnlocked = hindiDone >= 2,
                requirementText = "$hindiDone / 2 Hindi lessons"
            ),
            LearningCertificate(
                id = "cert_maths",
                title = "Maths Genius Wizard",
                subtitle = "Completed 3+ Maths, Tables & Fractions lessons!",
                emoji = "🔢",
                accentColor = MeadowGreen,
                isUnlocked = mathsDone >= 3,
                requirementText = "$mathsDone / 3 Maths lessons"
            ),
            LearningCertificate(
                id = "cert_science",
                title = "Junior Scientist Award",
                subtitle = "Completed 3+ Science, Space & Nature lessons!",
                emoji = "🔬",
                accentColor = GrapeViolet,
                isUnlocked = scienceDone >= 3,
                requirementText = "$scienceDone / 3 Science lessons"
            )
        )
    }

    fun numberToEnglishWord(n: Int): String {
        if (n == 100) return "One Hundred"
        val ones = arrayOf(
            "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen"
        )
        val tens = arrayOf("", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety")
        return when {
            n in 1..19 -> ones[n]
            n in 20..99 -> {
                val t = tens[n / 10]
                val o = ones[n % 10]
                if (o.isEmpty()) t else "$t $o"
            }
            else -> n.toString()
        }
    }
}
