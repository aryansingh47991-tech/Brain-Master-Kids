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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenDark
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SkyPrimaryDark
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange

private data class StoryPage(
    val text: String,
    val artKey: String,
    val hindiAudio: String = text
)

private data class KidsStory(
    val id: String,
    val title: String,
    val category: String,
    val ageLabel: String,
    val isHindi: Boolean,
    val accent: Color,
    val pages: List<StoryPage>,
    val moral: String,
    val quizQuestion: String,
    val quizOptions: List<String>,
    val correctIndex: Int
)

private val OriginalStories = listOf(
    KidsStory(
        id = "story_clever_fox",
        title = "Fuzzy & The Sharing Tree",
        category = "Moral • Animal Story",
        ageLabel = "Age 5–7",
        isHindi = true,
        accent = MeadowGreen,
        pages = listOf(
            StoryPage(
                text = "One sunny morning, Fuzzy the Fox found a magical tree filled with shiny red apples.",
                artKey = "tree",
                hindiAudio = "एक सुनहरी सुबह, फ़ज़ी लोमड़ी को चमकदार लाल सेबों से भरा एक जादुई पेड़ मिला।"
            ),
            StoryPage(
                text = "Bobo the Bunny and Pandi the Panda looked hungry, so Fuzzy happily shared juicy apples with both friends!",
                artKey = "apple",
                hindiAudio = "बोबो खरगोश और पांडी पांडा भूखे थे, इसलिए फ़ज़ी ने खुशी-खुशी दोनों दोस्तों के साथ मीठे सेब बाँटकर खाए!"
            ),
            StoryPage(
                text = "Together they laughed, played under the rainbow sky, and discovered that sharing makes happiness double!",
                artKey = "sun",
                hindiAudio = "तीनों दोस्त इंद्रधनुष के नीचे हँसे और खेले, और समझा कि बाँटकर खाने से खुशी दोगुनी हो जाती है!"
            )
        ),
        moral = "Sharing with friends brings the biggest joy!",
        quizQuestion = "What did Fuzzy do with the shiny red apples?",
        quizOptions = listOf("Shared them with friends", "Hid them away", "Threw them in water"),
        correctIndex = 0
    ),
    KidsStory(
        id = "story_hindi_khargosh",
        title = "बुद्धिमान खरगोश और शेर",
        category = "हिंदी नैतिक कहानी",
        ageLabel = "Age 5–7",
        isHindi = true,
        accent = TangerineOrange,
        pages = listOf(
            StoryPage("एक सुंदर जंगल में एक छोटा-सा चतुर खरगोश रहता था। वह हमेशा सबको प्यार और समझदारी से मदद करता था।", "rabbit"),
            StoryPage("एक दिन जंगल का राजा शेर रास्ता भटक गया। छोटे खरगोश ने शांत मन से सही रास्ता दिखाया।", "lion"),
            StoryPage("शेर बहुत खुश हुआ और दोनों पक्के दोस्त बन गए! बुद्धि और दया से हर मुश्किल हल हो जाती है।", "sun")
        ),
        moral = "सीख: समझदारी और दयालुता सबसे बड़ी ताकत है!",
        quizQuestion = "शेर की मदद किसने की?",
        quizOptions = listOf("चतुर खरगोश ने", "मछली ने", "पतंग ने"),
        correctIndex = 0
    ),
    KidsStory(
        id = "story_space_voyage",
        title = "Leo's Rocket to Saturn",
        category = "Science Adventure",
        ageLabel = "Age 8–10",
        isHindi = true,
        accent = GrapeViolet,
        pages = listOf(
            StoryPage(
                text = "Leo built a sparkling solar-powered rocket in his backyard lab and zoomed past the bright blue Earth!",
                artKey = "rocket",
                hindiAudio = "लियो ने अपनी लैब में एक चमकदार सौर ऊर्जा वाला रॉकेट बनाया और नीली पृथ्वी से अंतरिक्ष की सैर पर निकल पड़ा!"
            ),
            StoryPage(
                text = "He waved at the rusty red dust of Mars and gasped at the giant icy rings spinning around Saturn!",
                artKey = "saturn",
                hindiAudio = "उसने लाल मंगल ग्रह को हाय कहा और शनि ग्रह के चारों ओर घूमते चमकीले छल्ले देखकर दंग रह गया!"
            ),
            StoryPage(
                text = "Looking back at Earth, Leo realized how precious our green-and-blue home planet truly is.",
                artKey = "earth",
                hindiAudio = "पृथ्वी की ओर देखकर लियो को एहसास हुआ कि हमारी हरी-भरी धरती कितनी अनमोल है।"
            )
        ),
        moral = "Curiosity helps us explore the universe and care for our home planet Earth!",
        quizQuestion = "Which ringed planet did Leo admire in space?",
        quizOptions = listOf("Mars", "Saturn", "Earth"),
        correctIndex = 1
    ),
    KidsStory(
        id = "story_hindi_pani",
        title = "नन्हीं बूँद की आकाश यात्रा",
        category = "हिंदी विज्ञान कहानी",
        ageLabel = "Age 8–10",
        isHindi = true,
        accent = SkyPrimary,
        pages = listOf(
            StoryPage("नदी में रहने वाली एक नन्हीं पानी की बूँद सूरज की गर्मी से भाप बनकर आकाश में उड़ चली!", "sun"),
            StoryPage("ऊपर जाकर वह रुई जैसे बादल में मिली और ठंडी हवा चलते ही बारिश बनकर धरती पर लौटी।", "umbrella"),
            StoryPage("पेड़ों और फूलों ने खुशी से पानी पिया। यही प्रकृति का अद्भुत जल-चक्र (Water Cycle) है!", "flower")
        ),
        moral = "सीख: पानी अनमोल है — हमेशा जल बचाएँ!",
        quizQuestion = "सूरज की गर्मी से पानी की बूँद क्या बनकर ऊपर उड़ी?",
        quizOptions = listOf("पत्थर", "भाप (Vapor)", "बर्फ"),
        correctIndex = 1
    )
)

@Composable
fun StoryWorldScreen(
    storiesFinishedCount: Int,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onStoryFinished: () -> Unit,
    onBack: () -> Unit
) {
    var selectedStory by remember { mutableStateOf<KidsStory?>(null) }
    var pageIdx by remember { mutableIntStateOf(0) }
    var showQuiz by remember { mutableStateOf(false) }
    var quizSolved by remember { mutableStateOf(false) }

    BackHandler {
        if (selectedStory != null) {
            voiceEngine.stop()
            selectedStory = null
        } else {
            onBack()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PlayfulIconCircleButton(
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    containerColor = Color.White,
                    iconTint = InkDark,
                    onClick = {
                        if (selectedStory != null) {
                            voiceEngine.stop()
                            selectedStory = null
                        } else {
                            onBack()
                        }
                    }
                )
                Column {
                    Text(
                        text = selectedStory?.title ?: "📖 Story World",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = if (selectedStory == null) "Read-Along Hindi & English Stories • Finished: $storiesFinishedCount" else "${selectedStory!!.category} • ${selectedStory!!.ageLabel}",
                        style = MaterialTheme.typography.labelMedium,
                        color = InkMuted
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            val story = selectedStory
            if (story == null) {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(OriginalStories, key = { it.id }) { item ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(24.dp))
                                .clickable {
                                    soundEngine.playTap()
                                    selectedStory = item
                                    pageIdx = 0
                                    showQuiz = false
                                    quizSolved = false
                                }
                                .testTag("story_card_${item.id}"),
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(2.5.dp, item.accent.copy(alpha = 0.65f)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                CartoonLearningArtwork(
                                    artKey = item.pages.first().artKey,
                                    accentColor = item.accent,
                                    size = 72.dp,
                                    description = item.title
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.title, style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                                    Text("${item.category} • ${item.ageLabel}", style = MaterialTheme.typography.labelMedium, color = item.accent, fontWeight = FontWeight.Bold)
                                    Text(if (item.isHindi) "🇮🇳 हिंदी ऑडियो के साथ पढ़ें" else "🇬🇧 Read-Along Voice Included", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                                }
                            }
                        }
                    }
                }
            } else if (!showQuiz) {
                val page = story.pages[pageIdx.coerceIn(0, story.pages.lastIndex)]
                LaunchedEffect(story.id, pageIdx) {
                    voiceEngine.speakHindi(page.hindiAudio)
                }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        border = BorderStroke(3.dp, story.accent)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Page ${pageIdx + 1} of ${story.pages.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = story.accent,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(12.dp))
                            CartoonLearningArtwork(
                                artKey = page.artKey,
                                accentColor = story.accent,
                                size = 160.dp,
                                description = story.title
                            )
                            Spacer(Modifier.height(14.dp))
                            Text(
                                text = page.text,
                                style = MaterialTheme.typography.titleMedium,
                                color = InkDark,
                                textAlign = TextAlign.Center
                            )
                            Spacer(Modifier.height(14.dp))
                            PlayfulButton(
                                text = "Read Aloud 🔊",
                                icon = Icons.AutoMirrored.Filled.VolumeUp,
                                containerColor = SkyPrimary,
                                shadowColor = SkyPrimaryDark,
                                onClick = { voiceEngine.speakHindi(page.hindiAudio) }
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        PlayfulButton(
                            text = "Prev Page",
                            containerColor = if (pageIdx > 0) BerryPink else Color(0xFFB0BEC5),
                            shadowColor = if (pageIdx > 0) BerryPinkDark else Color(0xFF90A4AE),
                            enabled = pageIdx > 0,
                            modifier = Modifier.weight(1f),
                            onClick = { pageIdx-- }
                        )
                        PlayfulButton(
                            text = if (pageIdx < story.pages.lastIndex) "Next Page →" else "Moral & Quiz 🌟",
                            icon = Icons.AutoMirrored.Filled.ArrowForward,
                            containerColor = MeadowGreen,
                            shadowColor = MeadowGreenDark,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                if (pageIdx < story.pages.lastIndex) pageIdx++ else showQuiz = true
                            }
                        )
                    }
                }
            } else {
                // Moral Lesson + Story Comprehension Quiz
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
                        border = BorderStroke(3.dp, SunshineGold)
                    ) {
                        Column(modifier = Modifier.padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("✨ Moral of the Story", style = MaterialTheme.typography.titleSmall, color = TangerineOrange, fontWeight = FontWeight.ExtraBold)
                            Spacer(Modifier.height(6.dp))
                            Text(story.moral, style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center)
                        }
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(2.5.dp, story.accent)
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("❓ Story Quiz", style = MaterialTheme.typography.labelLarge, color = story.accent, fontWeight = FontWeight.Bold)
                            Text(story.quizQuestion, style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                            story.quizOptions.forEachIndexed { idx, opt ->
                                PlayfulButton(
                                    text = opt,
                                    containerColor = if (quizSolved && idx == story.correctIndex) MeadowGreen else SkyPrimary,
                                    shadowColor = if (quizSolved && idx == story.correctIndex) MeadowGreenDark else SkyPrimaryDark,
                                    modifier = Modifier.fillMaxWidth(),
                                    onClick = {
                                        if (idx == story.correctIndex) {
                                            if (!quizSolved) {
                                                quizSolved = true
                                                onStoryFinished()
                                                voiceEngine.speakHindi("शाबाश! बहुत बढ़िया! आपने कहानी पूरी कर ली और कॉइन्स जीते!")
                                            }
                                        } else {
                                            soundEngine.playWrong()
                                            voiceEngine.speakHindi("कोई बात नहीं! फिर से कोशिश करो!")
                                        }
                                    }
                                )
                            }
                            if (quizSolved) {
                                Text(
                                    text = "🎉 Story Completed! +20 Coins & +30 XP!",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MeadowGreenDark,
                                    fontWeight = FontWeight.ExtraBold,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                PlayfulButton(
                                    text = "Pick Another Story 📚",
                                    containerColor = BerryPink,
                                    shadowColor = BerryPinkDark,
                                    modifier = Modifier.fillMaxWidth(),
                                    onClick = { selectedStory = null }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
