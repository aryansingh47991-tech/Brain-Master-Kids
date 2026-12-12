package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.AgeGroup
import com.example.model.LearningSubject
import com.example.ui.theme.BerryPink
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * 3D-shaded custom cartoon artwork for every educational lesson & quiz option.
 * Supports multi-item picture counting when countNumber > 1 (e.g., 2 butterflies, 3 apples).
 * Never shows a blank box or broken link.
 */
@Composable
fun CartoonLearningArtwork(
    artKey: String,
    modifier: Modifier = Modifier,
    countNumber: Int = 0,
    accentColor: Color = SkyPrimary,
    size: Dp = 132.dp,
    description: String = artKey
) {
    val infinite = rememberInfiniteTransition(label = "art_float")
    val bobOffset by infinite.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "art_bob"
    )

    val displayCount = countNumber.coerceIn(0, 10)
    if (displayCount > 1) {
        val cols = when {
            displayCount <= 2 -> 2
            displayCount <= 4 -> 2
            displayCount <= 6 -> 3
            else -> 4
        }
        val itemSize = when {
            displayCount <= 2 -> size * 0.56f
            displayCount <= 4 -> size * 0.44f
            displayCount <= 6 -> size * 0.34f
            else -> size * 0.27f
        }
        val rows = (displayCount + cols - 1) / cols
        Box(
            modifier = modifier
                .size(size)
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.radialGradient(
                        listOf(Color.White, accentColor.copy(alpha = 0.16f))
                    )
                )
                .semantics { contentDescription = "$displayCount $description" },
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.padding(6.dp)
            ) {
                var remaining = displayCount
                for (r in 0 until rows) {
                    val inRow = min(cols, remaining)
                    remaining -= inRow
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (c in 0 until inRow) {
                            Canvas(modifier = Modifier.size(itemSize)) {
                                drawArtworkByKey(artKey, accentColor, bobOffset * 0.4f)
                            }
                        }
                    }
                }
            }
        }
        return
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.radialGradient(
                    listOf(Color.White, accentColor.copy(alpha = 0.18f))
                )
            )
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            drawArtworkByKey(artKey, accentColor, bobOffset)
        }
    }
}

private fun DrawScope.drawArtworkByKey(key: String, accent: Color, bob: Float) {
    val w = size.width
    val h = size.height
    val cx = w / 2f
    val cy = h / 2f + bob
    val r = min(w, h) * 0.38f

    // Ground soft shadow for 3D depth
    drawOval(
        color = Color(0x1E000000),
        topLeft = Offset(cx - r * 0.78f, h * 0.84f),
        size = Size(r * 1.56f, h * 0.11f)
    )

    when (key) {
        "apple" -> drawApple(cx, cy, r)
        "ball" -> drawBeachBall(cx, cy, r)
        "cat" -> drawCuteCat(cx, cy, r)
        "dog" -> drawCuteDog(cx, cy, r)
        "elephant" -> drawCuteElephant(cx, cy, r)
        "fish" -> drawCuteFish(cx, cy, r)
        "pomegranate" -> drawPomegranate(cx, cy, r)
        "mango" -> drawMango(cx, cy, r)
        "banana" -> drawBanana(cx, cy, r)
        "grapes" -> drawGrapes(cx, cy, r)
        "watermelon" -> drawWatermelon(cx, cy, r)
        "orange" -> drawOrangeFruit(cx, cy, r)
        "tomato" -> drawTomato(cx, cy, r)
        "carrot" -> drawCarrot(cx, cy, r)
        "butterfly" -> drawButterfly(cx, cy, r)
        "lion" -> drawCuteLion(cx, cy, r)
        "rabbit" -> drawCuteRabbit(cx, cy, r)
        "parrot" -> drawCuteParrot(cx, cy, r)
        "owl" -> drawCuteOwl(cx, cy, r)
        "zebra" -> drawCuteZebra(cx, cy, r)
        "sun" -> drawHappySun(cx, cy, r)
        "moon" -> drawGlowingMoon(cx, cy, r)
        "star", "shape_star" -> drawCartoonStar(cx, cy, r, SunshineGold)
        "flower" -> drawCartoonFlower(cx, cy, r)
        "tree" -> drawCartoonTree(cx, cy, r)
        "leaf" -> drawCartoonLeaf(cx, cy, r)
        "house" -> drawCartoonHouse(cx, cy, r)
        "rocket" -> drawCartoonRocket(cx, cy, r)
        "car" -> drawCartoonCar(cx, cy, r)
        "boat" -> drawCartoonBoat(cx, cy, r)
        "balloon" -> drawBalloon(cx, cy, r, accent)
        "kite" -> drawKite(cx, cy, r)
        "umbrella" -> drawUmbrella(cx, cy, r)
        "book" -> drawOpenBook(cx, cy, r, accent)
        "crown" -> drawCrown(cx, cy, r)
        "icecream" -> drawIceCream(cx, cy, r)
        "jug" -> drawWaterJug(cx, cy, r)
        "nest" -> drawBirdNest(cx, cy, r)
        "xylophone" -> drawXylophone(cx, cy, r)
        "glasses" -> drawGlasses(cx, cy, r)
        "spoon" -> drawSpoon(cx, cy, r)
        "eye" -> drawCartoonEye(cx, cy, r)
        "ear" -> drawCartoonEar(cx, cy, r)
        "hand" -> drawCartoonHand(cx, cy, r)
        "foot" -> drawCartoonFoot(cx, cy, r)
        "heart" -> drawCartoonHeart(cx, cy, r)
        "brain" -> drawCartoonBrain(cx, cy, r)
        "lungs" -> drawCartoonLungs(cx, cy, r)
        "calendar" -> drawCalendar(cx, cy, r)
        "clock" -> drawClock(cx, cy, r)
        "earth", "globe" -> drawPlanetEarth(cx, cy, r)
        "mars" -> drawPlanetMars(cx, cy, r)
        "jupiter" -> drawPlanetJupiter(cx, cy, r)
        "saturn" -> drawPlanetSaturn(cx, cy, r)
        "atom" -> drawScienceAtom(cx, cy, r)
        "magnet" -> drawMagnet(cx, cy, r)
        "computer" -> drawComputer(cx, cy, r)
        "keyboard" -> drawKeyboard(cx, cy, r)
        "mouse_pc" -> drawComputerMouse(cx, cy, r)
        "color_red" -> drawPaintSplash(cx, cy, r, Color(0xFFFF3D5A))
        "color_blue" -> drawPaintSplash(cx, cy, r, Color(0xFF1CB0F6))
        "color_yellow" -> drawPaintSplash(cx, cy, r, Color(0xFFFFD426))
        "color_green" -> drawPaintSplash(cx, cy, r, Color(0xFF47C84B))
        "shape_circle" -> draw3DShapeCircle(cx, cy, r)
        "shape_square" -> draw3DShapeSquare(cx, cy, r)
        "shape_triangle" -> draw3DShapeTriangle(cx, cy, r)
        "shape_hexagon" -> draw3DShapeHexagon(cx, cy, r)
        "angle_right" -> drawRightAngle(cx, cy, r)
        "fraction_1_2" -> drawFractionPie(cx, cy, r, 1, 2, BerryPink)
        "fraction_1_3" -> drawFractionPie(cx, cy, r, 1, 3, SkyPrimary)
        "fraction_1_4" -> drawFractionPie(cx, cy, r, 1, 4, MeadowGreen)
        "fraction_3_4" -> drawFractionPie(cx, cy, r, 3, 4, TangerineOrange)
        else -> drawCartoonStar(cx, cy, r, accent)
    }
}

private fun DrawScope.drawGloss(cx: Float, cy: Float, rx: Float, ry: Float) {
    drawOval(
        color = Color.White.copy(alpha = 0.52f),
        topLeft = Offset(cx - rx, cy - ry),
        size = Size(rx * 2f, ry * 2f)
    )
}

private fun DrawScope.drawCuteFace(cx: Float, cy: Float, scale: Float, cheekColor: Color = Color(0xFFFF9BB3)) {
    // Eyes
    drawCircle(Color(0xFF1F2A44), radius = 3.6f * scale, center = Offset(cx - 10f * scale, cy - 2f * scale))
    drawCircle(Color(0xFF1F2A44), radius = 3.6f * scale, center = Offset(cx + 10f * scale, cy - 2f * scale))
    drawCircle(Color.White, radius = 1.3f * scale, center = Offset(cx - 11.2f * scale, cy - 3.2f * scale))
    drawCircle(Color.White, radius = 1.3f * scale, center = Offset(cx + 8.8f * scale, cy - 3.2f * scale))
    // Rosy cheeks
    drawCircle(cheekColor.copy(alpha = 0.55f), radius = 4f * scale, center = Offset(cx - 16f * scale, cy + 4f * scale))
    drawCircle(cheekColor.copy(alpha = 0.55f), radius = 4f * scale, center = Offset(cx + 16f * scale, cy + 4f * scale))
    // Smile
    drawArc(
        color = Color(0xFF1F2A44),
        startAngle = 15f,
        sweepAngle = 150f,
        useCenter = false,
        topLeft = Offset(cx - 7f * scale, cy + 1f * scale),
        size = Size(14f * scale, 10f * scale),
        style = Stroke(width = 2.6f * scale, cap = StrokeCap.Round)
    )
}

private fun DrawScope.drawApple(cx: Float, cy: Float, r: Float) {
    // Stem
    drawLine(Color(0xFF795548), Offset(cx, cy - r * 0.72f), Offset(cx + r * 0.1f, cy - r * 1.15f), strokeWidth = r * 0.14f, cap = StrokeCap.Round)
    // Green Leaf
    drawOval(Color(0xFF4CAF50), Offset(cx + r * 0.04f, cy - r * 1.18f), Size(r * 0.6f, r * 0.32f))
    // Plump 3D Red Apple body
    val grad = Brush.radialGradient(listOf(Color(0xFFFF6E7F), Color(0xFFE51937), Color(0xFFA50D24)), Offset(cx - r * 0.25f, cy - r * 0.25f), r * 1.4f)
    drawCircle(grad, radius = r * 0.85f, center = Offset(cx - r * 0.2f, cy + r * 0.06f))
    drawCircle(grad, radius = r * 0.85f, center = Offset(cx + r * 0.2f, cy + r * 0.06f))
    drawGloss(cx - r * 0.42f, cy - r * 0.28f, r * 0.18f, r * 0.28f)
    drawCuteFace(cx, cy + r * 0.14f, r / 38f)
}

private fun DrawScope.drawPomegranate(cx: Float, cy: Float, r: Float) {
    // Crown calyx on top
    val crown = Path().apply {
        moveTo(cx - r * 0.34f, cy - r * 0.72f)
        lineTo(cx - r * 0.42f, cy - r * 1.1f)
        lineTo(cx - r * 0.14f, cy - r * 0.86f)
        lineTo(cx, cy - r * 1.16f)
        lineTo(cx + r * 0.14f, cy - r * 0.86f)
        lineTo(cx + r * 0.42f, cy - r * 1.1f)
        lineTo(cx + r * 0.34f, cy - r * 0.72f)
        close()
    }
    drawPath(crown, Color(0xFFC62828))
    val grad = Brush.radialGradient(listOf(Color(0xFFFF6B8B), Color(0xFFD81B60), Color(0xFF880E4F)), Offset(cx - r * 0.3f, cy - r * 0.3f), r * 1.4f)
    drawCircle(grad, radius = r * 0.94f, center = Offset(cx, cy + r * 0.08f))
    // Ruby seeds sparkle patch
    drawCircle(Color(0xFFFFCDD2), radius = r * 0.12f, center = Offset(cx + r * 0.42f, cy + r * 0.28f))
    drawCircle(Color(0xFFE91E63), radius = r * 0.08f, center = Offset(cx + r * 0.42f, cy + r * 0.28f))
    drawGloss(cx - r * 0.38f, cy - r * 0.25f, r * 0.2f, r * 0.3f)
    drawCuteFace(cx, cy + r * 0.12f, r / 40f)
}

private fun DrawScope.drawMango(cx: Float, cy: Float, r: Float) {
    drawLine(Color(0xFF6D4C41), Offset(cx + r * 0.1f, cy - r * 0.82f), Offset(cx + r * 0.18f, cy - r * 1.1f), strokeWidth = r * 0.12f, cap = StrokeCap.Round)
    drawOval(Color(0xFF43A047), Offset(cx + r * 0.15f, cy - r * 1.14f), Size(r * 0.58f, r * 0.28f))
    rotate(-18f, Offset(cx, cy)) {
        val grad = Brush.linearGradient(
            listOf(Color(0xFFFFEE58), Color(0xFFFFB300), Color(0xFFFF6D00)),
            Offset(cx - r, cy - r), Offset(cx + r, cy + r)
        )
        drawOval(grad, Offset(cx - r * 0.72f, cy - r * 0.94f), Size(r * 1.44f, r * 1.88f))
        drawGloss(cx - r * 0.3f, cy - r * 0.38f, r * 0.18f, r * 0.36f)
    }
    drawCuteFace(cx, cy + r * 0.08f, r / 40f)
}

private fun DrawScope.drawBanana(cx: Float, cy: Float, r: Float) {
    val path = Path().apply {
        moveTo(cx - r * 0.75f, cy + r * 0.35f)
        quadraticTo(cx, cy + r * 0.95f, cx + r * 0.8f, cy - r * 0.55f)
        quadraticTo(cx + r * 0.88f, cy - r * 0.75f, cx + r * 0.65f, cy - r * 0.72f)
        quadraticTo(cx + r * 0.08f, cy + r * 0.25f, cx - r * 0.75f, cy + r * 0.1f)
        close()
    }
    drawPath(path, Brush.linearGradient(listOf(Color(0xFFFFF176), Color(0xFFFFD600), Color(0xFFFFAB00))))
    drawPath(path, Color(0xFFE69A00), style = Stroke(width = 3f))
    drawCircle(Color(0xFF6D4C41), radius = r * 0.1f, center = Offset(cx + r * 0.72f, cy - r * 0.66f))
    drawCuteFace(cx + r * 0.04f, cy + r * 0.18f, r / 46f)
}

private fun DrawScope.drawGrapes(cx: Float, cy: Float, r: Float) {
    drawLine(Color(0xFF5D4037), Offset(cx, cy - r * 0.95f), Offset(cx, cy - r * 0.55f), strokeWidth = r * 0.12f, cap = StrokeCap.Round)
    drawOval(Color(0xFF4CAF50), Offset(cx + r * 0.02f, cy - r * 1.0f), Size(r * 0.52f, r * 0.28f))
    val positions = listOf(
        Offset(-0.42f, -0.32f), Offset(0f, -0.35f), Offset(0.42f, -0.32f),
        Offset(-0.24f, 0.06f), Offset(0.24f, 0.06f),
        Offset(0f, 0.44f)
    )
    positions.forEach { p ->
        val px = cx + p.x * r
        val py = cy + p.y * r
        drawCircle(
            Brush.radialGradient(listOf(Color(0xFFCE93D8), Color(0xFF8E24AA), Color(0xFF4A148C)), Offset(px - r * 0.1f, py - r * 0.1f), r * 0.45f),
            radius = r * 0.34f,
            center = Offset(px, py)
        )
        drawGloss(px - r * 0.1f, py - r * 0.12f, r * 0.07f, r * 0.09f)
    }
}

private fun DrawScope.drawWatermelon(cx: Float, cy: Float, r: Float) {
    drawArc(Color(0xFF2E7D32), 0f, 180f, true, Offset(cx - r, cy - r * 0.55f), Size(r * 2f, r * 1.95f))
    drawArc(Color(0xFFC8E6C9), 0f, 180f, true, Offset(cx - r * 0.88f, cy - r * 0.45f), Size(r * 1.76f, r * 1.72f))
    drawArc(Color(0xFFFF4060), 0f, 180f, true, Offset(cx - r * 0.8f, cy - r * 0.38f), Size(r * 1.6f, r * 1.56f))
    listOf(Offset(-0.36f, 0.15f), Offset(0f, 0.36f), Offset(0.36f, 0.15f), Offset(-0.18f, 0.54f), Offset(0.18f, 0.54f)).forEach { p ->
        drawOval(Color(0xFF1F2A44), Offset(cx + p.x * r - r * 0.06f, cy + p.y * r), Size(r * 0.11f, r * 0.17f))
    }
}

private fun DrawScope.drawOrangeFruit(cx: Float, cy: Float, r: Float) {
    drawOval(Color(0xFF43A047), Offset(cx, cy - r * 1.12f), Size(r * 0.55f, r * 0.28f))
    drawCircle(
        Brush.radialGradient(listOf(Color(0xFFFFCC80), Color(0xFFFF9100), Color(0xFFE65100)), Offset(cx - r * 0.3f, cy - r * 0.3f), r * 1.4f),
        radius = r * 0.94f,
        center = Offset(cx, cy + r * 0.04f)
    )
    drawGloss(cx - r * 0.34f, cy - r * 0.3f, r * 0.2f, r * 0.28f)
    drawCuteFace(cx, cy + r * 0.1f, r / 38f)
}

private fun DrawScope.drawTomato(cx: Float, cy: Float, r: Float) {
    drawCircle(
        Brush.radialGradient(listOf(Color(0xFFFF7043), Color(0xFFE53935), Color(0xFFB71C1C)), Offset(cx - r * 0.25f, cy - r * 0.25f), r * 1.4f),
        radius = r * 0.92f,
        center = Offset(cx, cy + r * 0.12f)
    )
    for (deg in listOf(-45f, 0f, 45f)) {
        rotate(deg, Offset(cx, cy - r * 0.72f)) {
            drawOval(Color(0xFF43A047), Offset(cx - r * 0.12f, cy - r * 1.05f), Size(r * 0.24f, r * 0.44f))
        }
    }
    drawGloss(cx - r * 0.34f, cy - r * 0.18f, r * 0.18f, r * 0.25f)
    drawCuteFace(cx, cy + r * 0.18f, r / 40f)
}

private fun DrawScope.drawCarrot(cx: Float, cy: Float, r: Float) {
    // Leafy greens
    for (deg in listOf(-28f, 0f, 28f)) {
        rotate(deg, Offset(cx, cy - r * 0.65f)) {
            drawOval(Color(0xFF4CAF50), Offset(cx - r * 0.14f, cy - r * 1.15f), Size(r * 0.28f, r * 0.58f))
        }
    }
    val cone = Path().apply {
        moveTo(cx - r * 0.46f, cy - r * 0.56f)
        lineTo(cx + r * 0.46f, cy - r * 0.56f)
        lineTo(cx, cy + r * 0.98f)
        close()
    }
    drawPath(cone, Brush.linearGradient(listOf(Color(0xFFFFAB40), Color(0xFFFF6D00), Color(0xFFE65100))))
    drawLine(Color(0xFFE65100), Offset(cx - r * 0.26f, cy - r * 0.18f), Offset(cx + r * 0.08f, cy - r * 0.18f), strokeWidth = 3f, cap = StrokeCap.Round)
    drawLine(Color(0xFFE65100), Offset(cx - r * 0.12f, cy + r * 0.22f), Offset(cx + r * 0.16f, cy + r * 0.22f), strokeWidth = 3f, cap = StrokeCap.Round)
    drawCuteFace(cx, cy - r * 0.28f, r / 46f)
}

private fun DrawScope.drawBeachBall(cx: Float, cy: Float, r: Float) {
    drawCircle(Color.White, radius = r * 0.94f, center = Offset(cx, cy))
    drawArc(BerryPink, -90f, 90f, true, Offset(cx - r * 0.94f, cy - r * 0.94f), Size(r * 1.88f, r * 1.88f))
    drawArc(SkyPrimary, 0f, 90f, true, Offset(cx - r * 0.94f, cy - r * 0.94f), Size(r * 1.88f, r * 1.88f))
    drawArc(SunshineYellow, 90f, 90f, true, Offset(cx - r * 0.94f, cy - r * 0.94f), Size(r * 1.88f, r * 1.88f))
    drawArc(MeadowGreen, 180f, 90f, true, Offset(cx - r * 0.94f, cy - r * 0.94f), Size(r * 1.88f, r * 1.88f))
    drawCircle(Color.White, radius = r * 0.26f, center = Offset(cx, cy))
    drawCircle(Color(0x33000000), radius = r * 0.94f, center = Offset(cx, cy), style = Stroke(width = 3f))
    drawGloss(cx - r * 0.34f, cy - r * 0.36f, r * 0.22f, r * 0.16f)
}

private fun DrawScope.drawCuteCat(cx: Float, cy: Float, r: Float) {
    val leftEar = Path().apply { moveTo(cx - r * 0.72f, cy - r * 0.22f); lineTo(cx - r * 0.56f, cy - r * 0.96f); lineTo(cx - r * 0.12f, cy - r * 0.58f); close() }
    val rightEar = Path().apply { moveTo(cx + r * 0.72f, cy - r * 0.22f); lineTo(cx + r * 0.56f, cy - r * 0.96f); lineTo(cx + r * 0.12f, cy - r * 0.58f); close() }
    drawPath(leftEar, Color(0xFFFF9800))
    drawPath(rightEar, Color(0xFFFF9800))
    drawCircle(Brush.radialGradient(listOf(Color(0xFFFFCC80), Color(0xFFFF9800)), Offset(cx, cy - r * 0.2f), r * 1.2f), radius = r * 0.84f, center = Offset(cx, cy + r * 0.08f))
    drawCuteFace(cx, cy + r * 0.1f, r / 36f)
    // Whiskers
    drawLine(Color(0xFF5D4037), Offset(cx - r * 0.98f, cy + r * 0.06f), Offset(cx - r * 0.52f, cy + r * 0.12f), strokeWidth = 2.6f, cap = StrokeCap.Round)
    drawLine(Color(0xFF5D4037), Offset(cx - r * 0.96f, cy + r * 0.26f), Offset(cx - r * 0.52f, cy + r * 0.22f), strokeWidth = 2.6f, cap = StrokeCap.Round)
    drawLine(Color(0xFF5D4037), Offset(cx + r * 0.98f, cy + r * 0.06f), Offset(cx + r * 0.52f, cy + r * 0.12f), strokeWidth = 2.6f, cap = StrokeCap.Round)
    drawLine(Color(0xFF5D4037), Offset(cx + r * 0.96f, cy + r * 0.26f), Offset(cx + r * 0.52f, cy + r * 0.22f), strokeWidth = 2.6f, cap = StrokeCap.Round)
}

private fun DrawScope.drawCuteDog(cx: Float, cy: Float, r: Float) {
    drawOval(Color(0xFF8D6E63), Offset(cx - r * 1.06f, cy - r * 0.55f), Size(r * 0.48f, r * 0.98f))
    drawOval(Color(0xFF8D6E63), Offset(cx + r * 0.58f, cy - r * 0.55f), Size(r * 0.48f, r * 0.98f))
    drawCircle(Brush.radialGradient(listOf(Color(0xFFFFE0B2), Color(0xFFD7A86E)), Offset(cx, cy - r * 0.2f), r * 1.2f), radius = r * 0.84f, center = Offset(cx, cy + r * 0.04f))
    drawOval(Color(0xFF4E342E), Offset(cx - r * 0.18f, cy + r * 0.05f), Size(r * 0.36f, r * 0.24f))
    drawCuteFace(cx, cy + r * 0.02f, r / 38f)
}

private fun DrawScope.drawCuteElephant(cx: Float, cy: Float, r: Float) {
    // Big floppy ears
    drawOval(Color(0xFF64B5F6), Offset(cx - r * 1.12f, cy - r * 0.6f), Size(r * 0.68f, r * 1.02f))
    drawOval(Color(0xFFFFCDD2), Offset(cx - r * 1.02f, cy - r * 0.44f), Size(r * 0.46f, r * 0.72f))
    drawOval(Color(0xFF64B5F6), Offset(cx + r * 0.44f, cy - r * 0.6f), Size(r * 0.68f, r * 1.02f))
    drawOval(Color(0xFFFFCDD2), Offset(cx + r * 0.56f, cy - r * 0.44f), Size(r * 0.46f, r * 0.72f))
    // Head
    drawCircle(Brush.radialGradient(listOf(Color(0xFFBBDEFB), Color(0xFF42A5F5)), Offset(cx, cy - r * 0.2f), r * 1.2f), radius = r * 0.78f, center = Offset(cx, cy - r * 0.04f))
    // Cute curved trunk
    val trunk = Path().apply {
        moveTo(cx, cy + r * 0.1f)
        quadraticTo(cx + r * 0.05f, cy + r * 0.9f, cx + r * 0.42f, cy + r * 0.76f)
    }
    drawPath(trunk, Color(0xFF42A5F5), style = Stroke(width = r * 0.28f, cap = StrokeCap.Round))
    drawCuteFace(cx, cy - r * 0.12f, r / 42f)
}

private fun DrawScope.drawCuteFish(cx: Float, cy: Float, r: Float) {
    val tail = Path().apply {
        moveTo(cx - r * 0.55f, cy)
        lineTo(cx - r * 1.05f, cy - r * 0.55f)
        lineTo(cx - r * 1.05f, cy + r * 0.55f)
        close()
    }
    drawPath(tail, Color(0xFFFF8F00))
    drawOval(
        Brush.linearGradient(listOf(Color(0xFF4FC3F7), Color(0xFF0288D1))),
        Offset(cx - r * 0.7f, cy - r * 0.62f),
        Size(r * 1.65f, r * 1.24f)
    )
    drawCircle(Color.White, radius = r * 0.2f, center = Offset(cx + r * 0.46f, cy - r * 0.14f))
    drawCircle(Color(0xFF1F2A44), radius = r * 0.1f, center = Offset(cx + r * 0.5f, cy - r * 0.14f))
    // Bubbles
    drawCircle(Color(0x8829B6F6), radius = r * 0.12f, center = Offset(cx + r * 0.94f, cy - r * 0.52f))
    drawCircle(Color(0x8829B6F6), radius = r * 0.08f, center = Offset(cx + r * 0.78f, cy - r * 0.78f))
}

private fun DrawScope.drawButterfly(cx: Float, cy: Float, r: Float) {
    // Upper wings
    drawOval(Brush.radialGradient(listOf(Color(0xFFFF80AB), BerryPink)), Offset(cx - r * 1.05f, cy - r * 0.85f), Size(r * 0.98f, r * 0.86f))
    drawOval(Brush.radialGradient(listOf(Color(0xFFFF80AB), BerryPink)), Offset(cx + r * 0.07f, cy - r * 0.85f), Size(r * 0.98f, r * 0.86f))
    // Lower wings
    drawOval(Brush.radialGradient(listOf(Color(0xFFFFE57F), TangerineOrange)), Offset(cx - r * 0.86f, cy + r * 0.02f), Size(r * 0.78f, r * 0.72f))
    drawOval(Brush.radialGradient(listOf(Color(0xFFFFE57F), TangerineOrange)), Offset(cx + r * 0.08f, cy + r * 0.02f), Size(r * 0.78f, r * 0.72f))
    // Wing dots
    drawCircle(Color.White.copy(alpha = 0.75f), r * 0.16f, Offset(cx - r * 0.58f, cy - r * 0.44f))
    drawCircle(Color.White.copy(alpha = 0.75f), r * 0.16f, Offset(cx + r * 0.58f, cy - r * 0.44f))
    // Body & antennae
    drawRoundRect(Color(0xFF4A148C), Offset(cx - r * 0.15f, cy - r * 0.58f), Size(r * 0.3f, r * 1.24f), CornerRadius(r * 0.15f, r * 0.15f))
    drawLine(Color(0xFF4A148C), Offset(cx - r * 0.06f, cy - r * 0.56f), Offset(cx - r * 0.36f, cy - r * 0.95f), strokeWidth = 3f, cap = StrokeCap.Round)
    drawLine(Color(0xFF4A148C), Offset(cx + r * 0.06f, cy - r * 0.56f), Offset(cx + r * 0.36f, cy - r * 0.95f), strokeWidth = 3f, cap = StrokeCap.Round)
}

private fun DrawScope.drawCuteLion(cx: Float, cy: Float, r: Float) {
    // Fluffy scalloped mane
    for (i in 0 until 10) {
        val angle = (i * 36.0) * PI / 180.0
        drawCircle(Color(0xFFE65100), radius = r * 0.38f, center = Offset(cx + (cos(angle) * r * 0.72f).toFloat(), cy + (sin(angle) * r * 0.72f).toFloat()))
    }
    drawCircle(Brush.radialGradient(listOf(Color(0xFFFFE082), Color(0xFFFFB300))), radius = r * 0.74f, center = Offset(cx, cy))
    drawCuteFace(cx, cy + r * 0.05f, r / 38f)
}

private fun DrawScope.drawCuteRabbit(cx: Float, cy: Float, r: Float) {
    drawOval(Color.White, Offset(cx - r * 0.52f, cy - r * 1.15f), Size(r * 0.38f, r * 0.96f))
    drawOval(Color(0xFFFFCDD2), Offset(cx - r * 0.43f, cy - r * 1.02f), Size(r * 0.2f, r * 0.68f))
    drawOval(Color.White, Offset(cx + r * 0.14f, cy - r * 1.15f), Size(r * 0.38f, r * 0.96f))
    drawOval(Color(0xFFFFCDD2), Offset(cx + r * 0.23f, cy - r * 1.02f), Size(r * 0.2f, r * 0.68f))
    drawCircle(Color.White, radius = r * 0.78f, center = Offset(cx, cy + r * 0.14f))
    drawCircle(Color(0x22000000), radius = r * 0.78f, center = Offset(cx, cy + r * 0.14f), style = Stroke(width = 2.5f))
    drawCuteFace(cx, cy + r * 0.16f, r / 40f)
}

private fun DrawScope.drawCuteParrot(cx: Float, cy: Float, r: Float) {
    drawOval(Brush.linearGradient(listOf(Color(0xFF66BB6A), Color(0xFF2E7D32))), Offset(cx - r * 0.65f, cy - r * 0.78f), Size(r * 1.3f, r * 1.62f))
    drawOval(Color(0xFFFFEB3B), Offset(cx - r * 0.52f, cy - r * 0.1f), Size(r * 0.65f, r * 0.78f))
    // Curved red beak
    val beak = Path().apply {
        moveTo(cx + r * 0.48f, cy - r * 0.44f)
        quadraticTo(cx + r * 1.08f, cy - r * 0.36f, cx + r * 0.85f, cy + r * 0.05f)
        lineTo(cx + r * 0.45f, cy - r * 0.1f)
        close()
    }
    drawPath(beak, Color(0xFFFF5722))
    drawCircle(Color.White, r * 0.22f, Offset(cx + r * 0.22f, cy - r * 0.38f))
    drawCircle(Color(0xFF1F2A44), r * 0.11f, Offset(cx + r * 0.26f, cy - r * 0.38f))
}

private fun DrawScope.drawCuteOwl(cx: Float, cy: Float, r: Float) {
    drawOval(Brush.radialGradient(listOf(Color(0xFFBA68C8), Color(0xFF6A1B9A))), Offset(cx - r * 0.8f, cy - r * 0.82f), Size(r * 1.6f, r * 1.68f))
    drawOval(Color(0xFFE1BEE7), Offset(cx - r * 0.48f, cy + r * 0.04f), Size(r * 0.96f, r * 0.72f))
    // Big round owl eyes
    drawCircle(Color.White, r * 0.34f, Offset(cx - r * 0.32f, cy - r * 0.22f))
    drawCircle(Color.White, r * 0.34f, Offset(cx + r * 0.32f, cy - r * 0.22f))
    drawCircle(Color(0xFF1F2A44), r * 0.16f, Offset(cx - r * 0.32f, cy - r * 0.22f))
    drawCircle(Color(0xFF1F2A44), r * 0.16f, Offset(cx + r * 0.32f, cy - r * 0.22f))
    // Golden beak
    val beak = Path().apply {
        moveTo(cx - r * 0.16f, cy - r * 0.06f)
        lineTo(cx + r * 0.16f, cy - r * 0.06f)
        lineTo(cx, cy + r * 0.22f)
        close()
    }
    drawPath(beak, SunshineGold)
}

private fun DrawScope.drawCuteZebra(cx: Float, cy: Float, r: Float) {
    drawCircle(Color.White, radius = r * 0.84f, center = Offset(cx, cy + r * 0.06f))
    // Zebra stripes
    drawLine(Color(0xFF263238), Offset(cx - r * 0.65f, cy - r * 0.38f), Offset(cx - r * 0.1f, cy - r * 0.26f), strokeWidth = r * 0.14f, cap = StrokeCap.Round)
    drawLine(Color(0xFF263238), Offset(cx + r * 0.65f, cy - r * 0.38f), Offset(cx + r * 0.1f, cy - r * 0.26f), strokeWidth = r * 0.14f, cap = StrokeCap.Round)
    drawCircle(Color(0xFF263238), radius = r * 0.84f, center = Offset(cx, cy + r * 0.06f), style = Stroke(width = 3f))
    drawCuteFace(cx, cy + r * 0.14f, r / 38f)
}

private fun DrawScope.drawHappySun(cx: Float, cy: Float, r: Float) {
    for (i in 0 until 12) {
        val a = (i * 30.0) * PI / 180.0
        drawLine(
            Color(0xFFFFB300),
            Offset(cx + (cos(a) * r * 0.8f).toFloat(), cy + (sin(a) * r * 0.8f).toFloat()),
            Offset(cx + (cos(a) * r * 1.12f).toFloat(), cy + (sin(a) * r * 1.12f).toFloat()),
            strokeWidth = r * 0.14f,
            cap = StrokeCap.Round
        )
    }
    drawCircle(Brush.radialGradient(listOf(Color(0xFFFFF59D), Color(0xFFFFD600), Color(0xFFFF9100))), radius = r * 0.74f, center = Offset(cx, cy))
    drawCuteFace(cx, cy + r * 0.04f, r / 42f)
}

private fun DrawScope.drawGlowingMoon(cx: Float, cy: Float, r: Float) {
    drawCircle(Color(0xFF311B92), radius = r * 0.98f, center = Offset(cx, cy))
    drawCircle(Color(0xFFFFF176), radius = r * 0.64f, center = Offset(cx - r * 0.08f, cy))
    drawCircle(Color(0xFF311B92), radius = r * 0.54f, center = Offset(cx + r * 0.24f, cy - r * 0.12f))
    drawCircle(Color.White, radius = r * 0.09f, center = Offset(cx + r * 0.45f, cy - r * 0.36f))
    drawCircle(SunshineYellow, radius = r * 0.07f, center = Offset(cx + r * 0.56f, cy + r * 0.22f))
}

private fun DrawScope.drawCartoonStar(cx: Float, cy: Float, r: Float, color: Color) {
    val path = Path()
    for (i in 0 until 10) {
        val radius = if (i % 2 == 0) r * 1.02f else r * 0.46f
        val angle = ((i * 36.0) - 90.0) * PI / 180.0
        val x = cx + (cos(angle) * radius).toFloat()
        val y = cy + (sin(angle) * radius).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path, Brush.radialGradient(listOf(Color(0xFFFFF59D), color, Color(0xFFFF8F00)), Offset(cx - r * 0.2f, cy - r * 0.2f), r * 1.4f))
    drawPath(path, Color(0xFFE65100), style = Stroke(width = 3f, join = StrokeJoin.Round))
    drawCuteFace(cx, cy + r * 0.06f, r / 48f)
}

private fun DrawScope.drawCartoonFlower(cx: Float, cy: Float, r: Float) {
    drawLine(Color(0xFF43A047), Offset(cx, cy + r * 0.25f), Offset(cx, cy + r * 1.0f), strokeWidth = r * 0.16f, cap = StrokeCap.Round)
    val petalColors = listOf(BerryPink, Color(0xFFFF80AB), TangerineOrange, SunshineYellow, GrapeViolet, SkyPrimary)
    for (i in 0 until 6) {
        val a = (i * 60.0) * PI / 180.0
        drawCircle(
            petalColors[i % petalColors.size],
            radius = r * 0.36f,
            center = Offset(cx + (cos(a) * r * 0.48f).toFloat(), cy - r * 0.12f + (sin(a) * r * 0.48f).toFloat())
        )
    }
    drawCircle(SunshineYellow, radius = r * 0.38f, center = Offset(cx, cy - r * 0.12f))
    drawCuteFace(cx, cy - r * 0.1f, r / 52f)
}

private fun DrawScope.drawCartoonTree(cx: Float, cy: Float, r: Float) {
    drawRoundRect(Color(0xFF795548), Offset(cx - r * 0.22f, cy + r * 0.08f), Size(r * 0.44f, r * 0.9f), CornerRadius(8f, 8f))
    drawCircle(Color(0xFF43A047), r * 0.56f, Offset(cx - r * 0.36f, cy - r * 0.12f))
    drawCircle(Color(0xFF388E3C), r * 0.56f, Offset(cx + r * 0.36f, cy - r * 0.12f))
    drawCircle(Color(0xFF66BB6A), r * 0.64f, Offset(cx, cy - r * 0.42f))
    // Little red fruits on tree
    drawCircle(BerryPink, r * 0.12f, Offset(cx - r * 0.28f, cy - r * 0.26f))
    drawCircle(BerryPink, r * 0.12f, Offset(cx + r * 0.26f, cy - r * 0.48f))
}

private fun DrawScope.drawCartoonLeaf(cx: Float, cy: Float, r: Float) {
    rotate(-25f, Offset(cx, cy)) {
        drawOval(Brush.linearGradient(listOf(Color(0xFF81C784), Color(0xFF2E7D32))), Offset(cx - r * 0.58f, cy - r * 0.92f), Size(r * 1.16f, r * 1.84f))
        drawLine(Color(0xFFC8E6C9), Offset(cx, cy - r * 0.72f), Offset(cx, cy + r * 0.95f), strokeWidth = 4f, cap = StrokeCap.Round)
        drawLine(Color(0xFFC8E6C9), Offset(cx, cy - r * 0.2f), Offset(cx - r * 0.32f, cy - r * 0.42f), strokeWidth = 3f, cap = StrokeCap.Round)
        drawLine(Color(0xFFC8E6C9), Offset(cx, cy + r * 0.12f), Offset(cx + r * 0.32f, cy - r * 0.12f), strokeWidth = 3f, cap = StrokeCap.Round)
    }
}

private fun DrawScope.drawCartoonHouse(cx: Float, cy: Float, r: Float) {
    drawRoundRect(Color(0xFFFFF3E0), Offset(cx - r * 0.72f, cy - r * 0.1f), Size(r * 1.44f, r * 1.0f), CornerRadius(12f, 12f))
    val roof = Path().apply {
        moveTo(cx - r * 0.96f, cy - r * 0.04f)
        lineTo(cx, cy - r * 0.98f)
        lineTo(cx + r * 0.96f, cy - r * 0.04f)
        close()
    }
    drawPath(roof, Brush.linearGradient(listOf(Color(0xFFFF5252), Color(0xFFD32F2F))))
    drawRoundRect(Color(0xFF8D6E63), Offset(cx - r * 0.2f, cy + r * 0.32f), Size(r * 0.4f, r * 0.58f), CornerRadius(10f, 10f))
    drawRoundRect(SkyPrimary, Offset(cx - r * 0.58f, cy + r * 0.12f), Size(r * 0.28f, r * 0.28f), CornerRadius(6f, 6f))
    drawRoundRect(SkyPrimary, Offset(cx + r * 0.3f, cy + r * 0.12f), Size(r * 0.28f, r * 0.28f), CornerRadius(6f, 6f))
}

private fun DrawScope.drawCartoonRocket(cx: Float, cy: Float, r: Float) {
    // Flame
    val flame = Path().apply { moveTo(cx - r * 0.24f, cy + r * 0.6f); lineTo(cx, cy + r * 1.12f); lineTo(cx + r * 0.24f, cy + r * 0.6f); close() }
    drawPath(flame, TangerineOrange)
    // Fins
    val leftFin = Path().apply { moveTo(cx - r * 0.4f, cy + r * 0.18f); lineTo(cx - r * 0.82f, cy + r * 0.68f); lineTo(cx - r * 0.36f, cy + r * 0.6f); close() }
    val rightFin = Path().apply { moveTo(cx + r * 0.4f, cy + r * 0.18f); lineTo(cx + r * 0.82f, cy + r * 0.68f); lineTo(cx + r * 0.36f, cy + r * 0.6f); close() }
    drawPath(leftFin, BerryPink)
    drawPath(rightFin, BerryPink)
    // Rocket body
    drawOval(Brush.linearGradient(listOf(Color.White, Color(0xFFE3F2FD))), Offset(cx - r * 0.46f, cy - r * 0.94f), Size(r * 0.92f, r * 1.66f))
    drawCircle(SkyPrimary, r * 0.24f, Offset(cx, cy - r * 0.24f))
    drawCircle(Color.White, r * 0.1f, Offset(cx - r * 0.06f, cy - r * 0.3f))
}

private fun DrawScope.drawCartoonCar(cx: Float, cy: Float, r: Float) {
    drawRoundRect(BerryPink, Offset(cx - r * 0.95f, cy - r * 0.12f), Size(r * 1.9f, r * 0.68f), CornerRadius(18f, 18f))
    drawRoundRect(Color(0xFFFF80AB), Offset(cx - r * 0.56f, cy - r * 0.62f), Size(r * 1.12f, r * 0.6f), CornerRadius(16f, 16f))
    drawRoundRect(Color(0xFFB3E5FC), Offset(cx - r * 0.42f, cy - r * 0.48f), Size(r * 0.84f, r * 0.34f), CornerRadius(8f, 8f))
    drawCircle(Color(0xFF263238), r * 0.28f, Offset(cx - r * 0.54f, cy + r * 0.58f))
    drawCircle(Color.White, r * 0.12f, Offset(cx - r * 0.54f, cy + r * 0.58f))
    drawCircle(Color(0xFF263238), r * 0.28f, Offset(cx + r * 0.54f, cy + r * 0.58f))
    drawCircle(Color.White, r * 0.12f, Offset(cx + r * 0.54f, cy + r * 0.58f))
}

private fun DrawScope.drawCartoonBoat(cx: Float, cy: Float, r: Float) {
    drawLine(Color(0xFF795548), Offset(cx, cy - r * 0.95f), Offset(cx, cy + r * 0.22f), strokeWidth = 5f, cap = StrokeCap.Round)
    val sail = Path().apply { moveTo(cx + 3f, cy - r * 0.9f); lineTo(cx + r * 0.78f, cy + r * 0.06f); lineTo(cx + 3f, cy + r * 0.06f); close() }
    drawPath(sail, Color.White)
    drawPath(sail, SkyPrimary, style = Stroke(3f))
    val hull = Path().apply {
        moveTo(cx - r * 0.94f, cy + r * 0.18f)
        lineTo(cx + r * 0.94f, cy + r * 0.18f)
        lineTo(cx + r * 0.66f, cy + r * 0.74f)
        lineTo(cx - r * 0.66f, cy + r * 0.74f)
        close()
    }
    drawPath(hull, TangerineOrange)
    drawRoundRect(SkyPrimary.copy(alpha = 0.5f), Offset(cx - r, cy + r * 0.66f), Size(r * 2f, r * 0.26f), CornerRadius(12f, 12f))
}

private fun DrawScope.drawBalloon(cx: Float, cy: Float, r: Float, color: Color) {
    drawLine(Color(0xFF78909C), Offset(cx, cy + r * 0.42f), Offset(cx, cy + r * 1.05f), strokeWidth = 3f, cap = StrokeCap.Round)
    drawOval(Brush.radialGradient(listOf(Color.White.copy(alpha = 0.7f), color, color), Offset(cx - r * 0.25f, cy - r * 0.45f), r * 1.3f), Offset(cx - r * 0.66f, cy - r * 0.96f), Size(r * 1.32f, r * 1.44f))
    drawGloss(cx - r * 0.26f, cy - r * 0.54f, r * 0.16f, r * 0.24f)
}

private fun DrawScope.drawKite(cx: Float, cy: Float, r: Float) {
    val diamond = Path().apply {
        moveTo(cx, cy - r * 0.98f)
        lineTo(cx + r * 0.76f, cy - r * 0.12f)
        lineTo(cx, cy + r * 0.78f)
        lineTo(cx - r * 0.76f, cy - r * 0.12f)
        close()
    }
    drawPath(diamond, Brush.linearGradient(listOf(BerryPink, SunshineYellow, SkyPrimary)))
    drawLine(Color.White, Offset(cx, cy - r * 0.98f), Offset(cx, cy + r * 0.78f), strokeWidth = 3f)
    drawLine(Color.White, Offset(cx - r * 0.76f, cy - r * 0.12f), Offset(cx + r * 0.76f, cy - r * 0.12f), strokeWidth = 3f)
    drawLine(Color(0xFF78909C), Offset(cx, cy + r * 0.78f), Offset(cx + r * 0.3f, cy + r * 1.12f), strokeWidth = 3f, cap = StrokeCap.Round)
}

private fun DrawScope.drawUmbrella(cx: Float, cy: Float, r: Float) {
    drawLine(Color(0xFF5D4037), Offset(cx, cy - r * 0.8f), Offset(cx, cy + r * 0.85f), strokeWidth = 5f, cap = StrokeCap.Round)
    drawArc(Color(0xFF5D4037), 0f, 180f, false, Offset(cx - r * 0.28f, cy + r * 0.65f), Size(r * 0.28f, r * 0.3f), style = Stroke(5f, cap = StrokeCap.Round))
    drawArc(Brush.linearGradient(listOf(GrapeViolet, BerryPink, SkyPrimary)), 180f, 180f, true, Offset(cx - r * 0.96f, cy - r * 0.76f), Size(r * 1.92f, r * 1.52f))
}

private fun DrawScope.drawOpenBook(cx: Float, cy: Float, r: Float, accent: Color) {
    drawRoundRect(accent, Offset(cx - r * 0.96f, cy - r * 0.62f), Size(r * 1.92f, r * 1.28f), CornerRadius(14f, 14f))
    drawRoundRect(Color.White, Offset(cx - r * 0.86f, cy - r * 0.52f), Size(r * 0.82f, r * 1.08f), CornerRadius(8f, 8f))
    drawRoundRect(Color(0xFFFFFDE7), Offset(cx + r * 0.04f, cy - r * 0.52f), Size(r * 0.82f, r * 1.08f), CornerRadius(8f, 8f))
    for (i in 0..2) {
        val y = cy - r * 0.26f + i * r * 0.26f
        drawLine(Color(0xFFB0BEC5), Offset(cx - r * 0.72f, y), Offset(cx - r * 0.18f, y), strokeWidth = 4f, cap = StrokeCap.Round)
        drawLine(Color(0xFFB0BEC5), Offset(cx + r * 0.18f, y), Offset(cx + r * 0.72f, y), strokeWidth = 4f, cap = StrokeCap.Round)
    }
}

private fun DrawScope.drawCrown(cx: Float, cy: Float, r: Float) {
    val crown = Path().apply {
        moveTo(cx - r * 0.82f, cy + r * 0.54f)
        lineTo(cx - r * 0.94f, cy - r * 0.42f)
        lineTo(cx - r * 0.38f, cy + r * 0.04f)
        lineTo(cx, cy - r * 0.76f)
        lineTo(cx + r * 0.38f, cy + r * 0.04f)
        lineTo(cx + r * 0.94f, cy - r * 0.42f)
        lineTo(cx + r * 0.82f, cy + r * 0.54f)
        close()
    }
    drawPath(crown, Brush.linearGradient(listOf(SunshineYellow, SunshineGold, TangerineOrange)))
    drawCircle(BerryPink, r * 0.14f, Offset(cx, cy + r * 0.22f))
    drawCircle(SkyPrimary, r * 0.1f, Offset(cx - r * 0.44f, cy + r * 0.24f))
    drawCircle(MeadowGreen, r * 0.1f, Offset(cx + r * 0.44f, cy + r * 0.24f))
}

private fun DrawScope.drawIceCream(cx: Float, cy: Float, r: Float) {
    val cone = Path().apply { moveTo(cx - r * 0.5f, cy - r * 0.02f); lineTo(cx + r * 0.5f, cy - r * 0.02f); lineTo(cx, cy + r * 0.98f); close() }
    drawPath(cone, Color(0xFFFFB74D))
    drawCircle(BerryPink, r * 0.54f, Offset(cx, cy - r * 0.32f))
    drawCircle(Color(0xFFFFF59D), r * 0.34f, Offset(cx - r * 0.24f, cy - r * 0.62f))
    drawCircle(Color(0xFFE53935), r * 0.14f, Offset(cx + r * 0.08f, cy - r * 0.9f))
}

private fun DrawScope.drawWaterJug(cx: Float, cy: Float, r: Float) {
    drawArc(SkyPrimary, -90f, 180f, false, Offset(cx + r * 0.2f, cy - r * 0.42f), Size(r * 0.65f, r * 0.82f), style = Stroke(r * 0.16f))
    drawRoundRect(Brush.linearGradient(listOf(Color(0xFF81D4FA), SkyPrimary)), Offset(cx - r * 0.58f, cy - r * 0.68f), Size(r * 1.12f, r * 1.52f), CornerRadius(24f, 24f))
    drawGloss(cx - r * 0.28f, cy - r * 0.14f, r * 0.12f, r * 0.36f)
}

private fun DrawScope.drawBirdNest(cx: Float, cy: Float, r: Float) {
    drawOval(Color(0xFF81D4FA), Offset(cx - r * 0.42f, cy - r * 0.42f), Size(r * 0.42f, r * 0.55f))
    drawOval(Color(0xFFFFE082), Offset(cx + r * 0.02f, cy - r * 0.45f), Size(r * 0.42f, r * 0.55f))
    drawArc(Color(0xFF8D6E63), 0f, 180f, true, Offset(cx - r * 0.92f, cy - r * 0.42f), Size(r * 1.84f, r * 1.24f))
}

private fun DrawScope.drawXylophone(cx: Float, cy: Float, r: Float) {
    val cols = listOf(BerryPink, TangerineOrange, SunshineYellow, MeadowGreen, SkyPrimary)
    cols.forEachIndexed { idx, col ->
        val x = cx - r * 0.84f + idx * r * 0.36f
        val barH = r * (1.42f - idx * 0.14f)
        drawRoundRect(col, Offset(x, cy - barH / 2f), Size(r * 0.28f, barH), CornerRadius(8f, 8f))
    }
}

private fun DrawScope.drawGlasses(cx: Float, cy: Float, r: Float) {
    drawCircle(Color(0x331CB0F6), r * 0.42f, Offset(cx - r * 0.48f, cy))
    drawCircle(Color(0x331CB0F6), r * 0.42f, Offset(cx + r * 0.48f, cy))
    drawCircle(GrapeViolet, r * 0.42f, Offset(cx - r * 0.48f, cy), style = Stroke(r * 0.12f))
    drawCircle(GrapeViolet, r * 0.42f, Offset(cx + r * 0.48f, cy), style = Stroke(r * 0.12f))
    drawLine(GrapeViolet, Offset(cx - r * 0.08f, cy), Offset(cx + r * 0.08f, cy), strokeWidth = r * 0.12f)
}

private fun DrawScope.drawSpoon(cx: Float, cy: Float, r: Float) {
    drawOval(Color(0xFFB0BEC5), Offset(cx - r * 0.36f, cy - r * 0.96f), Size(r * 0.72f, r * 0.92f))
    drawRoundRect(Color(0xFF90A4AE), Offset(cx - r * 0.12f, cy - r * 0.1f), Size(r * 0.24f, r * 1.05f), CornerRadius(10f, 10f))
}

private fun DrawScope.drawCartoonEye(cx: Float, cy: Float, r: Float) {
    drawOval(Color.White, Offset(cx - r * 0.96f, cy - r * 0.58f), Size(r * 1.92f, r * 1.16f))
    drawOval(Color(0xFF1F2A44), Offset(cx - r * 0.96f, cy - r * 0.58f), Size(r * 1.92f, r * 1.16f), style = Stroke(4f))
    drawCircle(SkyPrimary, r * 0.44f, Offset(cx, cy))
    drawCircle(Color(0xFF1F2A44), r * 0.22f, Offset(cx, cy))
    drawCircle(Color.White, r * 0.12f, Offset(cx - r * 0.14f, cy - r * 0.14f))
}

private fun DrawScope.drawCartoonEar(cx: Float, cy: Float, r: Float) {
    drawOval(Color(0xFFFFCC99), Offset(cx - r * 0.56f, cy - r * 0.84f), Size(r * 1.12f, r * 1.68f))
    drawOval(Color(0xFFE6A073), Offset(cx - r * 0.34f, cy - r * 0.52f), Size(r * 0.68f, r * 1.04f), style = Stroke(6f))
}

private fun DrawScope.drawCartoonHand(cx: Float, cy: Float, r: Float) {
    drawCircle(Color(0xFFFFCC99), r * 0.54f, Offset(cx, cy + r * 0.24f))
    listOf(-0.46f, -0.18f, 0.1f, 0.38f).forEachIndexed { idx, xOff ->
        val top = if (idx == 1 || idx == 2) -0.95f else -0.78f
        drawRoundRect(Color(0xFFFFCC99), Offset(cx + xOff * r - r * 0.11f, cy + top * r), Size(r * 0.22f, r * 0.88f), CornerRadius(14f, 14f))
    }
    drawRoundRect(Color(0xFFFFCC99), Offset(cx - r * 0.82f, cy + r * 0.04f), Size(r * 0.44f, r * 0.24f), CornerRadius(12f, 12f))
}

private fun DrawScope.drawCartoonFoot(cx: Float, cy: Float, r: Float) {
    drawOval(Color(0xFFFFCC99), Offset(cx - r * 0.48f, cy - r * 0.35f), Size(r * 0.96f, r * 1.24f))
    listOf(-0.36f, -0.18f, 0f, 0.18f, 0.34f).forEachIndexed { idx, xOff ->
        val sz = if (idx == 0) 0.18f else 0.12f
        drawCircle(Color(0xFFFFCC99), r * sz, Offset(cx + xOff * r, cy - r * 0.52f))
    }
}

private fun DrawScope.drawCartoonHeart(cx: Float, cy: Float, r: Float) {
    val heart = Path().apply {
        moveTo(cx, cy + r * 0.84f)
        cubicTo(cx - r * 1.35f, cy + r * 0.08f, cx - r * 0.95f, cy - r * 1.0f, cx, cy - r * 0.32f)
        cubicTo(cx + r * 0.95f, cy - r * 1.0f, cx + r * 1.35f, cy + r * 0.08f, cx, cy + r * 0.84f)
        close()
    }
    drawPath(heart, Brush.radialGradient(listOf(Color(0xFFFF80AB), BerryPink, Color(0xFFC2185B)), Offset(cx - r * 0.2f, cy - r * 0.3f), r * 1.5f))
    drawGloss(cx - r * 0.34f, cy - r * 0.32f, r * 0.14f, r * 0.22f)
}

private fun DrawScope.drawCartoonBrain(cx: Float, cy: Float, r: Float) {
    val brainCol = Color(0xFFFF9EC4)
    drawCircle(brainCol, r * 0.54f, Offset(cx - r * 0.34f, cy - r * 0.14f))
    drawCircle(brainCol, r * 0.54f, Offset(cx + r * 0.34f, cy - r * 0.14f))
    drawCircle(brainCol, r * 0.44f, Offset(cx - r * 0.3f, cy + r * 0.28f))
    drawCircle(brainCol, r * 0.44f, Offset(cx + r * 0.3f, cy + r * 0.28f))
    drawLine(Color(0xFFE91E63), Offset(cx, cy - r * 0.62f), Offset(cx, cy + r * 0.68f), strokeWidth = 3.5f, cap = StrokeCap.Round)
    drawArc(Color(0xFFE91E63), 180f, 180f, false, Offset(cx - r * 0.62f, cy - r * 0.26f), Size(r * 0.42f, r * 0.28f), style = Stroke(3f))
    drawArc(Color(0xFFE91E63), 0f, 180f, false, Offset(cx + r * 0.2f, cy - r * 0.06f), Size(r * 0.42f, r * 0.28f), style = Stroke(3f))
}

private fun DrawScope.drawCartoonLungs(cx: Float, cy: Float, r: Float) {
    drawLine(Color(0xFF42A5F5), Offset(cx, cy - r * 0.92f), Offset(cx, cy - r * 0.24f), strokeWidth = r * 0.18f, cap = StrokeCap.Round)
    drawOval(Brush.linearGradient(listOf(Color(0xFFFF8A80), Color(0xFFEF5350))), Offset(cx - r * 0.92f, cy - r * 0.42f), Size(r * 0.78f, r * 1.24f))
    drawOval(Brush.linearGradient(listOf(Color(0xFFFF8A80), Color(0xFFEF5350))), Offset(cx + r * 0.14f, cy - r * 0.42f), Size(r * 0.78f, r * 1.24f))
}

private fun DrawScope.drawCalendar(cx: Float, cy: Float, r: Float) {
    drawRoundRect(Color.White, Offset(cx - r * 0.84f, cy - r * 0.76f), Size(r * 1.68f, r * 1.58f), CornerRadius(16f, 16f))
    drawRoundRect(BerryPink, Offset(cx - r * 0.84f, cy - r * 0.76f), Size(r * 1.68f, r * 0.48f), CornerRadius(16f, 16f))
    drawRoundRect(Color(0x33000000), Offset(cx - r * 0.84f, cy - r * 0.76f), Size(r * 1.68f, r * 1.58f), CornerRadius(16f, 16f), style = Stroke(3f))
    for (row in 0..1) for (col in 0..2) {
        drawRoundRect(SkyPrimary.copy(alpha = 0.6f), Offset(cx - r * 0.58f + col * r * 0.44f, cy - r * 0.06f + row * r * 0.42f), Size(r * 0.28f, r * 0.26f), CornerRadius(6f, 6f))
    }
}

private fun DrawScope.drawClock(cx: Float, cy: Float, r: Float) {
    drawCircle(SkyPrimary, r * 0.95f, Offset(cx, cy))
    drawCircle(Color.White, r * 0.78f, Offset(cx, cy))
    drawLine(Color(0xFF1F2A44), Offset(cx, cy), Offset(cx, cy - r * 0.52f), strokeWidth = 5f, cap = StrokeCap.Round)
    drawLine(BerryPink, Offset(cx, cy), Offset(cx + r * 0.42f, cy + r * 0.12f), strokeWidth = 4f, cap = StrokeCap.Round)
    drawCircle(SunshineGold, r * 0.1f, Offset(cx, cy))
}

private fun DrawScope.drawPlanetEarth(cx: Float, cy: Float, r: Float) {
    drawCircle(Brush.radialGradient(listOf(Color(0xFF4FC3F7), Color(0xFF0288D1), Color(0xFF01579B)), Offset(cx - r * 0.25f, cy - r * 0.25f), r * 1.4f), r * 0.94f, Offset(cx, cy))
    drawOval(MeadowGreen, Offset(cx - r * 0.58f, cy - r * 0.46f), Size(r * 0.68f, r * 0.52f))
    drawOval(Color(0xFF66BB6A), Offset(cx + r * 0.06f, cy - r * 0.1f), Size(r * 0.56f, r * 0.64f))
    drawGloss(cx - r * 0.36f, cy - r * 0.36f, r * 0.18f, r * 0.24f)
}

private fun DrawScope.drawPlanetMars(cx: Float, cy: Float, r: Float) {
    drawCircle(Brush.radialGradient(listOf(Color(0xFFFF8A65), Color(0xFFE64A19), Color(0xFFBF360C)), Offset(cx - r * 0.25f, cy - r * 0.25f), r * 1.4f), r * 0.9f, Offset(cx, cy))
    drawCircle(Color(0x44BF360C), r * 0.22f, Offset(cx + r * 0.28f, cy - r * 0.2f))
    drawCircle(Color(0x44BF360C), r * 0.16f, Offset(cx - r * 0.28f, cy + r * 0.32f))
    drawGloss(cx - r * 0.34f, cy - r * 0.34f, r * 0.18f, r * 0.22f)
}

private fun DrawScope.drawPlanetJupiter(cx: Float, cy: Float, r: Float) {
    drawCircle(Brush.linearGradient(listOf(Color(0xFFFFE0B2), Color(0xFFD88B4B), Color(0xFFFFCC80), Color(0xFFBF6B30))), r * 0.96f, Offset(cx, cy))
    drawOval(Color(0xFFD84315), Offset(cx + r * 0.12f, cy + r * 0.08f), Size(r * 0.46f, r * 0.28f))
    drawGloss(cx - r * 0.36f, cy - r * 0.36f, r * 0.2f, r * 0.16f)
}

private fun DrawScope.drawPlanetSaturn(cx: Float, cy: Float, r: Float) {
    rotate(-18f, Offset(cx, cy)) {
        drawOval(Color(0xFFFFD54F), Offset(cx - r * 1.24f, cy - r * 0.28f), Size(r * 2.48f, r * 0.56f), style = Stroke(r * 0.18f))
    }
    drawCircle(Brush.radialGradient(listOf(Color(0xFFFFF59D), Color(0xFFFFB74D), Color(0xFFE65100))), r * 0.68f, Offset(cx, cy))
    rotate(-18f, Offset(cx, cy)) {
        drawArc(Color(0xFFFFE082), 0f, 180f, false, Offset(cx - r * 1.24f, cy - r * 0.28f), Size(r * 2.48f, r * 0.56f), style = Stroke(r * 0.18f))
    }
}

private fun DrawScope.drawScienceAtom(cx: Float, cy: Float, r: Float) {
    for (deg in listOf(0f, 60f, 120f)) {
        rotate(deg, Offset(cx, cy)) {
            drawOval(SkyPrimary, Offset(cx - r * 0.96f, cy - r * 0.36f), Size(r * 1.92f, r * 0.72f), style = Stroke(4f))
        }
    }
    drawCircle(GrapeViolet, r * 0.24f, Offset(cx, cy))
    drawCircle(BerryPink, r * 0.12f, Offset(cx + r * 0.85f, cy))
    drawCircle(SunshineGold, r * 0.12f, Offset(cx - r * 0.46f, cy - r * 0.66f))
}

private fun DrawScope.drawMagnet(cx: Float, cy: Float, r: Float) {
    drawArc(BerryPink, 180f, 180f, false, Offset(cx - r * 0.7f, cy - r * 0.78f), Size(r * 1.4f, r * 1.56f), style = Stroke(r * 0.34f, cap = StrokeCap.Butt))
    drawRect(Color(0xFFCFD8DC), Offset(cx - r * 0.87f, cy + r * 0.02f), Size(r * 0.34f, r * 0.54f))
    drawRect(Color(0xFFCFD8DC), Offset(cx + r * 0.53f, cy + r * 0.02f), Size(r * 0.34f, r * 0.54f))
}

private fun DrawScope.drawComputer(cx: Float, cy: Float, r: Float) {
    drawRoundRect(Color(0xFF37474F), Offset(cx - r * 0.94f, cy - r * 0.78f), Size(r * 1.88f, r * 1.28f), CornerRadius(14f, 14f))
    drawRoundRect(Brush.linearGradient(listOf(SkyPrimary, GrapeViolet)), Offset(cx - r * 0.82f, cy - r * 0.66f), Size(r * 1.64f, r * 1.04f), CornerRadius(8f, 8f))
    drawRect(Color(0xFF546E7A), Offset(cx - r * 0.18f, cy + r * 0.5f), Size(r * 0.36f, r * 0.28f))
    drawRoundRect(Color(0xFF37474F), Offset(cx - r * 0.54f, cy + r * 0.74f), Size(r * 1.08f, r * 0.16f), CornerRadius(6f, 6f))
    drawCuteFace(cx, cy - r * 0.14f, r / 44f)
}

private fun DrawScope.drawKeyboard(cx: Float, cy: Float, r: Float) {
    drawRoundRect(Color(0xFF455A64), Offset(cx - r * 0.98f, cy - r * 0.44f), Size(r * 1.96f, r * 0.92f), CornerRadius(14f, 14f))
    for (row in 0..2) for (col in 0..4) {
        drawRoundRect(Color.White, Offset(cx - r * 0.82f + col * r * 0.34f, cy - r * 0.3f + row * r * 0.24f), Size(r * 0.26f, r * 0.18f), CornerRadius(4f, 4f))
    }
}

private fun DrawScope.drawComputerMouse(cx: Float, cy: Float, r: Float) {
    drawRoundRect(Brush.linearGradient(listOf(Color.White, Color(0xFFE0F7FA))), Offset(cx - r * 0.52f, cy - r * 0.76f), Size(r * 1.04f, r * 1.56f), CornerRadius(r * 0.5f, r * 0.5f))
    drawRoundRect(SkyPrimary, Offset(cx - r * 0.52f, cy - r * 0.76f), Size(r * 1.04f, r * 1.56f), CornerRadius(r * 0.5f, r * 0.5f), style = Stroke(4f))
    drawLine(SkyPrimary, Offset(cx, cy - r * 0.74f), Offset(cx, cy - r * 0.08f), strokeWidth = 4f)
    drawRoundRect(TangerineOrange, Offset(cx - r * 0.08f, cy - r * 0.54f), Size(r * 0.16f, r * 0.32f), CornerRadius(6f, 6f))
}

private fun DrawScope.drawPaintSplash(cx: Float, cy: Float, r: Float, color: Color) {
    drawCircle(Brush.radialGradient(listOf(Color.White.copy(alpha = 0.5f), color, color), Offset(cx - r * 0.25f, cy - r * 0.25f), r * 1.2f), r * 0.78f, Offset(cx, cy))
    for (i in 0 until 6) {
        val a = (i * 60.0 + 15.0) * PI / 180.0
        drawCircle(color, r * 0.24f, Offset(cx + (cos(a) * r * 0.82f).toFloat(), cy + (sin(a) * r * 0.82f).toFloat()))
    }
    drawGloss(cx - r * 0.28f, cy - r * 0.28f, r * 0.18f, r * 0.24f)
}

private fun DrawScope.draw3DShapeCircle(cx: Float, cy: Float, r: Float) {
    drawCircle(Brush.radialGradient(listOf(Color(0xFFFF80AB), BerryPink, Color(0xFFC2185B)), Offset(cx - r * 0.25f, cy - r * 0.25f), r * 1.3f), r * 0.88f, Offset(cx, cy))
    drawGloss(cx - r * 0.32f, cy - r * 0.32f, r * 0.18f, r * 0.24f)
    drawCuteFace(cx, cy + r * 0.08f, r / 40f)
}

private fun DrawScope.draw3DShapeSquare(cx: Float, cy: Float, r: Float) {
    drawRoundRect(Brush.linearGradient(listOf(Color(0xFF4FC3F7), SkyPrimary, Color(0xFF0277BD))), Offset(cx - r * 0.82f, cy - r * 0.82f), Size(r * 1.64f, r * 1.64f), CornerRadius(20f, 20f))
    drawGloss(cx - r * 0.38f, cy - r * 0.52f, r * 0.22f, r * 0.12f)
    drawCuteFace(cx, cy + r * 0.08f, r / 40f)
}

private fun DrawScope.draw3DShapeTriangle(cx: Float, cy: Float, r: Float) {
    val tri = Path().apply {
        moveTo(cx, cy - r * 0.92f)
        lineTo(cx + r * 0.92f, cy + r * 0.78f)
        lineTo(cx - r * 0.92f, cy + r * 0.78f)
        close()
    }
    drawPath(tri, Brush.linearGradient(listOf(Color(0xFF81C784), MeadowGreen, Color(0xFF2E7D32))))
    drawCuteFace(cx, cy + r * 0.22f, r / 44f)
}

private fun DrawScope.draw3DShapeHexagon(cx: Float, cy: Float, r: Float) {
    val hex = Path()
    for (i in 0 until 6) {
        val a = (i * 60.0 - 30.0) * PI / 180.0
        val x = cx + (cos(a) * r * 0.92f).toFloat()
        val y = cy + (sin(a) * r * 0.92f).toFloat()
        if (i == 0) hex.moveTo(x, y) else hex.lineTo(x, y)
    }
    hex.close()
    drawPath(hex, Brush.radialGradient(listOf(Color(0xFFCE93D8), GrapeViolet, Color(0xFF4A148C))))
    drawCuteFace(cx, cy + r * 0.05f, r / 42f)
}

private fun DrawScope.drawRightAngle(cx: Float, cy: Float, r: Float) {
    val bx = cx - r * 0.55f
    val by = cy + r * 0.58f
    drawRect(SkyPrimary.copy(alpha = 0.25f), Offset(bx, by - r * 0.42f), Size(r * 0.42f, r * 0.42f))
    drawRect(SkyPrimary, Offset(bx, by - r * 0.42f), Size(r * 0.42f, r * 0.42f), style = Stroke(3.5f))
    drawLine(BerryPink, Offset(bx, by), Offset(bx, cy - r * 0.8f), strokeWidth = 8f, cap = StrokeCap.Round)
    drawLine(BerryPink, Offset(bx, by), Offset(cx + r * 0.8f, by), strokeWidth = 8f, cap = StrokeCap.Round)
}

private fun DrawScope.drawFractionPie(cx: Float, cy: Float, r: Float, numerator: Int, denominator: Int, color: Color) {
    drawCircle(Color(0xFFFFF8E1), r * 0.9f, Offset(cx, cy))
    val sweep = 360f / denominator
    for (i in 0 until numerator) {
        drawArc(
            color = color,
            startAngle = -90f + i * sweep,
            sweepAngle = sweep,
            useCenter = true,
            topLeft = Offset(cx - r * 0.9f, cy - r * 0.9f),
            size = Size(r * 1.8f, r * 1.8f)
        )
    }
    drawCircle(Color(0xFF37474F), r * 0.9f, Offset(cx, cy), style = Stroke(4f))
    for (i in 0 until denominator) {
        val a = (-90.0 + i * sweep) * PI / 180.0
        drawLine(
            Color(0xFF37474F),
            Offset(cx, cy),
            Offset(cx + (cos(a) * r * 0.9f).toFloat(), cy + (sin(a) * r * 0.9f).toFloat()),
            strokeWidth = 3.5f
        )
    }
}

/**
 * Animated friendly cartoon teacher ("Miss Maya") for the Learning World!
 */
@Composable
fun AnimatedTeacherCharacter(
    modifier: Modifier = Modifier,
    size: Dp = 84.dp
) {
    val infinite = rememberInfiniteTransition(label = "teacher_anim")
    val wave by infinite.animateFloat(
        initialValue = -10f,
        targetValue = 12f,
        animationSpec = infiniteRepeatable(tween(900, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "teacher_wave"
    )
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "Friendly animated teacher character" }
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = min(w, h) * 0.34f

        // Hair bun & hair back
        drawCircle(Color(0xFF4E342E), r * 0.45f, Offset(cx, cy - r * 0.92f))
        drawCircle(Color(0xFF5D4037), r * 0.96f, Offset(cx, cy - r * 0.1f))
        // Shoulders (cheerful teal dress)
        drawArc(SkyPrimary, 180f, 180f, true, Offset(cx - r * 1.05f, cy + r * 0.56f), Size(r * 2.1f, r * 1.2f))
        // Waving pointer hand
        rotate(wave, Offset(cx + r * 0.85f, cy + r * 0.5f)) {
            drawLine(SunshineGold, Offset(cx + r * 0.85f, cy + r * 0.5f), Offset(cx + r * 1.25f, cy - r * 0.45f), strokeWidth = 4.5f, cap = StrokeCap.Round)
            drawCircle(Color(0xFFFFD1A9), r * 0.22f, Offset(cx + r * 0.95f, cy + r * 0.35f))
        }
        // Face
        drawCircle(Color(0xFFFFD1A9), r * 0.8f, Offset(cx, cy))
        // Cute bangs
        drawArc(Color(0xFF5D4037), 185f, 170f, true, Offset(cx - r * 0.82f, cy - r * 0.85f), Size(r * 1.64f, r * 0.8f))
        // Teacher glasses
        drawCircle(BerryPink, r * 0.26f, Offset(cx - r * 0.3f, cy - r * 0.04f), style = Stroke(3.2f))
        drawCircle(BerryPink, r * 0.26f, Offset(cx + r * 0.3f, cy - r * 0.04f), style = Stroke(3.2f))
        drawLine(BerryPink, Offset(cx - r * 0.04f, cy - r * 0.04f), Offset(cx + r * 0.04f, cy - r * 0.04f), strokeWidth = 3f)
        // Eyes & smile
        drawCircle(Color(0xFF1F2A44), r * 0.09f, Offset(cx - r * 0.3f, cy - r * 0.04f))
        drawCircle(Color(0xFF1F2A44), r * 0.09f, Offset(cx + r * 0.3f, cy - r * 0.04f))
        drawArc(Color(0xFF1F2A44), 15f, 150f, false, Offset(cx - r * 0.24f, cy + r * 0.14f), Size(r * 0.48f, r * 0.3f), style = Stroke(3f, cap = StrokeCap.Round))
    }
}

/**
 * Unique animated fantasy backdrop for each Learning Category & Age Group!
 */
@Composable
fun LearningCategoryBackdrop(
    ageGroup: AgeGroup? = null,
    subject: LearningSubject? = null,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "learning_bg")
    val drift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(9000, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "bg_drift"
    )

    val colors = when {
        subject == LearningSubject.ENGLISH -> listOf(Color(0xFFE0F7FA), Color(0xFFE1F5FE), Color(0xFFF3E5F5))
        subject == LearningSubject.HINDI -> listOf(Color(0xFFFFF3E0), Color(0xFFFFE0B2), Color(0xFFFFF8E1))
        subject == LearningSubject.MATHS -> listOf(Color(0xFFE8F5E9), Color(0xFFC8E6C9), Color(0xFFE0F2F1))
        subject == LearningSubject.SCIENCE -> listOf(Color(0xFFEDE7F6), Color(0xFFE1BEE7), Color(0xFFE8EAF6))
        subject == LearningSubject.WORLD_GK -> listOf(Color(0xFFFCE4EC), Color(0xFFE3F2FD), Color(0xFFFFFDE7))
        ageGroup == AgeGroup.LITTLE_LEARNERS -> listOf(Color(0xFFFFF0F5), Color(0xFFFFF8DC), Color(0xFFE3F6FF))
        ageGroup == AgeGroup.SMART_LEARNERS -> listOf(Color(0xFFE8EEFF), Color(0xFFE0F7FA), Color(0xFFF3E5F5))
        else -> listOf(Color(0xFFE1F5FE), Color(0xFFFFF3E0), Color(0xFFFCE4EC))
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        drawRect(Brush.verticalGradient(colors))
        val w = size.width
        val h = size.height
        // Soft floating rainbow bubbles & hills
        drawCircle(Color.White.copy(alpha = 0.55f), radius = w * 0.24f, center = Offset(w * (0.14f + drift * 0.08f), h * 0.14f))
        drawCircle(SunshineYellow.copy(alpha = 0.22f), radius = w * 0.18f, center = Offset(w * (0.86f - drift * 0.06f), h * 0.2f))
        drawCircle(BerryPink.copy(alpha = 0.12f), radius = w * 0.28f, center = Offset(w * 0.2f, h * 0.82f))
        drawCircle(SkyPrimary.copy(alpha = 0.14f), radius = w * 0.34f, center = Offset(w * 0.85f, h * 0.88f))
    }
}
