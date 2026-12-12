package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.ui.theme.GrapeDark
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenDark
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SkyPrimaryDark
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineDark
import com.example.ui.theme.TangerineOrange

@Composable
fun ScienceLabScreen(
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onExperimentReward: () -> Unit,
    onOpenLesson: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    // Experiment 1: Primary Color Mixing
    var colorA by remember { mutableStateOf("Red") }
    var colorB by remember { mutableStateOf("Blue") }
    val mixResult = when (setOf(colorA, colorB)) {
        setOf("Red", "Blue") -> Triple("Purple! 💜", GrapeViolet, "Red + Blue makes royal Purple!")
        setOf("Red", "Yellow") -> Triple("Orange! 🧡", TangerineOrange, "Red + Yellow makes bright Orange!")
        setOf("Blue", "Yellow") -> Triple("Green! 💚", MeadowGreen, "Blue + Yellow makes fresh Green!")
        else -> Triple("$colorA!", if (colorA == "Red") BerryPink else if (colorA == "Blue") SkyPrimary else SunshineGold, "Pick two DIFFERENT primary colors to mix a new color!")
    }

    // Experiment 2: Magnet Lab
    var magnetMsg by remember { mutableStateOf("Tap an object to test if a Magnet pulls it!") }

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PlayfulIconCircleButton(Icons.AutoMirrored.Filled.ArrowBack, "Back", Color.White, InkDark, onClick = onBack)
                Column {
                    Text("🔬 Mini Science Lab", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Safe Virtual Experiments • Space • Nature • Body", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }

            // Virtual Color Mixing Lab
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(3.dp, mixResult.second)
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("🎨 Experiment 1: Rainbow Color Mixer", style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Red" to BerryPink, "Blue" to SkyPrimary, "Yellow" to SunshineGold).forEach { (name, col) ->
                            PlayfulButton(
                                text = name,
                                containerColor = col,
                                shadowColor = InkDark.copy(alpha = 0.3f),
                                onClick = {
                                    soundEngine.playMatch()
                                    val prevColor = colorA
                                    colorB = prevColor
                                    colorA = name
                                    val hiName = when (name) {
                                        "Red" -> "लाल"
                                        "Blue" -> "नीला"
                                        else -> "पीला"
                                    }
                                    val hiPrev = when (prevColor) {
                                        "Red" -> "लाल"
                                        "Blue" -> "नीला"
                                        else -> "पीला"
                                    }
                                    val hiMixed = when (setOf(name, prevColor)) {
                                        setOf("Red", "Blue") -> "बैंगनी"
                                        setOf("Red", "Yellow") -> "नारंगी"
                                        setOf("Blue", "Yellow") -> "हरा"
                                        else -> hiName
                                    }
                                    voiceEngine.speakHindi("$hiName और $hiPrev मिलाकर बना $hiMixed रंग!")
                                }
                            )
                        }
                    }
                    Box(
                        modifier = Modifier.size(72.dp).clip(CircleShape).background(mixResult.second),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🧪", style = MaterialTheme.typography.headlineSmall)
                    }
                    Text("$colorA + $colorB = ${mixResult.first}", style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text(mixResult.third, style = MaterialTheme.typography.bodySmall, color = InkMuted, textAlign = TextAlign.Center)
                }
            }

            // Virtual Magnet Lab
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(2.5.dp, BerryPink)
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("🧲 Experiment 2: Magnetic Pull Test", style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    CartoonLearningArtwork("magnet", accentColor = BerryPink, size = 84.dp, description = "Magnet")
                    Text(magnetMsg, style = MaterialTheme.typography.bodyMedium, color = InkDark, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(
                            Triple("🔩 Iron Nail", true, "YES! Iron sticks strongly to a magnet!" to "हाँ! लोहे की कील चुंबक से चिपकती है!"),
                            Triple("🥄 Steel Spoon", true, "YES! Steel contains iron and gets pulled!" to "हाँ! स्टील के चम्मच में लोहा होता है, यह चुंबक से खिंचता है!"),
                            Triple("🪵 Wood Block", false, "NO! Wood is non-magnetic!" to "नहीं! लकड़ी चुंबक से नहीं चिपकती!")
                        ).forEach { (label, sticks, msgPair) ->
                            PlayfulButton(
                                text = label,
                                containerColor = if (sticks) SkyPrimary else TangerineOrange,
                                shadowColor = if (sticks) SkyPrimaryDark else TangerineDark,
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    if (sticks) onExperimentReward() else soundEngine.playTap()
                                    magnetMsg = msgPair.first
                                    voiceEngine.speakHindi(msgPair.second)
                                }
                            )
                        }
                    }
                }
            }

            // Direct Launch to Interactive Science Lessons
            Text("🚀 Explore Full Interactive Science Modules", style = MaterialTheme.typography.titleSmall, color = InkDark, fontWeight = FontWeight.ExtraBold)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PlayfulButton("🪐 Solar System", containerColor = GrapeViolet, shadowColor = GrapeDark, modifier = Modifier.weight(1f), onClick = { onOpenLesson("b_solar_system") })
                PlayfulButton("🫀 Human Body", containerColor = BerryPink, shadowColor = BerryPinkDark, modifier = Modifier.weight(1f), onClick = { onOpenLesson("b_human_body") })
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PlayfulButton("🌿 Plants & Nature", containerColor = MeadowGreen, shadowColor = MeadowGreenDark, modifier = Modifier.weight(1f), onClick = { onOpenLesson("b_plants_nature") })
                PlayfulButton("🔬 Matter & Water", containerColor = SkyPrimary, shadowColor = SkyPrimaryDark, modifier = Modifier.weight(1f), onClick = { onOpenLesson("b_science_kids") })
            }
            Spacer(Modifier.height(14.dp))
        }
    }
}

private data class ExplorerTopic(
    val title: String,
    val badge: String,
    val artKey: String,
    val facts: String,
    val factsHindi: String,
    val quizQ: String,
    val options: List<String>,
    val correctIdx: Int
)

private val WorldExplorerTopics = listOf(
    ExplorerTopic(
        "India's National Symbols 🇮🇳", "India Explorer", "parrot",
        "National Bird: Peacock • National Animal: Bengal Tiger • National Fruit: Mango • National Flower: Lotus!",
        "भारत का राष्ट्रीय पक्षी मोर, राष्ट्रीय पशु बाघ, राष्ट्रीय फल आम और राष्ट्रीय फूल कमल है!",
        "What is the National Fruit of India?", listOf("Apple", "Mango", "Grapes"), 1
    ),
    ExplorerTopic(
        "7 Continents & 5 Oceans 🌍", "Geography", "globe",
        "Asia is the largest continent and the Pacific is the largest & deepest ocean on Earth!",
        "एशिया धरती का सबसे बड़ा महाद्वीप है और प्रशांत महासागर सबसे बड़ा और गहरा महासागर है!",
        "Which is the largest continent on Earth?", listOf("Asia", "Europe", "Australia"), 0
    ),
    ExplorerTopic(
        "Underwater Kingdom 🐠", "Ocean Safari", "fish",
        "Coral reefs are colorful underwater cities home to dolphins, sea turtles, clownfish, and octopuses!",
        "समुद्र के नीचे रंग-बिरंगी मूंगा चट्टानें होती हैं जहाँ डॉल्फ़िन, कछुए, मछलियाँ और ऑक्टोपस रहते हैं!",
        "How do fish breathe underwater?", listOf("With lungs", "With gills", "With wings"), 1
    ),
    ExplorerTopic(
        "Dinosaur Island 🦕", "Prehistoric World", "tree",
        "Dinosaurs lived millions of years ago! Herbivores like Triceratops ate plants, while T-Rex was a giant meat-eater.",
        "डायनासोर लाखों साल पहले धरती पर रहते थे! शाकाहारी डायनासोर पेड़-पौधे खाते थे।",
        "What did plant-eating dinosaurs eat?", listOf("Leaves & Plants", "Rocks", "Ice cream"), 0
    ),
    ExplorerTopic(
        "Space Exploration 🚀", "Galaxy Tour", "rocket",
        "Astronauts travel in rockets beyond Earth's atmosphere! India's Chandrayaan-3 landed safely near the Moon's south pole!",
        "अंतरिक्ष यात्री रॉकेट से अंतरिक्ष में जाते हैं! भारत का चंद्रयान तीन चाँद के दक्षिणी ध्रुव के पास सुरक्षित उतरा!",
        "Where did Chandrayaan-3 land?", listOf("On the Sun", "On the Moon", "On Saturn"), 1
    )
)

@Composable
fun WorldExplorerScreen(
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onQuizCorrect: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    var topicIdx by remember { mutableIntStateOf(0) }
    var solved by remember(topicIdx) { mutableStateOf(false) }
    val topic = WorldExplorerTopics[topicIdx % WorldExplorerTopics.size]

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PlayfulIconCircleButton(Icons.AutoMirrored.Filled.ArrowBack, "Back", Color.White, InkDark, onClick = onBack)
                Column {
                    Text("🌍 World Explorer", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Continents • India • Oceans • Dinosaurs • Space", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(3.dp, MeadowGreen)
            ) {
                Column(modifier = Modifier.padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("${topic.badge} (${topicIdx + 1}/${WorldExplorerTopics.size})", style = MaterialTheme.typography.labelLarge, color = MeadowGreenDark, fontWeight = FontWeight.Bold)
                    CartoonLearningArtwork(topic.artKey, accentColor = SkyPrimary, size = 132.dp, description = topic.title)
                    Text(topic.title, style = MaterialTheme.typography.headlineSmall, color = InkDark, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center)
                    Text(topic.facts, style = MaterialTheme.typography.bodyMedium, color = InkDark, textAlign = TextAlign.Center)
                    PlayfulButton("Listen Fact 🔊", Icons.AutoMirrored.Filled.VolumeUp, SkyPrimary, SkyPrimaryDark, onClick = { voiceEngine.speakHindi(topic.factsHindi) })

                    Surface(shape = RoundedCornerShape(18.dp), color = Color.White, border = BorderStroke(2.dp, SkyPrimary.copy(alpha = 0.4f))) {
                        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("🗺️ Explorer Quiz: ${topic.quizQ}", style = MaterialTheme.typography.titleSmall, color = InkDark, fontWeight = FontWeight.ExtraBold)
                            topic.options.forEachIndexed { idx, opt ->
                                PlayfulButton(
                                    text = opt,
                                    containerColor = if (solved && idx == topic.correctIdx) MeadowGreen else TangerineOrange,
                                    shadowColor = if (solved && idx == topic.correctIdx) MeadowGreenDark else TangerineDark,
                                    modifier = Modifier.fillMaxWidth(),
                                    onClick = {
                                        if (idx == topic.correctIdx) {
                                            if (!solved) {
                                                solved = true
                                                onQuizCorrect()
                                                voiceEngine.speakHindi("शाबाश एक्सप्लोरर! बिल्कुल सही जवाब! आपने पंद्रह कॉइन्स जीते!")
                                            }
                                        } else {
                                            soundEngine.playWrong()
                                            voiceEngine.speakHindi("कोई बात नहीं! फिर से कोशिश करो!")
                                        }
                                    }
                                )
                            }
                        }
                    }

                    PlayfulButton(
                        text = "Explore Next Destination ✈️",
                        containerColor = BerryPink,
                        shadowColor = BerryPinkDark,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { topicIdx = (topicIdx + 1) % WorldExplorerTopics.size }
                    )
                }
            }
            Spacer(Modifier.height(14.dp))
        }
    }
}

@Composable
fun LifeSkillsScreen(
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onSkillMastered: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    var activeLight by remember { mutableIntStateOf(0) } // 0=Red, 1=Yellow, 2=Green
    val lightInfos = listOf(
        Triple("🔴 RED LIGHT — STOP!", BerryPink, "Wait safely on the footpath until cars stop completely!"),
        Triple("🟡 YELLOW LIGHT — WAIT & LOOK!", SunshineGold, "Slow down and look Left, Right, and Left again!"),
        Triple("🟢 GREEN LIGHT — SAFE TO GO!", MeadowGreen, "Cross carefully on the Zebra Crossing holding an adult's hand!")
    )
    var checkedHabits by remember { mutableStateOf(emptySet<Int>()) }
    val habits = listOf(
        "🪥 Brush teeth morning & night (2 minutes!)",
        "🧼 Wash hands with soap before eating",
        "🙏 Say 'Please', 'Thank You' & 'Sorry'",
        "♻️ Put wrappers in the dustbin & save water",
        "🤝 Share toys & help elders kindly"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PlayfulIconCircleButton(Icons.AutoMirrored.Filled.ArrowBack, "Back", Color.White, InkDark, onClick = onBack)
                Column {
                    Text("🚦 Life Skills Academy", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Road Safety • Hygiene • Good Manners • Eco Care", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }

            // Interactive Traffic Light Trainer
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(3.dp, lightInfos[activeLight].second)
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("🚦 Tap Each Traffic Light!", style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Row(
                        modifier = Modifier.clip(RoundedCornerShape(22.dp)).background(Color(0xFF263238)).padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        listOf(Color(0xFFFF3D5A), SunshineYellow, MeadowGreen).forEachIndexed { idx, col ->
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(if (activeLight == idx) col else col.copy(alpha = 0.25f))
                                    .clickable {
                                        soundEngine.playMatch()
                                        activeLight = idx
                                        val hindiLightVoice = when (idx) {
                                            0 -> "लाल बत्ती का मतलब रुकना है! फुटपाथ पर सुरक्षित इंतज़ार करो!"
                                            1 -> "पीली बत्ती का मतलब धीरे हो जाओ और दाएँ-बाएँ देखो!"
                                            else -> "हरी बत्ती का मतलब चलना सुरक्षित है! ज़ेब्रा क्रॉसिंग से सड़क पार करो!"
                                        }
                                        voiceEngine.speakHindi(hindiLightVoice)
                                    }
                            )
                        }
                    }
                    Text(lightInfos[activeLight].first, style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text(lightInfos[activeLight].third, style = MaterialTheme.typography.bodyMedium, color = InkMuted, textAlign = TextAlign.Center)
                }
            }

            // Good Habits & Manners Checklist
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(2.5.dp, MeadowGreen)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🌟 Daily Super Kid Habits (${checkedHabits.size}/${habits.size})", style = MaterialTheme.typography.titleMedium, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    habits.forEachIndexed { idx, habit ->
                        val done = idx in checkedHabits
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable {
                                    soundEngine.playCorrect()
                                    val next = if (done) checkedHabits - idx else checkedHabits + idx
                                    checkedHabits = next
                                    if (next.size == habits.size) {
                                        onSkillMastered()
                                        voiceEngine.speakHindi("वाह! शाबाश! आपने सभी पाँच अच्छी आदतें पूरी कर लीं!")
                                    }
                                },
                            shape = RoundedCornerShape(14.dp),
                            color = if (done) Color(0xFFE8F5E9) else Color(0xFFF5F7FA),
                            border = BorderStroke(1.5.dp, if (done) MeadowGreen else Color(0xFFCFD8DC))
                        ) {
                            Text(
                                text = if (done) "✅ $habit" else "⬜ $habit",
                                modifier = Modifier.padding(12.dp),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = InkDark
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
        }
    }
}
