package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Brain Master Kids", appName)
  }

  @Test
  fun `level catalog has 300 unique levels covering all 6 worlds`() {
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
  fun `learning catalog has 31 valid bilingual lessons and 7 certificates`() {
    val allLessons = com.example.data.LearningCatalog.allLessons
    assertEquals(31, allLessons.size)
    assertEquals(31, allLessons.map { it.id }.toSet().size)
    assertEquals(13, com.example.data.LearningCatalog.getLessonsForAgeGroup(com.example.model.AgeGroup.LITTLE_LEARNERS).size)
    assertEquals(18, com.example.data.LearningCatalog.getLessonsForAgeGroup(com.example.model.AgeGroup.SMART_LEARNERS).size)

    allLessons.forEach { lesson ->
      org.junit.Assert.assertTrue("Cards missing for ${lesson.id}", lesson.cards.isNotEmpty())
      org.junit.Assert.assertTrue("Match pairs missing for ${lesson.id}", lesson.matchPairs.isNotEmpty())
      org.junit.Assert.assertTrue("Spelling items missing for ${lesson.id}", lesson.spellingItems.isNotEmpty())
      org.junit.Assert.assertTrue("Quiz items missing for ${lesson.id}", lesson.quizItems.isNotEmpty())
      lesson.quizItems.forEach { quiz ->
        org.junit.Assert.assertTrue(
          "Invalid correctIndex in ${lesson.id}",
          quiz.correctIndex in quiz.options.indices
        )
      }
    }

    val certificates = com.example.data.LearningCatalog.getCertificates(com.example.model.PlayerProgress())
    assertEquals(7, certificates.size)
    assertEquals(4, com.example.model.ExtraBrainMode.entries.size)
    assertEquals("One Hundred", com.example.data.LearningCatalog.numberToEnglishWord(100))
  }
}
