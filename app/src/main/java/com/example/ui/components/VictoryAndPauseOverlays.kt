package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MascotAccessory
import com.example.model.MascotCharacter
import com.example.model.MascotMood
import com.example.model.VictoryResult
import com.example.ui.theme.BerryPink
import com.example.ui.theme.CardWhite
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeDark
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenDark
import com.example.ui.theme.MeadowPale
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SkyPrimaryDark
import com.example.ui.theme.SunshinePale
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineDark
import com.example.ui.theme.TangerineOrange
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun VictoryOverlay(
    result: VictoryResult,
    selectedMascot: MascotCharacter,
    equippedAccessory: MascotAccessory,
    onNextAction: () -> Unit,
    onReplay: () -> Unit,
    onBackToMap: () -> Unit
) {
    val cardScale = remember { Animatable(0.75f) }
    val star1Scale = remember { Animatable(0f) }
    val star2Scale = remember { Animatable(0f) }
    val star3Scale = remember { Animatable(0f) }
    var showUnlockBanner by remember(result) { mutableStateOf(false) }

    LaunchedEffect(result) {
        cardScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        delay(120)
        if (result.starsEarned >= 1) {
            star1Scale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        }
        delay(160)
        if (result.starsEarned >= 2) {
            star2Scale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        }
        delay(160)
        if (result.starsEarned >= 3) {
            star3Scale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        }
        if (result.newlyUnlockedLevelId != null) {
            delay(180)
            showUnlockBanner = true
        }
    }

    val mascotMood = if (result.newlyUnlockedLevelId != null) MascotMood.LEVEL_UNLOCKED else MascotMood.SOLVED

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepNavy.copy(alpha = 0.62f)),
        contentAlignment = Alignment.Center
    ) {
        ConfettiCelebrationLayer()

        Surface(
            shape = RoundedCornerShape(34.dp),
            color = CardWhite,
            shadowElevation = 14.dp,
            modifier = Modifier
                .padding(20.dp)
                .widthIn(max = 430.dp)
                .fillMaxWidth()
                .scale(cardScale.value)
                .border(4.dp, SunshineYellow, RoundedCornerShape(34.dp))
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Dancing active mascot with cheering friends!
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy((-8).dp)
                ) {
                    val leftPal = MascotCharacter.entries[(selectedMascot.ordinal + 1) % MascotCharacter.entries.size]
                    val rightPal = MascotCharacter.entries[(selectedMascot.ordinal + 2) % MascotCharacter.entries.size]
                    AnimatedMascotCharacter(character = leftPal, mood = MascotMood.SOLVED, size = 56.dp)
                    AnimatedMascotCharacter(
                        character = selectedMascot,
                        mood = mascotMood,
                        accessory = equippedAccessory,
                        size = 98.dp
                    )
                    AnimatedMascotCharacter(character = rightPal, mood = MascotMood.SOLVED, size = 56.dp)
                }

                Spacer(Modifier.height(4.dp))

                Text(
                    text = when {
                        result.isDailyComplete -> "Daily Champion!"
                        result.isDailyChallenge -> "Stage ${result.dailyStageIndex + 1} Clear!"
                        result.starsEarned == 3 -> "Super Star!"
                        result.starsEarned == 2 -> "Awesome Job!"
                        else -> "Well Done!"
                    },
                    style = MaterialTheme.typography.displayMedium.copy(fontSize = 30.sp),
                    color = DeepNavy,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Level ${result.levelId} • ${result.levelTitle}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MutedSlate,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(10.dp))

                // Animated 3-Star Collection Showcase
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val scales = listOf(star1Scale.value, star2Scale.value, star3Scale.value)
                    scales.forEachIndexed { idx, sc ->
                        val earned = (idx + 1) <= result.starsEarned
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = if (earned) "Star earned" else "Star empty",
                            tint = if (earned) SunshineYellow else Color(0xFFE0E6F2),
                            modifier = Modifier
                                .size(if (idx == 1) 58.dp else 46.dp)
                                .offset(y = if (idx == 1) (-6).dp else 0.dp)
                                .scale(if (earned) sc.coerceAtLeast(0.01f) else 1f)
                        )
                    }
                }

                // Animated Level Unlock Celebration Banner
                AnimatedVisibility(
                    visible = showUnlockBanner && result.newlyUnlockedLevelId != null,
                    enter = scaleIn(spring(dampingRatio = Spring.DampingRatioMediumBouncy)) + fadeIn()
                ) {
                    Row(
                        modifier = Modifier
                            .padding(top = 10.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Brush.horizontalGradient(listOf(MeadowGreen, SkyPrimary)))
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LockOpen,
                            contentDescription = "Unlocked",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Level ${result.newlyUnlockedLevelId} Unlocked! ✨",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                // Rewards strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(SunshinePale, RoundedCornerShape(20.dp))
                        .border(2.dp, SunshineYellow.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
                        .padding(vertical = 10.dp, horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🪙 +${result.coinsEarned}", style = MaterialTheme.typography.titleLarge, color = DeepNavy)
                        Text("Coins", style = MaterialTheme.typography.labelMedium, color = MutedSlate)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("⚡ +${result.scoreEarned}", style = MaterialTheme.typography.titleLarge, color = DeepNavy)
                        Text("Score", style = MaterialTheme.typography.labelMedium, color = MutedSlate)
                    }
                }

                Spacer(Modifier.height(16.dp))

                val nextLabel = when {
                    result.isDailyChallenge && !result.isDailyComplete -> "Next Stage (${result.dailyStageIndex + 2}/3)"
                    result.isDailyComplete -> "Claim Trophy!"
                    result.nextLevelId != null -> "Next Level"
                    else -> "Back to Map"
                }

                BouncyCartoonButton(
                    text = nextLabel,
                    icon = Icons.AutoMirrored.Rounded.ArrowForward,
                    color = MeadowGreen,
                    shadowColor = MeadowGreenDark,
                    onClick = onNextAction,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "victory_next_button"
                )

                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BouncyCartoonButton(
                        text = "Replay",
                        icon = Icons.Rounded.Refresh,
                        color = TangerineOrange,
                        shadowColor = TangerineDark,
                        onClick = onReplay,
                        height = 50.dp,
                        modifier = Modifier.weight(1f),
                        testTag = "victory_replay_button"
                    )
                    BouncyCartoonButton(
                        text = "Home",
                        icon = Icons.Rounded.Home,
                        color = SkyPrimary,
                        shadowColor = SkyPrimaryDark,
                        onClick = onBackToMap,
                        height = 50.dp,
                        modifier = Modifier.weight(1f),
                        testTag = "victory_home_button"
                    )
                }
            }
        }
    }
}

private data class ConfettiPiece(
    val xFraction: Float,
    val startY: Float,
    val speed: Float,
    val swayAmp: Float,
    val sizeDp: Float,
    val color: Color,
    val spinSpeed: Float
)

@Composable
fun ConfettiCelebration(modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        ConfettiCelebrationLayer()
    }
}

@Composable
internal fun ConfettiCelebrationLayer() {
    val palette = remember {
        listOf(
            SunshineYellow, BerryPink, MeadowGreen, SkyPrimary, TangerineOrange, GrapeViolet
        )
    }
    val pieces = remember {
        val rng = Random(42)
        List(44) {
            ConfettiPiece(
                xFraction = rng.nextFloat(),
                startY = -rng.nextFloat(),
                speed = 0.55f + rng.nextFloat() * 0.75f,
                swayAmp = 14f + rng.nextFloat() * 24f,
                sizeDp = 7f + rng.nextFloat() * 8f,
                color = palette[it % palette.size],
                spinSpeed = 120f + rng.nextFloat() * 240f
            )
        }
    }
    val infinite = rememberInfiniteTransition(label = "confetti")
    val progress by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_fall"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        pieces.forEach { p ->
            val yFrac = ((p.startY + progress * p.speed * 1.6f) % 1.25f)
            val x = p.xFraction * size.width + sin(progress * 6.28f * p.speed) * p.swayAmp
            val y = yFrac * size.height
            val px = p.sizeDp * density
            rotate(degrees = progress * p.spinSpeed, pivot = Offset(x, y)) {
                drawRect(
                    color = p.color,
                    topLeft = Offset(x - px / 2f, y - px * 0.35f),
                    size = Size(px, px * 0.65f)
                )
            }
        }
    }
}

@Composable
fun PauseDialogOverlay(
    soundEnabled: Boolean,
    musicEnabled: Boolean,
    onResume: () -> Unit,
    onRestart: () -> Unit,
    onToggleSound: () -> Unit,
    onToggleMusic: () -> Unit,
    onQuitHome: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepNavy.copy(alpha = 0.58f)),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(30.dp),
            color = CardWhite,
            shadowElevation = 10.dp,
            modifier = Modifier
                .padding(24.dp)
                .widthIn(max = 390.dp)
                .fillMaxWidth()
                .border(4.dp, SkyPrimary, RoundedCornerShape(30.dp))
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Game Paused",
                    style = MaterialTheme.typography.headlineLarge,
                    color = DeepNavy
                )
                Text(
                    text = "Take a quick breather!",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MutedSlate
                )
                Spacer(Modifier.height(2.dp))
                BouncyCartoonButton(
                    text = "Resume",
                    icon = Icons.Rounded.PlayArrow,
                    color = MeadowGreen,
                    shadowColor = MeadowGreenDark,
                    onClick = onResume,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "pause_resume_button"
                )
                BouncyCartoonButton(
                    text = "Restart Level",
                    icon = Icons.Rounded.Refresh,
                    color = TangerineOrange,
                    shadowColor = TangerineDark,
                    onClick = onRestart,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "pause_restart_button"
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BouncyCartoonButton(
                        text = if (musicEnabled) "Music ON" else "Music OFF",
                        icon = if (musicEnabled) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                        color = if (musicEnabled) GrapeViolet else Color(0xFF8C9BB5),
                        shadowColor = if (musicEnabled) GrapeDark else Color(0xFF67758F),
                        onClick = onToggleMusic,
                        height = 50.dp,
                        modifier = Modifier.weight(1f),
                        testTag = "pause_music_button"
                    )
                    BouncyCartoonButton(
                        text = if (soundEnabled) "SFX ON" else "SFX OFF",
                        icon = if (soundEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                        color = if (soundEnabled) SkyPrimary else Color(0xFF8C9BB5),
                        shadowColor = if (soundEnabled) SkyPrimaryDark else Color(0xFF67758F),
                        onClick = onToggleSound,
                        height = 50.dp,
                        modifier = Modifier.weight(1f),
                        testTag = "pause_sound_button"
                    )
                }
                BouncyCartoonButton(
                    text = "Back to Home",
                    icon = Icons.Rounded.Home,
                    color = BerryPink,
                    shadowColor = Color(0xFFD12664),
                    onClick = onQuitHome,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "pause_home_button"
                )
                Text(
                    text = "Keys: H Hint • P Pause • R Restart • M Mute • 1-4 Answer",
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSlate,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
