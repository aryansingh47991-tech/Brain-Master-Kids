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
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.sp
import com.example.data.LearningCatalog
import com.example.model.AppLanguageMode
import com.example.model.LearningSubject
import com.example.model.PlayerProgress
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
import com.example.ui.theme.TangerineDark
import com.example.ui.theme.TangerineOrange

@Composable
fun ParentDashboardScreen(
    progress: PlayerProgress,
    onToggleSound: () -> Unit,
    onToggleMusic: () -> Unit,
    onToggleVoice: () -> Unit,
    onSetLanguageMode: (AppLanguageMode) -> Unit,
    onSetScreenTimeLimit: (Int) -> Unit,
    onUpdatePin: (String) -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    var unlocked by remember { mutableStateOf(false) }
    var enteredPin by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf<String?>(null) }
    var showChangePinDialog by remember { mutableStateOf(false) }
    var newPinInput by remember { mutableStateOf("") }
    var showResetDialog by remember { mutableStateOf(false) }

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
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PlayfulIconCircleButton(Icons.AutoMirrored.Filled.ArrowBack, "Back", Color.White, InkDark, testTag = "parent_back", onClick = onBack)
                Column {
                    Text("👨‍👩‍👧 Parent Dashboard", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                    Text("Progress Reports • Screen Time • Audio & Language", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                }
            }

            if (!unlocked) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = CreamCard),
                    border = BorderStroke(3.dp, GrapeViolet)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Default.Lock, contentDescription = "Parent PIN Lock", tint = GrapeViolet, modifier = Modifier.size(44.dp))
                        Text("Enter 4-Digit Parent PIN", style = MaterialTheme.typography.titleLarge, color = InkDark, fontWeight = FontWeight.ExtraBold)
                        Text(
                            text = "Default PIN is 1234. Note: This local PIN is a basic device-level safeguard, not strong account security.",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted,
                            textAlign = TextAlign.Center
                        )

                        // PIN dots
                        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                            for (i in 0 until 4) {
                                Box(
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clip(CircleShape)
                                        .background(if (i < enteredPin.length) GrapeViolet else Color(0xFFD8DEE9))
                                )
                            }
                        }

                        if (pinError != null) {
                            Text(pinError!!, color = BerryPink, fontWeight = FontWeight.Bold)
                        }

                        // Numeric keypad
                        val rows = listOf(listOf("1", "2", "3"), listOf("4", "5", "6"), listOf("7", "8", "9"), listOf("C", "0", "⌫"))
                        rows.forEach { row ->
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth(0.85f)) {
                                row.forEach { key ->
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(54.dp)
                                            .clip(RoundedCornerShape(16.dp))
                                            .clickable {
                                                pinError = null
                                                when (key) {
                                                    "C" -> enteredPin = ""
                                                    "⌫" -> if (enteredPin.isNotEmpty()) enteredPin = enteredPin.dropLast(1)
                                                    else -> if (enteredPin.length < 4) {
                                                        val next = enteredPin + key
                                                        enteredPin = next
                                                        if (next.length == 4) {
                                                            if (next == progress.parentPin) {
                                                                unlocked = true
                                                            } else {
                                                                pinError = "Incorrect PIN. Try again (default: 1234)."
                                                                enteredPin = ""
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            .testTag("pin_key_$key"),
                                        shape = RoundedCornerShape(16.dp),
                                        color = Color.White,
                                        border = BorderStroke(2.dp, GrapeViolet.copy(alpha = 0.4f))
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(key, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = InkDark)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                // UNLOCKED PARENT ANALYTICS & CONTROLS
                val totalMinutes = progress.learningSecondsTotal / 60L
                val remSeconds = progress.learningSecondsTotal % 60L

                // Summary KPI Row
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ParentStatCard("Lessons", "${progress.completedLessonIds.size}/${LearningCatalog.allLessons.size}", SkyPrimary, Modifier.weight(1f))
                    ParentStatCard("Avg Quiz", "${progress.averageQuizScore}%", MeadowGreen, Modifier.weight(1f))
                    ParentStatCard("Time", "${totalMinutes}m ${remSeconds}s", TangerineOrange, Modifier.weight(1f))
                }

                // Strong & Weak Subjects Breakdown
                val subjectStats = LearningSubject.entries.map { subj ->
                    val correct = progress.subjectCorrect[subj.name] ?: 0
                    val attempts = progress.subjectAttempts[subj.name] ?: 0
                    val pct = if (attempts > 0) (correct * 100 / attempts) else 0
                    Triple(subj, pct, attempts)
                }
                val attempted = subjectStats.filter { it.third > 0 }
                val strongest = attempted.maxByOrNull { it.second }
                val needsPractice = attempted.minByOrNull { it.second }

                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(2.dp, SkyPrimary.copy(alpha = 0.5f))) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("📊 Subject Mastery & Focus Areas", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = InkDark)
                        if (strongest != null && needsPractice != null) {
                            Text("💪 Strongest: ${strongest.first.emoji} ${strongest.first.label} (${strongest.second}%)", color = MeadowGreenDark, fontWeight = FontWeight.Bold)
                            Text("🎯 Needs Practice: ${needsPractice.first.emoji} ${needsPractice.first.label} (${needsPractice.second}%)", color = BerryPinkDark, fontWeight = FontWeight.Bold)
                        } else {
                            Text("Complete a few lessons to see Strong & Practice subjects!", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                        }
                        subjectStats.forEach { (subj, pct, att) ->
                            Column {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("${subj.emoji} ${subj.label}", fontWeight = FontWeight.Bold, color = InkDark)
                                    Text(if (att > 0) "$pct% ($att Qs)" else "Not started", style = MaterialTheme.typography.labelMedium, color = InkMuted)
                                }
                                LinearProgressIndicator(
                                    progress = { pct / 100f },
                                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                                    color = subj.color,
                                    trackColor = Color(0xFFECEFF1)
                                )
                            }
                        }
                    }
                }

                // Daily Learning Activity Chart
                val recentDays = progress.dailyLearningCounts.entries.sortedBy { it.key }.takeLast(7)
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(2.dp, MeadowGreen.copy(alpha = 0.5f))) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("📅 Daily Learning Activity", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = InkDark)
                        if (recentDays.isEmpty()) {
                            Text("No learning sessions recorded yet today.", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                        } else {
                            val maxVal = (recentDays.maxOfOrNull { it.value } ?: 1).coerceAtLeast(1)
                            Row(modifier = Modifier.fillMaxWidth().height(110.dp), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.Bottom) {
                                recentDays.forEach { (day, count) ->
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text("$count", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = InkDark)
                                        Box(
                                            modifier = Modifier
                                                .size(width = 28.dp, height = ((count.toFloat() / maxVal) * 68f).coerceAtLeast(14f).dp)
                                                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                                .background(SkyPrimary)
                                        )
                                        Text(day.takeLast(5), style = MaterialTheme.typography.labelSmall, color = InkMuted)
                                    }
                                }
                            }
                        }
                    }
                }

                // Parent Controls: Language, Screen-Time Reminder, Audio, PIN, Reset
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = CreamCard), border = BorderStroke(2.dp, GrapeViolet.copy(alpha = 0.5f))) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("⚙️ Parent Controls & Safety", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = InkDark)

                        // Language preference
                        Text("Language Mode:", fontWeight = FontWeight.Bold, color = InkDark)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            AppLanguageMode.entries.forEach { mode ->
                                Surface(
                                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).clickable { onSetLanguageMode(mode) },
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (progress.languageMode == mode) SkyPrimary else Color.White
                                ) {
                                    Text("${mode.badge} ${mode.label}", modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp), textAlign = TextAlign.Center, style = MaterialTheme.typography.labelSmall, color = if (progress.languageMode == mode) Color.White else InkDark, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        // Screen-Time Reminder
                        Text("Daily Screen-Time Reminder: ${progress.screenTimeLimitMinutes} mins", fontWeight = FontWeight.Bold, color = InkDark)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(15, 30, 45, 60).forEach { mins ->
                                Surface(
                                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).clickable { onSetScreenTimeLimit(mins) },
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (progress.screenTimeLimitMinutes == mins) MeadowGreen else Color.White
                                ) {
                                    Text("${mins}m", modifier = Modifier.padding(vertical = 8.dp), textAlign = TextAlign.Center, color = if (progress.screenTimeLimitMinutes == mins) Color.White else InkDark, fontWeight = FontWeight.ExtraBold)
                                }
                            }
                        }

                        // Audio toggles
                        ParentToggleRow("🔊 Sound Effects", progress.soundEnabled, onToggleSound)
                        ParentToggleRow("🎵 Background Music", progress.musicEnabled, onToggleMusic)
                        ParentToggleRow("🗣️ Voice Learning (Hindi & English)", progress.voiceEnabled, onToggleVoice)

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            PlayfulButton("Change PIN 🔑", containerColor = GrapeViolet, shadowColor = GrapeDark, modifier = Modifier.weight(1f), onClick = { newPinInput = ""; showChangePinDialog = true })
                            PlayfulButton("Reset Data ⚠️", containerColor = BerryPink, shadowColor = BerryPinkDark, modifier = Modifier.weight(1f), onClick = { showResetDialog = true })
                        }
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
        }

        if (showChangePinDialog) {
            AlertDialog(
                onDismissRequest = { showChangePinDialog = false },
                title = { Text("Change 4-Digit Parent PIN") },
                text = {
                    OutlinedTextField(
                        value = newPinInput,
                        onValueChange = { if (it.length <= 4 && it.all(Char::isDigit)) newPinInput = it },
                        label = { Text("New 4-digit PIN") },
                        singleLine = true
                    )
                },
                confirmButton = {
                    TextButton(
                        enabled = newPinInput.length == 4,
                        onClick = {
                            onUpdatePin(newPinInput)
                            showChangePinDialog = false
                        }
                    ) { Text("Save PIN") }
                },
                dismissButton = { TextButton(onClick = { showChangePinDialog = false }) { Text("Cancel") } }
            )
        }

        if (showResetDialog) {
            AlertDialog(
                onDismissRequest = { showResetDialog = false },
                title = { Text("Reset All Learning & Game Progress?") },
                text = { Text("This clears stars, coins, completed lessons, and puzzle unlocks on this device. This cannot be undone.") },
                confirmButton = {
                    TextButton(onClick = {
                        onResetProgress()
                        showResetDialog = false
                    }) { Text("Reset Everything", color = BerryPink) }
                },
                dismissButton = { TextButton(onClick = { showResetDialog = false }) { Text("Cancel") } }
            )
        }
    }
}

@Composable
private fun ParentStatCard(label: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(2.dp, color)) {
        Column(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = color)
            Text(label, style = MaterialTheme.typography.labelSmall, color = InkMuted)
        }
    }
}

@Composable
private fun ParentToggleRow(label: String, checked: Boolean, onToggle: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = InkDark)
        Switch(checked = checked, onCheckedChange = { onToggle() })
    }
}
