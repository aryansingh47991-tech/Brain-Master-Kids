package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.GameMode
import com.example.ui.theme.BerryPink
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Magical Fantasy World animated backdrop for Home, Map, Progress & Settings:
 * Rainbow arch sky, drifting fluffy 3D clouds, pastel candy mountains,
 * floating sky islands with lollipop trees, flowers, butterflies, sparkling stars & floating bubbles!
 */
@Composable
fun MagicalFantasyHomeBackdrop(
    content: @Composable () -> Unit
) {
    val infinite = rememberInfiniteTransition(label = "fantasy_home")
    val drift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(22000, easing = LinearEasing), RepeatMode.Restart),
        label = "cloud_drift"
    )
    val floatBob by infinite.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(tween(3200, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "island_bob"
    )
    val twinkle by infinite.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1300, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "star_twinkle"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Soft magical rainbow sky gradient
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF72CAFF),
                        Color(0xFFB5E6FF),
                        Color(0xFFFFEBF4),
                        Color(0xFFFFFBE8)
                    )
                ),
                size = size
            )

            // Glowing Rainbow Arch
            val rainbowColors = listOf(
                Color(0x55FF6B8B),
                Color(0x55FFA94D),
                Color(0x55FFE066),
                Color(0x5551CF66),
                Color(0x554DABF7),
                Color(0x559775FA)
            )
            rainbowColors.forEachIndexed { idx, col ->
                val inset = -w * 0.08f + idx * 14f
                drawArc(
                    color = col,
                    startAngle = 190f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(inset, h * 0.05f + idx * 14f),
                    size = Size(w - inset * 2f, w * 0.85f),
                    style = Stroke(width = 16f, cap = StrokeCap.Round)
                )
            }

            // Drifting Fluffy Layered Clouds
            val c1x = ((w * 0.15f + drift * w * 1.15f) % (w * 1.3f)) - w * 0.15f
            val c2x = ((w * 0.72f + drift * w * 0.85f) % (w * 1.3f)) - w * 0.15f
            val c3x = ((w * 0.44f + drift * w * 0.65f) % (w * 1.3f)) - w * 0.15f
            drawFluffyCloud(Offset(c1x, h * 0.09f), w * 0.11f)
            drawFluffyCloud(Offset(c2x, h * 0.16f), w * 0.085f)
            drawFluffyCloud(Offset(c3x, h * 0.25f), w * 0.07f)

            // Floating Sky Island (Top-Right) with Lollipop Tree
            val islandY = h * 0.22f + floatBob
            drawFloatingIsland(Offset(w * 0.86f, islandY), w * 0.14f)

            // Pastel Candy Mountains in distance
            drawCandyMountain(Offset(w * 0.16f, h * 0.86f), w * 0.44f, h * 0.26f, Color(0xFFFFB8D2), Color(0xFFFFD9E8))
            drawCandyMountain(Offset(w * 0.56f, h * 0.86f), w * 0.48f, h * 0.30f, Color(0xFFC5B4FF), Color(0xFFE4DCFF))
            drawCandyMountain(Offset(w * 0.88f, h * 0.86f), w * 0.40f, h * 0.22f, Color(0xFF9BE7C4), Color(0xFFD2F8E7))

            // Lush Rolling Meadow Foreground
            drawOval(
                brush = Brush.verticalGradient(listOf(Color(0xFF69E09C), Color(0xFF28B872))),
                topLeft = Offset(-w * 0.15f, h * 0.83f),
                size = Size(w * 0.80f, h * 0.30f)
            )
            drawOval(
                brush = Brush.verticalGradient(listOf(Color(0xFF7BE89A), Color(0xFF1EA866))),
                topLeft = Offset(w * 0.32f, h * 0.85f),
                size = Size(w * 0.85f, h * 0.28f)
            )

            // Cute Blooming Wildflowers
            drawMiniFlower(Offset(w * 0.10f, h * 0.91f), 11f, BerryPink)
            drawMiniFlower(Offset(w * 0.25f, h * 0.94f), 9f, SunshineYellow)
            drawMiniFlower(Offset(w * 0.78f, h * 0.93f), 11f, Color(0xFFFF8C24))
            drawMiniFlower(Offset(w * 0.90f, h * 0.90f), 10f, GrapeViolet)

            // Fluttering Butterflies
            val bfX = w * 0.14f + sin(drift * 4f * PI).toFloat() * 34f
            val bfY = h * 0.36f + cos(drift * 6f * PI).toFloat() * 18f
            drawCuteButterfly(Offset(bfX, bfY), BerryPink, twinkle)

            val bf2X = w * 0.84f + cos(drift * 4f * PI).toFloat() * 28f
            val bf2Y = h * 0.62f + sin(drift * 6f * PI).toFloat() * 16f
            drawCuteButterfly(Offset(bf2X, bf2Y), SunshineYellow, twinkle)

            // Sparkling Stars & Floating Bubbles
            drawSparkleStar(Offset(w * 0.12f, h * 0.19f), 10f * twinkle, SunshineYellow.copy(alpha = twinkle))
            drawSparkleStar(Offset(w * 0.88f, h * 0.11f), 12f * twinkle, Color.White.copy(alpha = twinkle))
            drawSparkleStar(Offset(w * 0.50f, h * 0.08f), 8f * twinkle, SunshineYellow.copy(alpha = twinkle))

            val b1y = h * (0.95f - ((drift * 1.4f) % 0.95f))
            val b2y = h * (0.95f - (((drift + 0.45f) * 1.1f) % 0.95f))
            drawFloatingBubble(Offset(w * 0.08f, b1y), 16f)
            drawFloatingBubble(Offset(w * 0.92f, b2y), 20f)
        }
        content()
    }
}

/**
 * Six bespoke animated fantasy worlds — one dedicated environment per Game Mode!
 */
@Composable
fun GameWorldBackdrop(
    mode: GameMode,
    content: @Composable () -> Unit
) {
    val infinite = rememberInfiniteTransition(label = "world_${mode.name}")
    val drift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(20000, easing = LinearEasing), RepeatMode.Restart),
        label = "world_drift"
    )
    val twinkle by infinite.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1500, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "world_twinkle"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            when (mode) {
                GameMode.NUMBER_PUZZLE -> drawMathsCastleWorld(drift, twinkle)
                GameMode.MEMORY_MATCH -> drawAnimalJungleWorld(drift, twinkle)
                GameMode.SHAPE_PUZZLE -> drawShapeKingdomWorld(drift, twinkle)
                GameMode.FIND_DIFFERENCE -> drawAdventureVillageWorld(drift, twinkle)
                GameMode.PICTURE_PUZZLE -> drawToyWorkshopWorld(drift, twinkle)
                GameMode.LOGIC_CHALLENGE -> drawBrainGalaxyWorld(drift, twinkle)
            }
        }
        content()
    }
}

private fun DrawScope.drawMathsCastleWorld(drift: Float, twinkle: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(listOf(Color(0xFFFFD5A5), Color(0xFFFFF0DB), Color(0xFFFFFDF5))),
        size = size
    )
    drawFluffyCloud(Offset(((w * 0.2f + drift * w) % (w * 1.25f)) - w * 0.1f, h * 0.12f), w * 0.10f)
    drawFluffyCloud(Offset(((w * 0.78f + drift * w * 0.7f) % (w * 1.25f)) - w * 0.1f, h * 0.20f), w * 0.08f)

    // Fairytale Maths Castle Towers along bottom edge
    val castleColor = Color(0x38FF8C24)
    val roofColor = Color(0x458E54FF)
    drawRoundRect(castleColor, Offset(w * 0.04f, h * 0.74f), Size(w * 0.16f, h * 0.28f), CornerRadius(14f, 14f))
    drawRoundRect(castleColor, Offset(w * 0.80f, h * 0.72f), Size(w * 0.16f, h * 0.30f), CornerRadius(14f, 14f))
    drawTriangle(Offset(w * 0.12f, h * 0.64f), Offset(w * 0.02f, h * 0.75f), Offset(w * 0.22f, h * 0.75f), roofColor)
    drawTriangle(Offset(w * 0.88f, h * 0.62f), Offset(w * 0.78f, h * 0.73f), Offset(w * 0.98f, h * 0.73f), roofColor)

    // Glowing castle windows & sparkles
    drawCircle(SunshineYellow.copy(alpha = 0.55f), 10f, Offset(w * 0.12f, h * 0.82f))
    drawCircle(SunshineYellow.copy(alpha = 0.55f), 10f, Offset(w * 0.88f, h * 0.80f))
    drawSparkleStar(Offset(w * 0.14f, h * 0.28f), 12f * twinkle, TangerineOrange.copy(alpha = 0.45f))
    drawSparkleStar(Offset(w * 0.88f, h * 0.34f), 10f * twinkle, SunshineGold.copy(alpha = 0.5f))
}

private fun DrawScope.drawAnimalJungleWorld(drift: Float, twinkle: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(listOf(Color(0xFFA8F0C6), Color(0xFFE2FCEB), Color(0xFFFFFDF5))),
        size = size
    )
    // Lush Jungle Canopy Corner Fronds
    drawCircle(Color(0x3818B87A), w * 0.24f, Offset(w * 0.02f, h * 0.05f))
    drawCircle(Color(0x30129E66), w * 0.22f, Offset(w * 0.98f, h * 0.07f))
    drawCircle(Color(0x3518B87A), w * 0.26f, Offset(w * 0.06f, h * 0.95f))
    drawCircle(Color(0x3518B87A), w * 0.26f, Offset(w * 0.94f, h * 0.95f))

    // Cute hanging jungle blossoms & fluttering butterflies
    drawMiniFlower(Offset(w * 0.09f, h * 0.90f), 13f, BerryPink.copy(alpha = 0.65f))
    drawMiniFlower(Offset(w * 0.91f, h * 0.89f), 13f, SunshineYellow.copy(alpha = 0.8f))
    val bfX = w * 0.86f + sin(drift * 6f * PI).toFloat() * 20f
    val bfY = h * 0.24f + cos(drift * 4f * PI).toFloat() * 14f
    drawCuteButterfly(Offset(bfX, bfY), BerryPink.copy(alpha = 0.7f), twinkle)
}

private fun DrawScope.drawShapeKingdomWorld(drift: Float, twinkle: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(listOf(Color(0xFFC5F7E3), Color(0xFFE9F8FF), Color(0xFFFFFDF5))),
        size = size
    )
    val bob = sin(drift * 4f * PI).toFloat() * 12f
    // Floating translucent pastel geometric shapes
    drawCircle(SkyPrimary.copy(alpha = 0.16f), 42f, Offset(w * 0.12f, h * 0.20f + bob))
    drawRoundRect(
        color = TangerineOrange.copy(alpha = 0.16f),
        topLeft = Offset(w * 0.80f, h * 0.18f - bob),
        size = Size(58f, 58f),
        cornerRadius = CornerRadius(14f, 14f)
    )
    drawTriangle(
        Offset(w * 0.14f, h * 0.82f - bob),
        Offset(w * 0.06f, h * 0.92f - bob),
        Offset(w * 0.22f, h * 0.92f - bob),
        MeadowGreen.copy(alpha = 0.20f)
    )
    drawSparkleStar(Offset(w * 0.86f, h * 0.84f + bob), 24f * twinkle, SunshineYellow.copy(alpha = 0.35f))
}

private fun DrawScope.drawAdventureVillageWorld(drift: Float, twinkle: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(listOf(Color(0xFFA7DEFF), Color(0xFFE0F4FF), Color(0xFFFFFDF5))),
        size = size
    )
    drawFluffyCloud(Offset(((w * 0.18f + drift * w) % (w * 1.25f)) - w * 0.1f, h * 0.10f), w * 0.095f)
    // Gentle village hill + slowly turning windmill
    drawOval(Color(0x354CD97B), Offset(-w * 0.1f, h * 0.86f), Size(w * 1.2f, h * 0.25f))
    val millCenter = Offset(w * 0.88f, h * 0.84f)
    drawRoundRect(Color(0x40FF8C24), Offset(millCenter.x - 12f, millCenter.y), Size(24f, 56f), CornerRadius(6f, 6f))
    rotate(degrees = drift * 360f, pivot = millCenter) {
        drawLine(Color(0x552B8CFF), millCenter - Offset(34f, 0f), millCenter + Offset(34f, 0f), strokeWidth = 7f, cap = StrokeCap.Round)
        drawLine(Color(0x552B8CFF), millCenter - Offset(0f, 34f), millCenter + Offset(0f, 34f), strokeWidth = 7f, cap = StrokeCap.Round)
    }
    drawSparkleStar(Offset(w * 0.10f, h * 0.88f), 9f * twinkle, BerryPink.copy(alpha = 0.45f))
}

private fun DrawScope.drawToyWorkshopWorld(drift: Float, twinkle: Float) {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(listOf(Color(0xFFE5D7FF), Color(0xFFF6EEFF), Color(0xFFFFFDF5))),
        size = size
    )
    // Festive colorful bunting triangles near top
    val flagColors = listOf(BerryPink, SunshineYellow, SkyPrimary, MeadowGreen, TangerineOrange)
    val flagCount = 8
    val fw = w / flagCount
    for (i in 0 until flagCount) {
        val x0 = i * fw
        drawTriangle(
            Offset(x0 + 4f, 0f),
            Offset(x0 + fw - 4f, 0f),
            Offset(x0 + fw / 2f, 32f),
            flagColors[i % flagColors.size].copy(alpha = 0.22f)
        )
    }
    val bob = sin(drift * 4f * PI).toFloat() * 10f
    drawRoundRect(GrapeViolet.copy(alpha = 0.14f), Offset(w * 0.06f, h * 0.84f + bob), Size(54f, 54f), CornerRadius(14f, 14f))
    drawCircle(BerryPink.copy(alpha = 0.14f), 32f, Offset(w * 0.90f, h * 0.86f - bob))
    drawSparkleStar(Offset(w * 0.88f, h * 0.24f), 12f * twinkle, SunshineGold.copy(alpha = 0.45f))
}

private fun DrawScope.drawBrainGalaxyWorld(drift: Float, twinkle: Float) {
    val w = size.width
    val h = size.height
    // Bright dreamy lavender-indigo pastel galaxy (friendly & cheerful for kids!)
    drawRect(
        brush = Brush.verticalGradient(listOf(Color(0xFFD8D0FF), Color(0xFFEAE6FF), Color(0xFFFFFBF0))),
        size = size
    )
    // Smiling golden crescent moon top-left
    val moonC = Offset(w * 0.12f, h * 0.16f)
    drawCircle(SunshineYellow.copy(alpha = 0.55f), 28f, moonC)
    drawCircle(Color(0xFFD8D0FF), 22f, moonC + Offset(12f, -6f))

    // Pastel ringed Saturn planet bottom-right
    val satC = Offset(w * 0.86f, h * 0.86f)
    drawCircle(BerryPink.copy(alpha = 0.26f), 32f, satC)
    drawOval(
        color = SunshineGold.copy(alpha = 0.40f),
        topLeft = Offset(satC.x - 54f, satC.y - 10f),
        size = Size(108f, 22f),
        style = Stroke(width = 6f)
    )

    // Twinkling galaxy stars
    listOf(
        Offset(w * 0.88f, h * 0.18f),
        Offset(w * 0.10f, h * 0.82f),
        Offset(w * 0.48f, h * 0.10f),
        Offset(w * 0.92f, h * 0.52f)
    ).forEachIndexed { i, pos ->
        val s = (8f + (i % 3) * 3f) * twinkle
        drawSparkleStar(pos, s, if (i % 2 == 0) SunshineGold.copy(alpha = 0.65f) else GrapeViolet.copy(alpha = 0.45f))
    }
    val shootX = (drift * w * 1.4f) % (w * 1.4f)
    drawLine(
        color = SunshineYellow.copy(alpha = 0.45f),
        start = Offset(shootX, h * 0.12f),
        end = Offset(shootX - 42f, h * 0.15f),
        strokeWidth = 4f,
        cap = StrokeCap.Round
    )
}

// Reusable Cartoon Scenery Primitives
private fun DrawScope.drawFluffyCloud(center: Offset, radius: Float) {
    val shadow = Color(0x2084B6E8)
    drawCircle(shadow, radius * 0.95f, center + Offset(0f, 6f))
    drawCircle(Color.White.copy(alpha = 0.92f), radius, center)
    drawCircle(Color.White.copy(alpha = 0.92f), radius * 0.78f, center + Offset(-radius * 0.85f, radius * 0.18f))
    drawCircle(Color.White.copy(alpha = 0.92f), radius * 0.82f, center + Offset(radius * 0.85f, radius * 0.16f))
}

private fun DrawScope.drawFloatingIsland(center: Offset, width: Float) {
    // Earth cone underneath
    drawTriangle(
        Offset(center.x - width * 0.48f, center.y),
        Offset(center.x + width * 0.48f, center.y),
        Offset(center.x, center.y + width * 0.52f),
        Color(0xFFD7A86E)
    )
    // Lush green grass cap
    drawOval(
        color = MeadowGreen,
        topLeft = Offset(center.x - width * 0.54f, center.y - width * 0.14f),
        size = Size(width * 1.08f, width * 0.26f)
    )
    // Mini lollipop candy tree
    drawLine(
        color = Color(0xFF8D5B3C),
        start = Offset(center.x, center.y - width * 0.10f),
        end = Offset(center.x, center.y - width * 0.40f),
        strokeWidth = 6f,
        cap = StrokeCap.Round
    )
    drawCircle(BerryPink.copy(alpha = 0.88f), width * 0.22f, Offset(center.x, center.y - width * 0.48f))
    drawCircle(Color.White.copy(alpha = 0.35f), width * 0.08f, Offset(center.x - width * 0.06f, center.y - width * 0.54f))
}

private fun DrawScope.drawCandyMountain(baseCenter: Offset, width: Float, height: Float, color: Color, capColor: Color) {
    val peak = Offset(baseCenter.x, baseCenter.y - height)
    drawTriangle(
        peak,
        Offset(baseCenter.x - width / 2f, baseCenter.y),
        Offset(baseCenter.x + width / 2f, baseCenter.y),
        color
    )
    // Frosting snow cap
    drawTriangle(
        peak,
        Offset(baseCenter.x - width * 0.18f, peak.y + height * 0.34f),
        Offset(baseCenter.x + width * 0.18f, peak.y + height * 0.34f),
        capColor
    )
}

private fun DrawScope.drawMiniFlower(center: Offset, r: Float, petalColor: Color) {
    drawCircle(petalColor, r * 0.55f, center + Offset(0f, -r * 0.65f))
    drawCircle(petalColor, r * 0.55f, center + Offset(0f, r * 0.65f))
    drawCircle(petalColor, r * 0.55f, center + Offset(-r * 0.65f, 0f))
    drawCircle(petalColor, r * 0.55f, center + Offset(r * 0.65f, 0f))
    drawCircle(SunshineYellow, r * 0.45f, center)
}

private fun DrawScope.drawCuteButterfly(center: Offset, wingColor: Color, flap: Float) {
    val wingW = 14f * (0.65f + flap * 0.35f)
    drawOval(wingColor, Offset(center.x - wingW - 2f, center.y - 10f), Size(wingW, 14f))
    drawOval(wingColor, Offset(center.x + 2f, center.y - 10f), Size(wingW, 14f))
    drawOval(wingColor.copy(alpha = 0.8f), Offset(center.x - wingW * 0.8f - 1f, center.y + 1f), Size(wingW * 0.8f, 10f))
    drawOval(wingColor.copy(alpha = 0.8f), Offset(center.x + 1f, center.y + 1f), Size(wingW * 0.8f, 10f))
    drawLine(DeepNavy, center - Offset(0f, 8f), center + Offset(0f, 8f), strokeWidth = 3f, cap = StrokeCap.Round)
}

private fun DrawScope.drawSparkleStar(center: Offset, radius: Float, color: Color) {
    val p = Path().apply {
        moveTo(center.x, center.y - radius)
        lineTo(center.x + radius * 0.28f, center.y - radius * 0.28f)
        lineTo(center.x + radius, center.y)
        lineTo(center.x + radius * 0.28f, center.y + radius * 0.28f)
        lineTo(center.x, center.y + radius)
        lineTo(center.x - radius * 0.28f, center.y + radius * 0.28f)
        lineTo(center.x - radius, center.y)
        lineTo(center.x - radius * 0.28f, center.y - radius * 0.28f)
        close()
    }
    drawPath(p, color)
}

private fun DrawScope.drawFloatingBubble(center: Offset, radius: Float) {
    drawCircle(Color.White.copy(alpha = 0.32f), radius, center)
    drawCircle(Color.White.copy(alpha = 0.72f), radius, center, style = Stroke(2f))
    drawCircle(Color.White.copy(alpha = 0.85f), radius * 0.24f, center + Offset(-radius * 0.32f, -radius * 0.32f))
}

private fun DrawScope.drawTriangle(p1: Offset, p2: Offset, p3: Offset, color: Color) {
    val path = Path().apply {
        moveTo(p1.x, p1.y)
        lineTo(p2.x, p2.y)
        lineTo(p3.x, p3.y)
        close()
    }
    drawPath(path, color)
}

/**
 * Large 3D-extruded cartoon game logo: BRAIN MASTER KIDS
 */
@Composable
fun BrainMaster3DLogo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(
                    Brush.horizontalGradient(listOf(BerryPink, TangerineOrange, SunshineYellow))
                )
                .padding(horizontal = 14.dp, vertical = 4.dp)
        ) {
            Text(
                text = "✨ 6 MAGICAL WORLDS • 300 LEVELS ✨",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                color = Color.White
            )
        }
        Spacer(Modifier.height(6.dp))
        // 3D Extruded "BRAIN MASTER"
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = "BRAIN MASTER",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.5.sp
                ),
                color = DeepNavy.copy(alpha = 0.88f),
                textAlign = TextAlign.Center,
                modifier = Modifier.offset(x = 0.dp, y = 4.dp)
            )
            Text(
                text = "BRAIN MASTER",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.5.sp,
                    brush = Brush.verticalGradient(listOf(Color(0xFFFFF59D), SunshineYellow, TangerineOrange))
                ),
                textAlign = TextAlign.Center
            )
        }
        // 3D Pill "KIDS"
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = "KIDS",
                style = MaterialTheme.typography.displayMedium.copy(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 4.sp
                ),
                color = Color(0xFF1557B0),
                modifier = Modifier.offset(y = 3.dp)
            )
            Text(
                text = "KIDS",
                style = MaterialTheme.typography.displayMedium.copy(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 4.sp,
                    brush = Brush.verticalGradient(listOf(Color.White, Color(0xFFD6F0FF), SkyPrimary))
                )
            )
        }
    }
}
