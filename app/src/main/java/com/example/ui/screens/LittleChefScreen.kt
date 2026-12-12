package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.audio.SoundEngine
import com.example.audio.VoiceEngine
import com.example.ui.components.CartoonLearningArtwork
import com.example.ui.components.LearningCategoryBackdrop
import com.example.ui.components.PlayfulButton
import com.example.ui.components.PlayfulIconCircleButton
import com.example.ui.theme.BerryPink
import com.example.ui.theme.BerryPinkDark
import com.example.ui.theme.CreamCard
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenDark
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SkyPrimaryDark
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.TangerineDark
import com.example.ui.theme.TangerineOrange

private data class ChefRecipe(
    val title: String,
    val emoji: String,
    val ingredients: List<Pair<String, String>>, // name to artKey
    val healthFact: String
)

private val SafeRecipes = listOf(
    ChefRecipe(
        title = "Rainbow Fruit Salad",
        emoji = "🥗",
        ingredients = listOf("Apple" to "apple", "Mango" to "mango", "Grapes" to "grapes"),
        healthFact = "Colorful fruits are packed with Vitamins that keep you strong & energetic!"
    ),
    ChefRecipe(
        title = "Sunny Banana Smoothie",
        emoji = "🥤",
        ingredients = listOf("Banana" to "banana", "Orange" to "orange", "Watermelon" to "watermelon"),
        healthFact = "Bananas give instant energy for sports and brain puzzles!"
    ),
    ChefRecipe(
        title = "Crunchy Veggie Bowl",
        emoji = "🥕",
        ingredients = listOf("Carrot" to "carrot", "Tomato" to "tomato", "Leafy Greens" to "leaf"),
        healthFact = "Carrots help keep your eyes sharp and healthy!"
    )
)

@Composable
fun LittleChefScreen(
    recipesCookedCount: Int,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onRecipeCompleted: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    var step by remember { mutableIntStateOf(0) } // 0=Wash Hands, 1=Pick Recipe, 2=Wash, 3=Cut, 4=Mix, 5=Serve!
    var selectedRecipe by remember { mutableStateOf(SafeRecipes.first()) }
    var actionCount by remember { mutableIntStateOf(0) }

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 740.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PlayfulIconCircleButton(
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    containerColor = Color.White,
                    iconTint = InkDark,
                    onClick = onBack
                )
                Column {
                    Text("👨‍🍳 Little Chef – Healthy Kitchen", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Safe Virtual No-Fire Snacks • Dishes Made: $recipesCookedCount", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }

            LinearProgressIndicator(
                progress = { (step + 1) / 6f },
                modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)),
                color = MeadowGreen,
                trackColor = Color.White
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(3.dp, MeadowGreen)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    when (step) {
                        0 -> {
                            Text("🧼 Step 1: Kitchen Hygiene First!", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                            CartoonLearningArtwork("hand", accentColor = SkyPrimary, size = 140.dp, description = "Wash hands")
                            Text("Always wash your hands with soap & clean water before touching food!", textAlign = TextAlign.Center, color = InkMuted)
                            PlayfulButton(
                                text = "Wash Hands! 🫧 ($actionCount/3)",
                                containerColor = SkyPrimary,
                                shadowColor = SkyPrimaryDark,
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "chef_wash_hands",
                                onClick = {
                                    soundEngine.playMatch()
                                    actionCount++
                                    if (actionCount >= 3) {
                                        actionCount = 0
                                        step = 1
                                        voiceEngine.speakHindi("हाथ बिल्कुल साफ़ हो गए! अब एक हेल्दी रेसिपी चुनें!")
                                    }
                                }
                            )
                        }
                        1 -> {
                            Text("🥗 Step 2: Choose Your Healthy Recipe!", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                            SafeRecipes.forEach { rec ->
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(18.dp))
                                        .clickable {
                                            soundEngine.playTap()
                                            selectedRecipe = rec
                                            actionCount = 0
                                            step = 2
                                            voiceEngine.speakHindi("चलो हेल्दी नाश्ता बनाते हैं! पहले ताज़ी चीज़ें साफ़ पानी से धो लो!")
                                        },
                                    shape = RoundedCornerShape(18.dp),
                                    color = Color.White,
                                    border = BorderStroke(2.dp, MeadowGreen)
                                ) {
                                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                        CartoonLearningArtwork(rec.ingredients.first().second, accentColor = MeadowGreen, size = 56.dp, description = rec.title)
                                        Column {
                                            Text("${rec.emoji} ${rec.title}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = InkDark)
                                            Text(rec.ingredients.joinToString(" • ") { it.first }, style = MaterialTheme.typography.bodySmall, color = InkMuted)
                                        }
                                    }
                                }
                            }
                        }
                        2 -> {
                            val ing = selectedRecipe.ingredients[actionCount.coerceIn(0, 2)]
                            Text("💧 Step 3: Wash Fresh ${ing.first}!", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                            CartoonLearningArtwork(ing.second, accentColor = SkyPrimary, size = 148.dp, description = ing.first)
                            PlayfulButton(
                                text = "Splash Clean Water 💧 (${actionCount + 1}/3)",
                                containerColor = SkyPrimary,
                                shadowColor = SkyPrimaryDark,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = {
                                    soundEngine.playMatch()
                                    actionCount++
                                    if (actionCount >= 3) {
                                        actionCount = 0
                                        step = 3
                                        voiceEngine.speakHindi("बहुत बढ़िया! सब साफ़ धुल गया! अब इन्हें छोटे टुकड़ों में काटो!")
                                    }
                                }
                            )
                        }
                        3 -> {
                            val ing = selectedRecipe.ingredients[actionCount.coerceIn(0, 2)]
                            Text("✨ Step 4: Virtual Slice ${ing.first}!", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                            CartoonLearningArtwork(ing.second, accentColor = TangerineOrange, size = 148.dp, description = ing.first)
                            PlayfulButton(
                                text = "Tap to Prepare Pieces (${actionCount + 1}/3)",
                                containerColor = TangerineOrange,
                                shadowColor = TangerineDark,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = {
                                    soundEngine.playCorrect()
                                    actionCount++
                                    if (actionCount >= 3) {
                                        actionCount = 0
                                        step = 4
                                        voiceEngine.speakHindi("शाबाश! अब सबको कटोरी में अच्छे से मिलाओ!")
                                    }
                                }
                            )
                        }
                        4 -> {
                            Text("🥣 Step 5: Mix ${selectedRecipe.title}!", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                selectedRecipe.ingredients.forEach { (name, key) ->
                                    CartoonLearningArtwork(key, accentColor = BerryPink, size = 84.dp, description = name)
                                }
                            }
                            PlayfulButton(
                                text = "Stir & Mix! 🥄 ($actionCount/3)",
                                containerColor = BerryPink,
                                shadowColor = BerryPinkDark,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = {
                                    soundEngine.playFlip()
                                    actionCount++
                                    if (actionCount >= 3) {
                                        step = 5
                                        onRecipeCompleted()
                                        voiceEngine.speakHindi("वाह, बहुत स्वादिष्ट! आपका हेल्दी नाश्ता तैयार है! आपने शेफ कॉइन्स जीते!")
                                    }
                                }
                            )
                        }
                        else -> {
                            Text("🎉 Chef Masterpiece Ready!", style = MaterialTheme.typography.headlineSmall, color = MeadowGreenDark, fontWeight = FontWeight.ExtraBold)
                            Text("${selectedRecipe.emoji} ${selectedRecipe.title}", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                            CartoonLearningArtwork(selectedRecipe.ingredients.first().second, accentColor = SunshineGold, size = 140.dp, description = selectedRecipe.title)
                            Surface(shape = RoundedCornerShape(16.dp), color = Color(0xFFE8F5E9)) {
                                Text(
                                    text = "💚 Healthy Tip: ${selectedRecipe.healthFact}",
                                    modifier = Modifier.padding(14.dp),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkDark,
                                    textAlign = TextAlign.Center
                                )
                            }
                            Text("+20 Coins 🪙 & +25 Chef XP!", style = MaterialTheme.typography.titleSmall, color = TangerineDark, fontWeight = FontWeight.ExtraBold)
                            PlayfulButton(
                                text = "Cook Another Healthy Snack! 👨‍🍳",
                                containerColor = MeadowGreen,
                                shadowColor = MeadowGreenDark,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = {
                                    step = 0
                                    actionCount = 0
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
