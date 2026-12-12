package com.example.ui.games

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.audio.SoundEngine
import com.example.model.Difficulty
import com.example.ui.theme.BerryPink
import com.example.ui.theme.CoralRed
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SkyLight
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange
import kotlinx.coroutines.delay
import kotlin.math.hypot

private data class DiffSpot(
    val id: Int,
    val nx: Float, // normalized 0..1 X
    val ny: Float, // normalized 0..1 Y
    val label: String
)

private data class DiffSceneSpec(
    val skyTop: Color,
    val skyBottom: Color,
    val groundColor: Color,
    val houseWall: Color,
    val roofBase: Color,
    val roofAlt: Color,
    val doorBase: Color,
    val doorAlt: Color,
    val sunColor: Color,
    val treeFoliage: Color,
    val balloonBase: Color,
    val balloonAlt: Color,
    val spots: List<DiffSpot>
)

private fun buildSceneSpec(variantIndex: Int): DiffSceneSpec {
    // 8 distinct rich storybook color & prop themes, each with 5 crisp unmistakable differences!
    val palettes = listOf(
        // 0: Sunny Farmyard
        listOf(Color(0xFF63C5FF), Color(0xFFD8F3FF), Color(0xFF56C96E), Color(0xFFFF6B57), Color(0xFFD93829), Color(0xFF8E54FF), Color(0xFFFFC107), Color(0xFF2B8CFF), Color(0xFFFFD54F), Color(0xFF2E9E5B), BerryPink, TangerineOrange),
        // 1: Beach Day
        listOf(Color(0xFF42B4FF), Color(0xFFFFF3C4), Color(0xFFFFD97D), Color(0xFFFFA726), Color(0xFFEF5350), Color(0xFF26C6DA), Color(0xFF29B6F6), Color(0xFFFF4081), Color(0xFFFFEE58), Color(0xFF43A047), GrapeViolet, MeadowGreen),
        // 2: Cozy Treehouse
        listOf(Color(0xFF81D4FA), Color(0xFFE1F5FE), Color(0xFF66BB6A), Color(0xFFD7A86E), Color(0xFF26A69A), Color(0xFFFF7043), Color(0xFF8D6E63), Color(0xFFFFCA28), Color(0xFFFFD54F), Color(0xFF388E3C), SkyPrimary, BerryPink),
        // 3: Rocket Launch (Twilight)
        listOf(Color(0xFF283593), Color(0xFF5C6BC0), Color(0xFF78909C), Color(0xFFECEFF1), Color(0xFFFF5252), Color(0xFFFFD740), Color(0xFF40C4FF), Color(0xFFFF6E40), Color(0xFFFFF59D), Color(0xFF00BFA5), SunshineYellow, BerryPink),
        // 4: Candy Bakery
        listOf(Color(0xFFFFB2D1), Color(0xFFFFF0F6), Color(0xFF9BE7A8), Color(0xFFFFF3E0), Color(0xFFFF4D8D), Color(0xFF42A5F5), Color(0xFFAB47BC), Color(0xFFFFB300), Color(0xFFFFE082), Color(0xFFEC407A), SkyPrimary, SunshineYellow),
        // 5: Coral Reef
        listOf(Color(0xFF00ACC1), Color(0xFFB2EBF2), Color(0xFFFFE082), Color(0xFFFF8A65), Color(0xFF7E57C2), Color(0xFFFFCA28), Color(0xFF26A69A), Color(0xFFFF5252), Color(0xFFFFF176), Color(0xFFFF7043), BerryPink, MeadowGreen),
        // 6: Magic Castle
        listOf(Color(0xFF7C4DFF), Color(0xFFD1C4E9), Color(0xFF69F0AE), Color(0xFFEDE7F6), Color(0xFF3949AB), Color(0xFFFF4081), Color(0xFFFFB300), Color(0xFF00B0FF), Color(0xFFFFEA00), Color(0xFF26A69A), TangerineOrange, SkyPrimary),
        // 7: Park Picnic
        listOf(Color(0xFF4FC3F7), Color(0xFFE0F7FA), Color(0xFF7CB342), Color(0xFFFFCC80), Color(0xFFFF7043), Color(0xFF29B6F6), Color(0xFF8D6E63), Color(0xFFEC407A), Color(0xFFFFD54F), Color(0xFF43A047), BerryPink, GrapeViolet)
    )
    val c = palettes[variantIndex % palettes.size]

    // 5 crisp, well-separated differences inside every scene
    val spots = listOf(
        DiffSpot(0, 0.16f, 0.22f, "Sky Sun/Moon"),
        DiffSpot(1, 0.50f, 0.34f, "House Roof"),
        DiffSpot(2, 0.50f, 0.69f, "Front Door"),
        DiffSpot(3, 0.83f, 0.30f, "Floating Balloon"),
        DiffSpot(4, 0.22f, 0.77f, "Meadow Flower")
    )

    return DiffSceneSpec(
        skyTop = c[0],
        skyBottom = c[1],
        groundColor = c[2],
        houseWall = c[3],
        roofBase = c[4],
        roofAlt = c[5],
        doorBase = c[6],
        doorAlt = c[7],
        sunColor = c[8],
        treeFoliage = c[9],
        balloonBase = c[10],
        balloonAlt = c[11],
        spots = spots
    )
}

@Composable
fun FindDifferenceGame(
    levelId: Int,
    variantIndex: Int,
    difficulty: Difficulty,
    restartKey: Int,
    hintTrigger: Int,
    soundEngine: SoundEngine,
    onMistake: () -> Unit,
    onComplete: () -> Unit
) {
    val spec = remember(levelId, variantIndex) { buildSceneSpec(variantIndex) }
    val hitRadius = when (difficulty) {
        Difficulty.EASY -> 0.14f
        Difficulty.MEDIUM -> 0.115f
        Difficulty.HARD -> 0.095f
    }

    var foundIds by remember(levelId, difficulty, restartKey) { mutableStateOf<Set<Int>>(emptySet()) }
    var wrongTapPoint by remember(levelId, difficulty, restartKey) { mutableStateOf<Offset?>(null) }
    var hintedSpotId by remember(levelId, difficulty, restartKey) { mutableStateOf<Int?>(null) }
    var completed by remember(levelId, difficulty, restartKey) { mutableStateOf(false) }

    val pulse by rememberInfiniteTransition(label = "hint_pulse").animateFloat(
        initialValue = 0.85f,
        targetValue = 1.25f,
        animationSpec = infiniteRepeatable(tween(650), RepeatMode.Reverse),
        label = "pulse_val"
    )

    LaunchedEffect(hintTrigger) {
        if (hintTrigger > 0 && !completed) {
            val nextSpot = spec.spots.firstOrNull { it.id !in foundIds }
            if (nextSpot != null) {
                hintedSpotId = nextSpot.id
                soundEngine.playHint()
            }
        }
    }

    LaunchedEffect(wrongTapPoint) {
        if (wrongTapPoint != null) {
            delay(500)
            wrongTapPoint = null
        }
    }

    fun handleTapNormalized(nx: Float, ny: Float) {
        if (completed) return
        val matched = spec.spots.firstOrNull { spot ->
            spot.id !in foundIds && hypot(nx - spot.nx, ny - spot.ny) <= hitRadius
        }
        if (matched != null) {
            val updated = foundIds + matched.id
            foundIds = updated
            if (hintedSpotId == matched.id) hintedSpotId = null
            soundEngine.playCorrect()
            if (updated.size >= spec.spots.size) {
                completed = true
                onComplete()
            }
        } else {
            wrongTapPoint = Offset(nx, ny)
            soundEngine.playWrong()
            onMistake()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = SkyLight,
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxWidth()
                .border(2.dp, SkyPrimary.copy(alpha = 0.45f), RoundedCornerShape(22.dp))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Tap the 5 differences!",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = DeepNavy
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    for (i in 0 until 5) {
                        val isFound = i < foundIds.size
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(if (isFound) MeadowGreen else Color.White)
                                .border(2.dp, if (isFound) MeadowGreen else SkyPrimary, RoundedCornerShape(50))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (isFound) "✓" else "${i + 1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isFound) Color.White else SkyPrimary
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        BoxWithConstraints(
            modifier = Modifier
                .widthIn(max = 820.dp)
                .fillMaxWidth()
        ) {
            val sideBySide = maxWidth >= 600.dp
            if (sideBySide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DifferenceSceneCard(
                        label = "Picture A",
                        spec = spec,
                        isVariantB = false,
                        variantIndex = variantIndex,
                        foundIds = foundIds,
                        hintedSpotId = hintedSpotId,
                        wrongTapPoint = wrongTapPoint,
                        hintPulse = pulse,
                        onTapNormalized = ::handleTapNormalized,
                        modifier = Modifier
                            .testTag("diff_picture_a")
                            .weight(1f)
                    )
                    DifferenceSceneCard(
                        label = "Picture B",
                        spec = spec,
                        isVariantB = true,
                        variantIndex = variantIndex,
                        foundIds = foundIds,
                        hintedSpotId = hintedSpotId,
                        wrongTapPoint = wrongTapPoint,
                        hintPulse = pulse,
                        onTapNormalized = ::handleTapNormalized,
                        modifier = Modifier
                            .testTag("diff_picture_b")
                            .weight(1f)
                    )
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    DifferenceSceneCard(
                        label = "Picture A",
                        spec = spec,
                        isVariantB = false,
                        variantIndex = variantIndex,
                        foundIds = foundIds,
                        hintedSpotId = hintedSpotId,
                        wrongTapPoint = wrongTapPoint,
                        hintPulse = pulse,
                        onTapNormalized = ::handleTapNormalized,
                        modifier = Modifier
                            .testTag("diff_picture_a")
                            .fillMaxWidth()
                    )
                    DifferenceSceneCard(
                        label = "Picture B",
                        spec = spec,
                        isVariantB = true,
                        variantIndex = variantIndex,
                        foundIds = foundIds,
                        hintedSpotId = hintedSpotId,
                        wrongTapPoint = wrongTapPoint,
                        hintPulse = pulse,
                        onTapNormalized = ::handleTapNormalized,
                        modifier = Modifier
                            .testTag("diff_picture_b")
                            .fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
private fun DifferenceSceneCard(
    label: String,
    spec: DiffSceneSpec,
    isVariantB: Boolean,
    variantIndex: Int,
    foundIds: Set<Int>,
    hintedSpotId: Int?,
    wrongTapPoint: Offset?,
    hintPulse: Float,
    onTapNormalized: (Float, Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .aspectRatio(1.68f)
            .clip(RoundedCornerShape(22.dp))
            .border(3.dp, Color.White, RoundedCornerShape(22.dp))
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures { offset ->
                        val nx = (offset.x / size.width.toFloat()).coerceIn(0f, 1f)
                        val ny = (offset.y / size.height.toFloat()).coerceIn(0f, 1f)
                        onTapNormalized(nx, ny)
                    }
                }
        ) {
            drawCartoonDifferenceScene(spec, isVariantB, variantIndex)

            // Draw green check rings for found spots
            spec.spots.forEach { spot ->
                val center = Offset(spot.nx * size.width, spot.ny * size.height)
                val ringRadius = size.minDimension * 0.11f
                if (spot.id in foundIds) {
                    drawCircle(
                        color = MeadowGreen.copy(alpha = 0.25f),
                        radius = ringRadius,
                        center = center
                    )
                    drawCircle(
                        color = MeadowGreen,
                        radius = ringRadius,
                        center = center,
                        style = Stroke(width = 6f)
                    )
                } else if (spot.id == hintedSpotId) {
                    drawCircle(
                        color = SunshineYellow,
                        radius = ringRadius * hintPulse,
                        center = center,
                        style = Stroke(width = 6f)
                    )
                }
            }

            // Brief soft red X on wrong tap
            wrongTapPoint?.let { pt ->
                val cx = pt.x * size.width
                val cy = pt.y * size.height
                val d = 14f
                drawLine(CoralRed, Offset(cx - d, cy - d), Offset(cx + d, cy + d), strokeWidth = 6f)
                drawLine(CoralRed, Offset(cx + d, cy - d), Offset(cx - d, cy + d), strokeWidth = 6f)
            }
        }

        // Small badge tag
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(8.dp)
                .clip(RoundedCornerShape(50))
                .background(DeepNavy.copy(alpha = 0.72f))
                .padding(horizontal = 10.dp, vertical = 3.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White
            )
        }
    }
}

private fun DrawScope.drawCartoonDifferenceScene(
    spec: DiffSceneSpec,
    isVariantB: Boolean,
    variantIndex: Int
) {
    val w = size.width
    val h = size.height

    // Sky gradient
    drawRect(
        brush = Brush.verticalGradient(listOf(spec.skyTop, spec.skyBottom)),
        size = size
    )

    // Fluffy cloud (shared)
    drawCircle(Color.White.copy(alpha = 0.88f), w * 0.055f, Offset(w * 0.36f, h * 0.18f))
    drawCircle(Color.White.copy(alpha = 0.88f), w * 0.065f, Offset(w * 0.42f, h * 0.16f))
    drawCircle(Color.White.copy(alpha = 0.88f), w * 0.050f, Offset(w * 0.48f, h * 0.19f))

    // DIFFERENCE 1 (spot 0: 0.16, 0.22): Sun with smile & rays in A vs Crescent/Ringed Sun or extra ray-free bright pink sun in B
    val sunCenter = Offset(w * 0.16f, h * 0.22f)
    val sunRadius = h * 0.12f
    if (!isVariantB) {
        // Big smiling sun with golden rays
        for (i in 0 until 8) {
            val angle = i * (Math.PI / 4.0)
            val start = Offset(
                sunCenter.x + (Math.cos(angle) * sunRadius * 1.15).toFloat(),
                sunCenter.y + (Math.sin(angle) * sunRadius * 1.15).toFloat()
            )
            val end = Offset(
                sunCenter.x + (Math.cos(angle) * sunRadius * 1.55).toFloat(),
                sunCenter.y + (Math.sin(angle) * sunRadius * 1.55).toFloat()
            )
            drawLine(spec.sunColor, start, end, strokeWidth = 5f)
        }
        drawCircle(spec.sunColor, sunRadius, sunCenter)
    } else {
        // Different color/shape sky icon: bright coral sun or ringed moon!
        drawCircle(if (variantIndex % 2 == 0) Color(0xFFFF7043) else Color.White, sunRadius * 0.9f, sunCenter)
        drawCircle(spec.skyTop, sunRadius * 0.65f, sunCenter + Offset(sunRadius * 0.38f, -sunRadius * 0.12f))
    }

    // Rolling hills & ground
    drawOval(
        color = spec.groundColor.copy(alpha = 0.85f),
        topLeft = Offset(-w * 0.15f, h * 0.60f),
        size = Size(w * 0.85f, h * 0.55f)
    )
    drawOval(
        color = spec.groundColor,
        topLeft = Offset(w * 0.25f, h * 0.62f),
        size = Size(w * 0.95f, h * 0.55f)
    )

    // Left Tree (shared)
    drawRoundRect(
        color = Color(0xFF8D5B3C),
        topLeft = Offset(w * 0.08f, h * 0.50f),
        size = Size(w * 0.055f, h * 0.22f),
        cornerRadius = CornerRadius(6f, 6f)
    )
    drawCircle(spec.treeFoliage, h * 0.13f, Offset(w * 0.108f, h * 0.46f))
    drawCircle(spec.treeFoliage.copy(alpha = 0.92f), h * 0.10f, Offset(w * 0.07f, h * 0.50f))
    drawCircle(spec.treeFoliage.copy(alpha = 0.92f), h * 0.10f, Offset(w * 0.145f, h * 0.50f))

    // Center Storybook House
    val houseLeft = w * 0.37f
    val houseTop = h * 0.44f
    val houseW = w * 0.26f
    val houseH = h * 0.34f
    drawRoundRect(
        color = spec.houseWall,
        topLeft = Offset(houseLeft, houseTop),
        size = Size(houseW, houseH),
        cornerRadius = CornerRadius(12f, 12f)
    )

    // Windows (shared)
    drawRoundRect(
        color = Color(0xFFE3F2FD),
        topLeft = Offset(houseLeft + houseW * 0.12f, houseTop + houseH * 0.20f),
        size = Size(houseW * 0.22f, houseH * 0.22f),
        cornerRadius = CornerRadius(6f, 6f)
    )
    drawRoundRect(
        color = Color(0xFFE3F2FD),
        topLeft = Offset(houseLeft + houseW * 0.66f, houseTop + houseH * 0.20f),
        size = Size(houseW * 0.22f, houseH * 0.22f),
        cornerRadius = CornerRadius(6f, 6f)
    )

    // DIFFERENCE 2 (spot 1: 0.50, 0.34): House Roof Color + Chimney!
    val roofPath = Path().apply {
        moveTo(houseLeft - w * 0.03f, houseTop + h * 0.02f)
        lineTo(houseLeft + houseW / 2f, h * 0.22f)
        lineTo(houseLeft + houseW + w * 0.03f, houseTop + h * 0.02f)
        close()
    }
    if (!isVariantB) {
        drawRect(
            color = Color(0xFF795548),
            topLeft = Offset(houseLeft + houseW * 0.72f, h * 0.24f),
            size = Size(w * 0.045f, h * 0.14f)
        )
    }
    drawPath(roofPath, color = if (isVariantB) spec.roofAlt else spec.roofBase)

    // DIFFERENCE 3 (spot 2: 0.50, 0.69): Front Door Color & Arch
    val doorW = houseW * 0.28f
    val doorH = houseH * 0.48f
    val doorLeft = houseLeft + (houseW - doorW) / 2f
    val doorTop = houseTop + houseH - doorH
    drawRoundRect(
        color = if (isVariantB) spec.doorAlt else spec.doorBase,
        topLeft = Offset(doorLeft, doorTop),
        size = Size(doorW, doorH),
        cornerRadius = CornerRadius(if (isVariantB) 36f else 6f, if (isVariantB) 36f else 6f)
    )
    drawCircle(Color.White, 4.5f, Offset(doorLeft + doorW * 0.76f, doorTop + doorH * 0.55f))

    // Right side bush (shared)
    drawCircle(spec.treeFoliage, h * 0.11f, Offset(w * 0.82f, h * 0.74f))
    drawCircle(spec.treeFoliage, h * 0.085f, Offset(w * 0.89f, h * 0.76f))

    // DIFFERENCE 4 (spot 3: 0.83, 0.30): Floating Balloon in A vs Two-tone/Missing Balloon in B
    val bCenter = Offset(w * 0.83f, h * 0.28f)
    drawLine(
        color = DeepNavy.copy(alpha = 0.5f),
        start = bCenter + Offset(0f, h * 0.11f),
        end = Offset(w * 0.82f, h * 0.65f),
        strokeWidth = 3f
    )
    if (!isVariantB) {
        drawOval(
            color = spec.balloonBase,
            topLeft = Offset(bCenter.x - w * 0.055f, bCenter.y - h * 0.11f),
            size = Size(w * 0.11f, h * 0.22f)
        )
        drawCircle(Color.White.copy(alpha = 0.45f), h * 0.025f, bCenter + Offset(-w * 0.018f, -h * 0.04f))
    } else {
        // Star-kite shape in contrasting color!
        drawOval(
            color = spec.balloonAlt,
            topLeft = Offset(bCenter.x - w * 0.055f, bCenter.y - h * 0.11f),
            size = Size(w * 0.11f, h * 0.22f)
        )
        // White polka stripes on B's balloon
        drawLine(
            color = Color.White,
            start = Offset(bCenter.x - w * 0.05f, bCenter.y),
            end = Offset(bCenter.x + w * 0.05f, bCenter.y),
            strokeWidth = 6f
        )
    }

    // DIFFERENCE 5 (spot 4: 0.22, 0.77): Big Cheerful Meadow Flower present in A, replaced by cute ladybug/absent in B
    val flCenter = Offset(w * 0.22f, h * 0.77f)
    if (!isVariantB) {
        val petalR = h * 0.045f
        val petalColor = BerryPink
        drawCircle(petalColor, petalR, flCenter + Offset(0f, -petalR))
        drawCircle(petalColor, petalR, flCenter + Offset(0f, petalR))
        drawCircle(petalColor, petalR, flCenter + Offset(-petalR, 0f))
        drawCircle(petalColor, petalR, flCenter + Offset(petalR, 0f))
        drawCircle(SunshineYellow, petalR * 0.85f, flCenter)
    } else {
        // Bright yellow duckling/star rock instead of pink flower!
        drawCircle(SunshineYellow, h * 0.065f, flCenter)
        drawCircle(DeepNavy, 3.5f, flCenter + Offset(h * 0.02f, -h * 0.015f))
    }
}
