package com.example.data

import com.example.model.GameMode
import com.example.model.LevelConfig
import java.util.Calendar

object LevelCatalog {

    private val numberThemes = listOf(
        "Sunny Counting" to "Order numbers up the castle steps!",
        "Apple Addition" to "Solve cheerful castle sums",
        "Skip by Twos" to "Hop up the even towers!",
        "Berry Subtraction" to "Take away magic berries",
        "High-Five Jumps" to "Count by 5s to the spire",
        "Missing Number" to "Find the secret spell number",
        "Countdown Launch" to "Order biggest to smallest",
        "Super Math Mix" to "Add, subtract & multiply",
        "Tens & Rockets" to "Count by 10s like a wizard",
        "Golden Equations" to "Unlock the royal vault!"
    )

    private val memoryThemes = listOf(
        "Animal Friends" to "Match cute jungle animals",
        "Yummy Fruits" to "Match sweet rainforest fruits",
        "Toy Box" to "Match playful jungle treasures",
        "Safari Mix" to "Wild animal pairs await",
        "Fruit Salad" to "Juicy tropical pairs",
        "Magic Objects" to "Remember every shiny gem",
        "Grand Zoo" to "Animals & treats mix",
        "Treasure Vault" to "Ultimate jungle memory",
        "Canopy Peek" to "Spot hidden canopy pals",
        "Jungle Champion" to "Master the memory vines!"
    )

    private val shapeThemes = listOf(
        "Shape Garden" to "Match circles, squares, triangles & stars",
        "Starry Shapes" to "Fit sparkling stars & diamonds",
        "Rainbow Blocks" to "Place colorful kingdom blocks",
        "Geometry Party" to "Hexagons & hearts join in!",
        "Castle Builders" to "Fit every royal block",
        "Crown Jewels" to "Match glittering crystal shapes",
        "Prism Lab" to "Precision shape matching",
        "Master Architect" to "All 8 shapes challenge",
        "Crystal Bridge" to "Build the rainbow arch",
        "Kingdom Crown" to "Complete the royal shapes!"
    )

    private val differenceThemes = listOf(
        "Sunny Farmyard" to "Find 5 farmyard differences",
        "Beach Day" to "Spot 5 sunny beach changes",
        "Cozy Treehouse" to "Find 5 treehouse surprises",
        "Rocket Launch" to "Spot 5 space village clues",
        "Candy Bakery" to "Find 5 sweet bakery changes",
        "Coral Reef" to "Spot 5 seaside differences",
        "Magic Castle" to "Find 5 royal village clues",
        "Park Picnic" to "Spot 5 picnic surprises"
    )

    private val pictureThemes = listOf(
        "Jungle Pals" to "Rebuild the jungle painting",
        "Space Puppy" to "Assemble the rocket poster",
        "Ocean Treasures" to "Complete the ocean artwork",
        "Magic Treehouse" to "Rebuild the rainbow meadow",
        "Sunny Castle" to "Piece together the castle",
        "Rainbow Train" to "Build the colorful train",
        "Happy Dinosaurs" to "Assemble dino valley",
        "Fruit Garden" to "Complete the garden picture"
    )

    private val logicThemes = listOf(
        "Color Patterns" to "What color comes next?",
        "Animal Riddles" to "Use your clever cosmic brain",
        "Number Steps" to "Crack the star pattern",
        "Odd One Out" to "Spot what doesn't belong",
        "Direction Dance" to "Which arrow comes next?",
        "Tall & Small" to "Solve clever comparisons",
        "Shape Sequences" to "Decode the galaxy shapes",
        "Brain Master Quiz" to "Fun kid logic riddles",
        "Orbit Order" to "Predict the next planet",
        "Starlight Genius" to "Ultimate brain galaxy test!"
    )

    /**
     * 300 unique handcrafted/structured levels (50 per each of the 6 magical worlds!)
     * Cycling across all 6 worlds so levels 1..6 unlock immediately and every mode has 50 distinct levels.
     */
    val allLevels: List<LevelConfig> = buildList(300) {
        val modes = GameMode.entries
        for (levelId in 1..300) {
            val modeIndex = (levelId - 1) % modes.size
            val mode = modes[modeIndex]
            val modeStage = (levelId - 1) / modes.size // 0..49 (50 unique levels per mode!)
            val chapter = (modeStage / 10) + 1

            val (baseTitle, subtitle) = when (mode) {
                GameMode.NUMBER_PUZZLE -> numberThemes[modeStage % numberThemes.size]
                GameMode.MEMORY_MATCH -> memoryThemes[modeStage % memoryThemes.size]
                GameMode.SHAPE_PUZZLE -> shapeThemes[modeStage % shapeThemes.size]
                GameMode.FIND_DIFFERENCE -> differenceThemes[modeStage % differenceThemes.size]
                GameMode.PICTURE_PUZZLE -> pictureThemes[modeStage % pictureThemes.size]
                GameMode.LOGIC_CHALLENGE -> logicThemes[modeStage % logicThemes.size]
            }

            val title = if (chapter == 1) baseTitle else "$baseTitle ${romanOrNum(chapter)}"
            val baseCoins = 15 + ((levelId - 1) / 10).coerceAtMost(35)

            add(
                LevelConfig(
                    id = levelId,
                    mode = mode,
                    title = title,
                    subtitle = subtitle,
                    variantIndex = modeStage,
                    baseCoins = baseCoins
                )
            )
        }
    }

    private fun romanOrNum(chapter: Int): String = when (chapter) {
        2 -> "II"
        3 -> "III"
        4 -> "IV"
        5 -> "V"
        else -> "$chapter"
    }

    fun getLevel(id: Int): LevelConfig {
        return allLevels.getOrNull(id - 1) ?: allLevels.first()
    }

    fun getLevelsForMode(mode: GameMode): List<LevelConfig> {
        return allLevels.filter { it.mode == mode }
    }

    fun todayDateKey(): String {
        val cal = Calendar.getInstance()
        val y = cal.get(Calendar.YEAR)
        val m = cal.get(Calendar.MONTH) + 1
        val d = cal.get(Calendar.DAY_OF_MONTH)
        return "%04d-%02d-%02d".format(y, m, d)
    }

    /**
     * Deterministic 3-stage daily brain challenge based on today's date.
     * Picks 3 distinct magical worlds every single day!
     */
    fun getDailyChallengeLevels(dateKey: String = todayDateKey()): List<LevelConfig> {
        val hash = dateKey.hashCode().let { if (it < 0) -it else it }
        val modes = GameMode.entries
        val pickedModes = listOf(
            modes[hash % modes.size],
            modes[(hash + 2) % modes.size],
            modes[(hash + 4) % modes.size]
        )
        return pickedModes.mapIndexed { idx, mode ->
            val modeLevels = getLevelsForMode(mode)
            modeLevels[(hash + idx * 7) % modeLevels.size]
        }
    }
}
