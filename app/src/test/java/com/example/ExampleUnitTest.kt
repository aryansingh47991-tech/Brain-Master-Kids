package com.example

import org.junit.Assert.*
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }

  @Test
  fun levelCatalog_has300UniqueLevelsAcross6Modes() {
    val levels = com.example.data.LevelCatalog.allLevels
    assertEquals(300, levels.size)
    assertEquals(300, levels.map { it.id }.toSet().size)
    assertEquals(6, levels.map { it.mode }.toSet().size)
    com.example.model.GameMode.entries.forEach { mode ->
      assertEquals(50, com.example.data.LevelCatalog.getLevelsForMode(mode).size)
    }
    assertEquals(3, com.example.data.LevelCatalog.getDailyChallengeLevels("2026-12-11").size)
  }

  @Test
  fun learningCatalog_has31ValidBilingualLessonsAndCertificates() {
    val allLessons = com.example.data.LearningCatalog.allLessons
    assertEquals(31, allLessons.size)
    assertEquals(31, allLessons.map { it.id }.toSet().size)
    assertEquals(13, com.example.data.LearningCatalog.getLessonsForAgeGroup(com.example.model.AgeGroup.LITTLE_LEARNERS).size)
    assertEquals(18, com.example.data.LearningCatalog.getLessonsForAgeGroup(com.example.model.AgeGroup.SMART_LEARNERS).size)

    allLessons.forEach { lesson ->
      assertTrue("Cards missing for ${lesson.id}", lesson.cards.isNotEmpty())
      assertTrue("Match pairs missing for ${lesson.id}", lesson.matchPairs.isNotEmpty())
      assertTrue("Spelling items missing for ${lesson.id}", lesson.spellingItems.isNotEmpty())
      assertTrue("Quiz items missing for ${lesson.id}", lesson.quizItems.isNotEmpty())
      lesson.quizItems.forEach { quiz ->
        assertTrue(
          "Invalid correctIndex in ${lesson.id}",
          quiz.correctIndex in quiz.options.indices
        )
      }
    }

    val certificates = com.example.data.LearningCatalog.getCertificates(com.example.model.PlayerProgress())
    assertEquals(7, certificates.size)
    assertEquals(4, com.example.model.ExtraBrainMode.entries.size)
    assertEquals("One Hundred", com.example.data.LearningCatalog.numberToEnglishWord(100))
    assertEquals("एक", com.example.audio.HindiVoiceHelper.numberToHindiWord(1))
    assertEquals("सौ", com.example.audio.HindiVoiceHelper.numberToHindiWord(100))
    assertTrue(com.example.audio.HindiVoiceHelper.toHindiSpeech("A for Apple.").contains("फॉर"))
    assertEquals(com.example.model.AppLanguageMode.HINDI, com.example.model.PlayerProgress().languageMode)
  }
}
