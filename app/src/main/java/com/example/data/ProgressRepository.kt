package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.Difficulty
import com.example.model.MascotAccessory
import com.example.model.MascotCharacter
import com.example.model.PlayerProgress
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.brainMasterDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "brain_master_kids_prefs"
)

class ProgressRepository(private val context: Context) {

    private object Keys {
        val COINS = intPreferencesKey("coins")
        val LEVEL_STARS_JSON = stringPreferencesKey("level_stars_json")
        val UNLOCKED_LEVELS_JSON = stringPreferencesKey("unlocked_levels_json")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val MUSIC_ENABLED = booleanPreferencesKey("music_enabled")
        val VOICE_ENABLED = booleanPreferencesKey("voice_enabled")
        val DIFFICULTY = stringPreferencesKey("difficulty")
        val SELECTED_MASCOT = stringPreferencesKey("selected_mascot")
        val DAILY_STREAK = intPreferencesKey("daily_streak")
        val LAST_DAILY_DATE = stringPreferencesKey("last_daily_date")
        val TOTAL_SCORE = intPreferencesKey("total_score")
        val TOTAL_PUZZLES_SOLVED = intPreferencesKey("total_puzzles_solved")
        val UNLOCKED_ACCESSORIES = stringPreferencesKey("unlocked_accessories")
        val EQUIPPED_ACCESSORY = stringPreferencesKey("equipped_accessory")
        // Learning World persistence
        val COMPLETED_LESSONS = stringPreferencesKey("completed_lessons_json")
        val UNLOCKED_LESSONS = stringPreferencesKey("unlocked_lessons_json")
        val LESSON_SCORES = stringPreferencesKey("lesson_scores_json")
        val LESSON_STARS = stringPreferencesKey("lesson_stars_json")
        val SUBJECT_CORRECT = stringPreferencesKey("subject_correct_json")
        val SUBJECT_ATTEMPTS = stringPreferencesKey("subject_attempts_json")
        val LEARNING_SECONDS = longPreferencesKey("learning_seconds_total")
        val DAILY_LEARNING_COUNTS = stringPreferencesKey("daily_learning_counts_json")
        val LAST_DAILY_LEARNING_DATE = stringPreferencesKey("last_daily_learning_date")
        val PARENT_PIN = stringPreferencesKey("parent_pin")
        // Super App persistence
        val XP_POINTS = intPreferencesKey("xp_points")
        val MISSED_LESSONS = stringPreferencesKey("missed_lessons_json")
        val CLAIMED_MISSIONS = stringPreferencesKey("claimed_missions_json")
        val STORIES_FINISHED = intPreferencesKey("stories_finished")
        val DRAWINGS_SAVED = intPreferencesKey("drawings_saved")
        val RECIPES_COOKED = intPreferencesKey("recipes_cooked")
        val CODING_SOLVED = intPreferencesKey("coding_solved")
        val PIGGY_BANK = intPreferencesKey("piggy_bank_rupees")
        val AVATAR_OUTFIT = intPreferencesKey("avatar_outfit_idx")
        val AVATAR_BG = intPreferencesKey("avatar_bg_idx")
        val LANGUAGE_MODE = stringPreferencesKey("language_mode")
        val SCREEN_TIME_LIMIT = intPreferencesKey("screen_time_limit")
    }

    val progressFlow: Flow<PlayerProgress> = context.brainMasterDataStore.data.map { prefs ->
        val starsMap = parseIntMap(prefs[Keys.LEVEL_STARS_JSON])
        val unlockedSet = parseUnlockedSet(prefs[Keys.UNLOCKED_LEVELS_JSON])
        val difficulty = runCatching {
            Difficulty.valueOf(prefs[Keys.DIFFICULTY] ?: Difficulty.EASY.name)
        }.getOrDefault(Difficulty.EASY)
        val mascot = runCatching {
            MascotCharacter.valueOf(prefs[Keys.SELECTED_MASCOT] ?: MascotCharacter.FUZZY.name)
        }.getOrDefault(MascotCharacter.FUZZY)
        val accessories = parseAccessories(prefs[Keys.UNLOCKED_ACCESSORIES])
        val equipped = runCatching {
            MascotAccessory.valueOf(prefs[Keys.EQUIPPED_ACCESSORY] ?: MascotAccessory.GRAD_CAP.name)
        }.getOrDefault(MascotAccessory.GRAD_CAP)
        val langMode = runCatching {
            com.example.model.AppLanguageMode.valueOf(prefs[Keys.LANGUAGE_MODE] ?: com.example.model.AppLanguageMode.HINDI.name)
        }.getOrDefault(com.example.model.AppLanguageMode.HINDI)

        PlayerProgress(
            coins = prefs[Keys.COINS] ?: 30,
            levelStars = starsMap,
            unlockedLevels = unlockedSet,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            musicEnabled = prefs[Keys.MUSIC_ENABLED] ?: true,
            voiceEnabled = prefs[Keys.VOICE_ENABLED] ?: true,
            difficulty = difficulty,
            selectedMascot = mascot,
            dailyStreak = prefs[Keys.DAILY_STREAK] ?: 0,
            lastDailyDate = prefs[Keys.LAST_DAILY_DATE] ?: "",
            totalScore = prefs[Keys.TOTAL_SCORE] ?: 0,
            totalPuzzlesSolved = prefs[Keys.TOTAL_PUZZLES_SOLVED] ?: 0,
            unlockedAccessories = accessories,
            equippedAccessory = equipped,
            completedLessonIds = parseStringSet(prefs[Keys.COMPLETED_LESSONS], emptySet()),
            unlockedLessonIds = parseStringSet(prefs[Keys.UNLOCKED_LESSONS], PlayerProgress.DEFAULT_UNLOCKED_LESSONS) + PlayerProgress.DEFAULT_UNLOCKED_LESSONS,
            lessonScores = parseStringIntMap(prefs[Keys.LESSON_SCORES]),
            lessonStars = parseStringIntMap(prefs[Keys.LESSON_STARS]),
            subjectCorrect = parseStringIntMap(prefs[Keys.SUBJECT_CORRECT]),
            subjectAttempts = parseStringIntMap(prefs[Keys.SUBJECT_ATTEMPTS]),
            learningSecondsTotal = prefs[Keys.LEARNING_SECONDS] ?: 0L,
            dailyLearningCounts = parseStringIntMap(prefs[Keys.DAILY_LEARNING_COUNTS]),
            lastDailyLearningDate = prefs[Keys.LAST_DAILY_LEARNING_DATE] ?: "",
            parentPin = prefs[Keys.PARENT_PIN] ?: "1234",
            xpPoints = prefs[Keys.XP_POINTS] ?: 0,
            missedLessonIds = parseStringSet(prefs[Keys.MISSED_LESSONS], emptySet()),
            claimedMissionKeys = parseStringSet(prefs[Keys.CLAIMED_MISSIONS], emptySet()),
            storiesFinishedCount = prefs[Keys.STORIES_FINISHED] ?: 0,
            drawingsSavedCount = prefs[Keys.DRAWINGS_SAVED] ?: 0,
            recipesCookedCount = prefs[Keys.RECIPES_COOKED] ?: 0,
            codingLevelsSolved = prefs[Keys.CODING_SOLVED] ?: 0,
            piggyBankRupees = prefs[Keys.PIGGY_BANK] ?: 25,
            avatarOutfitColorIndex = prefs[Keys.AVATAR_OUTFIT] ?: 0,
            avatarBgIndex = prefs[Keys.AVATAR_BG] ?: 0,
            languageMode = langMode,
            screenTimeLimitMinutes = prefs[Keys.SCREEN_TIME_LIMIT] ?: 30
        )
    }

    suspend fun saveProgress(progress: PlayerProgress) {
        context.brainMasterDataStore.edit { prefs ->
            prefs[Keys.COINS] = progress.coins
            prefs[Keys.LEVEL_STARS_JSON] = encodeIntMap(progress.levelStars)
            prefs[Keys.UNLOCKED_LEVELS_JSON] = encodeUnlockedSet(progress.unlockedLevels)
            prefs[Keys.SOUND_ENABLED] = progress.soundEnabled
            prefs[Keys.MUSIC_ENABLED] = progress.musicEnabled
            prefs[Keys.VOICE_ENABLED] = progress.voiceEnabled
            prefs[Keys.DIFFICULTY] = progress.difficulty.name
            prefs[Keys.SELECTED_MASCOT] = progress.selectedMascot.name
            prefs[Keys.DAILY_STREAK] = progress.dailyStreak
            prefs[Keys.LAST_DAILY_DATE] = progress.lastDailyDate
            prefs[Keys.TOTAL_SCORE] = progress.totalScore
            prefs[Keys.TOTAL_PUZZLES_SOLVED] = progress.totalPuzzlesSolved
            prefs[Keys.UNLOCKED_ACCESSORIES] = encodeAccessories(progress.unlockedAccessories)
            prefs[Keys.EQUIPPED_ACCESSORY] = progress.equippedAccessory.name
            prefs[Keys.COMPLETED_LESSONS] = encodeStringSet(progress.completedLessonIds)
            prefs[Keys.UNLOCKED_LESSONS] = encodeStringSet(progress.unlockedLessonIds)
            prefs[Keys.LESSON_SCORES] = encodeStringIntMap(progress.lessonScores)
            prefs[Keys.LESSON_STARS] = encodeStringIntMap(progress.lessonStars)
            prefs[Keys.SUBJECT_CORRECT] = encodeStringIntMap(progress.subjectCorrect)
            prefs[Keys.SUBJECT_ATTEMPTS] = encodeStringIntMap(progress.subjectAttempts)
            prefs[Keys.LEARNING_SECONDS] = progress.learningSecondsTotal
            prefs[Keys.DAILY_LEARNING_COUNTS] = encodeStringIntMap(progress.dailyLearningCounts)
            prefs[Keys.LAST_DAILY_LEARNING_DATE] = progress.lastDailyLearningDate
            prefs[Keys.PARENT_PIN] = progress.parentPin
            prefs[Keys.XP_POINTS] = progress.xpPoints
            prefs[Keys.MISSED_LESSONS] = encodeStringSet(progress.missedLessonIds)
            prefs[Keys.CLAIMED_MISSIONS] = encodeStringSet(progress.claimedMissionKeys)
            prefs[Keys.STORIES_FINISHED] = progress.storiesFinishedCount
            prefs[Keys.DRAWINGS_SAVED] = progress.drawingsSavedCount
            prefs[Keys.RECIPES_COOKED] = progress.recipesCookedCount
            prefs[Keys.CODING_SOLVED] = progress.codingLevelsSolved
            prefs[Keys.PIGGY_BANK] = progress.piggyBankRupees
            prefs[Keys.AVATAR_OUTFIT] = progress.avatarOutfitColorIndex
            prefs[Keys.AVATAR_BG] = progress.avatarBgIndex
            prefs[Keys.LANGUAGE_MODE] = progress.languageMode.name
            prefs[Keys.SCREEN_TIME_LIMIT] = progress.screenTimeLimitMinutes
        }
    }

    suspend fun resetAll() {
        saveProgress(PlayerProgress())
    }

    private fun parseIntMap(json: String?): Map<Int, Int> {
        if (json.isNullOrBlank()) return emptyMap()
        return runCatching {
            val obj = JSONObject(json)
            buildMap {
                val keys = obj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val id = key.toIntOrNull() ?: continue
                    put(id, obj.optInt(key, 0))
                }
            }
        }.getOrDefault(emptyMap())
    }

    private fun encodeIntMap(map: Map<Int, Int>): String {
        val obj = JSONObject()
        map.forEach { (k, v) -> obj.put(k.toString(), v) }
        return obj.toString()
    }

    private fun parseStringIntMap(json: String?): Map<String, Int> {
        if (json.isNullOrBlank()) return emptyMap()
        return runCatching {
            val obj = JSONObject(json)
            buildMap {
                val keys = obj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    put(key, obj.optInt(key, 0))
                }
            }
        }.getOrDefault(emptyMap())
    }

    private fun encodeStringIntMap(map: Map<String, Int>): String {
        val obj = JSONObject()
        map.forEach { (k, v) -> obj.put(k, v) }
        return obj.toString()
    }

    private fun parseStringSet(json: String?, default: Set<String>): Set<String> {
        if (json.isNullOrBlank()) return default
        return runCatching {
            val arr = JSONArray(json)
            buildSet {
                for (i in 0 until arr.length()) {
                    val s = arr.optString(i)
                    if (s.isNotBlank()) add(s)
                }
            }
        }.getOrDefault(default)
    }

    private fun encodeStringSet(set: Set<String>): String {
        val arr = JSONArray()
        set.forEach { arr.put(it) }
        return arr.toString()
    }

    private fun parseUnlockedSet(json: String?): Set<Int> {
        val defaults = setOf(1, 2, 3, 4, 5, 6)
        if (json.isNullOrBlank()) return defaults
        return runCatching {
            val arr = JSONArray(json)
            buildSet {
                addAll(defaults)
                for (i in 0 until arr.length()) {
                    add(arr.optInt(i, 1))
                }
            }
        }.getOrDefault(defaults)
    }

    private fun encodeUnlockedSet(set: Set<Int>): String {
        val arr = JSONArray()
        set.sorted().forEach { arr.put(it) }
        return arr.toString()
    }

    private fun parseAccessories(json: String?): Set<MascotAccessory> {
        val defaults = setOf(MascotAccessory.GRAD_CAP)
        if (json.isNullOrBlank()) return defaults
        return runCatching {
            val arr = JSONArray(json)
            buildSet {
                addAll(defaults)
                for (i in 0 until arr.length()) {
                    val name = arr.optString(i)
                    runCatching { MascotAccessory.valueOf(name) }.getOrNull()?.let { add(it) }
                }
            }
        }.getOrDefault(defaults)
    }

    private fun encodeAccessories(set: Set<MascotAccessory>): String {
        val arr = JSONArray()
        set.forEach { arr.put(it.name) }
        return arr.toString()
    }
}
