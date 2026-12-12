package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.LearningCatalog
import com.example.data.LittleLearnersCatalog
import com.example.data.SmartLearnersCatalog
import com.example.model.AgeGroup
import com.example.model.LearningLesson
import com.example.model.LearningSubject
import com.example.model.PlayerProgress
import com.example.model.Screen
import com.example.ui.components.AnimatedTeacherCharacter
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LearningHomeScreen(
    progress: PlayerProgress,
    isDailyLearningDone: Boolean,
    onSelectAgeGroup: (AgeGroup) -> Unit,
    onStartDailyLearning: () -> Unit,
    onOpenScreen: (Screen) -> Unit,
    onToggleVoice: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val littleDone = LittleLearnersCatalog.lessons.count { it.id in progress.completedLessonIds }
    val smartDone = SmartLearnersCatalog.lessons.count { it.id in progress.completedLessonIds }
    val dailyLesson = remember { LearningCatalog.getDailyLearningLesson() }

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
                .padding(horizontal = 18.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PlayfulIconCircleButton(
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back Home",
                    containerColor = Color.White,
                    iconTint = InkDark,
                    testTag = "learning_home_back",
                    onClick = onBack
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "🌈 MY LEARNING WORLD",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Hindi & English Interactive Learning • ${progress.xpPoints} XP",
                        style = MaterialTheme.typography.labelMedium,
                        color = InkMuted
                    )
                }
                PlayfulIconCircleButton(
                    icon = if (progress.voiceEnabled) Icons.AutoMirrored.Filled.VolumeUp else Icons.AutoMirrored.Filled.VolumeOff,
                    contentDescription = "Voice toggle",
                    containerColor = if (progress.voiceEnabled) MeadowGreen else Color(0xFFB0BEC5),
                    iconTint = Color.White,
                    onClick = onToggleVoice
                )
            }

            // Friendly Animated Teacher Welcome Banner
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(3.dp, SkyPrimary.copy(alpha = 0.45f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AnimatedTeacherCharacter(size = 76.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Namaste & Hello, Super Learner! ✨",
                            style = MaterialTheme.typography.titleMedium,
                            color = InkDark,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Pick your age group, explore Creative Studios, or take today's challenge!",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted
                        )
                    }
                }
            }

            // TWO HUGE ANIMATED AGE GROUP CARDS
            AgeGroupBigCard(
                ageGroup = AgeGroup.LITTLE_LEARNERS,
                completedCount = littleDone,
                totalCount = LittleLearnersCatalog.lessons.size,
                artKey = "apple",
                testTag = "age_group_little_learners",
                onClick = { onSelectAgeGroup(AgeGroup.LITTLE_LEARNERS) }
            )

            AgeGroupBigCard(
                ageGroup = AgeGroup.SMART_LEARNERS,
                completedCount = smartDone,
                totalCount = SmartLearnersCatalog.lessons.size,
                artKey = "saturn",
                testTag = "age_group_smart_learners",
                onClick = { onSelectAgeGroup(AgeGroup.SMART_LEARNERS) }
            )

            // Daily Learning Challenge Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .clickable { onStartDailyLearning() }
                    .testTag("daily_learning_card"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
                border = BorderStroke(3.dp, SunshineGold)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CartoonLearningArtwork(
                        artKey = dailyLesson.artKey,
                        accentColor = SunshineGold,
                        size = 64.dp,
                        description = dailyLesson.title
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isDailyLearningDone) "✅ Daily Learning Complete!" else "🌟 Daily Learning Challenge",
                            style = MaterialTheme.typography.titleSmall,
                            color = TangerineDark,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "${dailyLesson.iconEmoji} ${dailyLesson.title}",
                            style = MaterialTheme.typography.titleMedium,
                            color = InkDark,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = if (isDailyLearningDone) "Great work! Play again anytime!" else "Complete today for +30 Bonus Coins 🪙!",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted
                        )
                    }
                }
            }

            // Quick Super App Academies & Studios Grid
            Text(
                text = "✨ Interactive Studios & Academies",
                style = MaterialTheme.typography.titleMedium,
                color = InkDark,
                fontWeight = FontWeight.ExtraBold
            )

            val quickTiles = listOf(
                Triple("🎨 Drawing & Tracing", BerryPink, Screen.DrawingStudio),
                Triple("🎹 Music Piano Studio", GrapeViolet, Screen.MusicStudio),
                Triple("📖 Story World", TangerineOrange, Screen.StoryWorld),
                Triple("👨‍🍳 Little Chef", MeadowGreen, Screen.LittleChef),
                Triple("🔬 Mini Science Lab", SkyPrimary, Screen.ScienceLab),
                Triple("🌍 World Explorer", MeadowGreenDark, Screen.WorldExplorer),
                Triple("💻 Coding World", GrapeDark, Screen.CodingWorld),
                Triple("🚦 Life Skills", BerryPinkDark, Screen.LifeSkills),
                Triple("💰 Smart Money ₹", SunshineGold, Screen.SmartMoney),
                Triple("🧠 Smart Revision", SkyPrimaryDark, Screen.SmartRevision)
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                maxItemsInEachRow = 2
            ) {
                quickTiles.forEach { (label, color, targetScreen) ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth(0.47f)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenScreen(targetScreen) },
                        shape = RoundedCornerShape(18.dp),
                        color = Color.White,
                        border = BorderStroke(2.dp, color.copy(alpha = 0.65f)),
                        shadowElevation = 4.dp
                    ) {
                        Text(
                            text = label,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
                            style = MaterialTheme.typography.titleSmall,
                            color = InkDark,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Certificates & Parent Dashboard Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PlayfulButton(
                    text = "Certificates 🏆",
                    icon = Icons.Default.EmojiEvents,
                    containerColor = SunshineGold,
                    shadowColor = TangerineDark,
                    modifier = Modifier.weight(1f),
                    testTag = "open_certificates_button",
                    onClick = { onOpenScreen(Screen.Certificates) }
                )
                PlayfulButton(
                    text = "Parents 🔒",
                    icon = Icons.Default.Shield,
                    containerColor = GrapeViolet,
                    shadowColor = GrapeDark,
                    modifier = Modifier.weight(1f),
                    testTag = "open_parent_dashboard_button",
                    onClick = { onOpenScreen(Screen.ParentDashboard) }
                )
            }

            Spacer(Modifier.height(14.dp))
        }
    }
}

@Composable
private fun AgeGroupBigCard(
    ageGroup: AgeGroup,
    completedCount: Int,
    totalCount: Int,
    artKey: String,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .clickable { onClick() }
            .testTag(testTag),
        shape = RoundedCornerShape(28.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(ageGroup.primaryColor, ageGroup.secondaryColor)))
                .padding(18.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                CartoonLearningArtwork(
                    artKey = artKey,
                    accentColor = ageGroup.primaryColor,
                    size = 82.dp,
                    description = ageGroup.title
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${ageGroup.emoji} ${ageGroup.badgeTitle}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = ageGroup.tagline,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.94f)
                    )
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White.copy(alpha = 0.24f)
                    ) {
                        Text(
                            text = "⭐ $completedCount / $totalCount Lessons Done  •  TAP TO EXPLORE →",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AgeGroupDashboardScreen(
    ageGroup: AgeGroup,
    progress: PlayerProgress,
    onOpenLesson: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    var selectedSubject by remember { mutableStateOf<LearningSubject?>(null) }
    val allLessons = remember(ageGroup) { LearningCatalog.getLessonsForAgeGroup(ageGroup) }
    val filteredLessons = remember(allLessons, selectedSubject) {
        if (selectedSubject == null) allLessons else allLessons.filter { it.subject == selectedSubject }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop(ageGroup = ageGroup, subject = selectedSubject)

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
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PlayfulIconCircleButton(
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    containerColor = Color.White,
                    iconTint = InkDark,
                    testTag = "age_dashboard_back",
                    onClick = onBack
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${ageGroup.emoji} ${ageGroup.badgeTitle}",
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "${allLessons.count { it.id in progress.completedLessonIds }} of ${allLessons.size} lessons mastered!",
                        style = MaterialTheme.typography.labelMedium,
                        color = InkMuted
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            // Subject filter chips
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    SubjectChip(
                        label = "🌈 All",
                        selected = selectedSubject == null,
                        color = ageGroup.primaryColor,
                        onClick = { selectedSubject = null }
                    )
                }
                items(LearningSubject.entries) { subj ->
                    SubjectChip(
                        label = "${subj.emoji} ${subj.label}",
                        selected = selectedSubject == subj,
                        color = subj.color,
                        onClick = { selectedSubject = subj }
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(filteredLessons, key = { it.id }) { lesson ->
                    LessonListItemCard(
                        lesson = lesson,
                        isUnlocked = lesson.id in progress.unlockedLessonIds || lesson.orderIndex <= 4,
                        stars = progress.lessonStars[lesson.id] ?: 0,
                        bestScore = progress.lessonScores[lesson.id],
                        onClick = { onOpenLesson(lesson.id) }
                    )
                }
                item { Spacer(Modifier.height(14.dp)) }
            }
        }
    }
}

@Composable
private fun SubjectChip(
    label: String,
    selected: Boolean,
    color: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        color = if (selected) color else Color.White,
        border = BorderStroke(2.dp, color.copy(alpha = 0.6f))
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) Color.White else InkDark,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

@Composable
private fun LessonListItemCard(
    lesson: LearningLesson,
    isUnlocked: Boolean,
    stars: Int,
    bestScore: Int?,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable(enabled = isUnlocked) { onClick() }
            .testTag("lesson_card_${lesson.id}"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlocked) Color.White else Color(0xFFF0F4F8)
        ),
        border = BorderStroke(
            2.5.dp,
            if (stars > 0) MeadowGreen else if (isUnlocked) lesson.accentColor.copy(alpha = 0.6f) else Color(0xFFCFD8DC)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isUnlocked) 5.dp else 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CartoonLearningArtwork(
                artKey = lesson.artKey,
                accentColor = lesson.accentColor,
                size = 68.dp,
                description = lesson.title
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${lesson.orderIndex}. ${lesson.title}",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (isUnlocked) InkDark else InkMuted,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = lesson.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = InkMuted,
                    maxLines = 2
                )
                Spacer(Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (isUnlocked) {
                        for (i in 1..3) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = if (i <= stars) SunshineGold else Color(0xFFE0E0E0),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        if (bestScore != null) {
                            Text(
                                text = "• Best $bestScore%",
                                style = MaterialTheme.typography.labelMedium,
                                color = MeadowGreenDark,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Locked",
                            tint = InkMuted,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Finish previous lesson to unlock!",
                            style = MaterialTheme.typography.labelSmall,
                            color = InkMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CertificatesScreen(
    progress: PlayerProgress,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val certificates = remember(progress) { LearningCatalog.getCertificates(progress) }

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
                    onClick = onBack
                )
                Column {
                    Text(
                        text = "🏆 Learning Certificates",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "${certificates.count { it.isUnlocked }} of ${certificates.size} unlocked!",
                        style = MaterialTheme.typography.labelMedium,
                        color = InkMuted
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(certificates, key = { it.id }) { cert ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(26.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (cert.isUnlocked) Color(0xFFFFFDE7) else Color(0xFFF5F7FA)
                        ),
                        border = BorderStroke(
                            width = if (cert.isUnlocked) 4.dp else 2.dp,
                            color = if (cert.isUnlocked) SunshineGold else Color(0xFFCFD8DC)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (cert.isUnlocked) 8.dp else 2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = if (cert.isUnlocked) "🏅 CERTIFICATE OF ACHIEVEMENT 🏅" else "🔒 LOCKED CERTIFICATE",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (cert.isUnlocked) TangerineDark else InkMuted,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "${cert.emoji} ${cert.title}",
                                style = MaterialTheme.typography.headlineSmall,
                                color = InkDark,
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = cert.subtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = InkMuted,
                                textAlign = TextAlign.Center
                            )
                            Spacer(Modifier.height(10.dp))
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (cert.isUnlocked) MeadowGreen else Color(0xFFE0E0E0)
                            ) {
                                Text(
                                    text = if (cert.isUnlocked) "✨ Awarded to Brain Master Super Kid!" else cert.requirementText,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (cert.isUnlocked) Color.White else InkDark,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(12.dp)) }
            }
        }
    }
}
