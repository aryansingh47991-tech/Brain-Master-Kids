package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MascotAccessory
import com.example.model.MascotCharacter
import com.example.model.MascotMood
import com.example.ui.theme.BerryPink
import com.example.ui.theme.CardWhite
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Adorable 3D-shaded animated mascot family:
 * - Fuzzy (Fox)
 * - Pandi (Baby Panda)
 * - Bobo (Cute Bunny)
 * - Leo (Baby Lion)
 *
 * Reacts expressively with dancing bounce, tilt, happy eyes, and accessory!
 */
@Composable
fun AnimatedMascotCharacter(
    character: MascotCharacter,
    mood: MascotMood = MascotMood.WELCOMING,
    accessory: MascotAccessory? = null,
    modifier: Modifier = Modifier,
    size: Dp = 104.dp
) {
    val infinite = rememberInfiniteTransition(label = "mascot_${character.name}")

    val isExcited = mood == MascotMood.SOLVED || mood == MascotMood.LEVEL_UNLOCKED || mood == MascotMood.REWARD_EARNED
    val isWrong = mood == MascotMood.WRONG

    val bounceY by infinite.animateFloat(
        initialValue = if (isExcited) -8f else -3f,
        targetValue = if (isExcited) 3f else 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(if (isExcited) 340 else 1050, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mascot_bounce"
    )

    val danceTilt by infinite.animateFloat(
        initialValue = when {
            isWrong -> -7f
            isExcited -> -6f
            else -> -2.5f
        },
        targetValue = when {
            isWrong -> 7f
            isExcited -> 6f
            else -> 2.5f
        },
        animationSpec = infiniteRepeatable(
            animation = tween(if (isWrong) 240 else if (isExcited) 380 else 1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mascot_tilt"
    )

    Box(
        modifier = modifier
            .size(size)
            .offset(y = bounceY.dp)
            .rotate(danceTilt),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            when (character) {
                MascotCharacter.FUZZY -> drawFuzzyFox(mood)
                MascotCharacter.PANDI -> drawPandiPanda(mood)
                MascotCharacter.BOBO -> drawBoboBunny(mood)
                MascotCharacter.LEO -> drawLeoLion(mood)
            }
        }

        if (accessory != null) {
            Text(
                text = accessory.emoji,
                fontSize = (size.value * 0.25f).sp,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(y = (-4).dp)
            )
        }

        if (isExcited) {
            Text(
                text = if (mood == MascotMood.REWARD_EARNED) "✨" else "⭐",
                fontSize = (size.value * 0.20f).sp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 2.dp, y = 4.dp)
            )
        }
    }
}

private fun DrawScope.drawGroundShadow() {
    drawOval(
        color = Color(0x221D2A44),
        topLeft = Offset(size.width * 0.22f, size.height * 0.87f),
        size = Size(size.width * 0.56f, size.height * 0.10f)
    )
}

private fun DrawScope.drawExpressiveEyesAndSmile(
    leftEye: Offset,
    rightEye: Offset,
    eyeR: Float,
    mouthCenter: Offset,
    mood: MascotMood,
    noseColor: Color
) {
    val happyEyes = mood == MascotMood.SOLVED || mood == MascotMood.LEVEL_UNLOCKED || mood == MascotMood.REWARD_EARNED
    if (happyEyes) {
        // Joyful curved smiling eyes ^ ^
        val stroke = Stroke(width = (eyeR * 0.48f).coerceAtLeast(3f), cap = StrokeCap.Round)
        drawArc(
            color = DeepNavy,
            startAngle = 200f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(leftEye.x - eyeR, leftEye.y - eyeR * 0.6f),
            size = Size(eyeR * 2f, eyeR * 1.6f),
            style = stroke
        )
        drawArc(
            color = DeepNavy,
            startAngle = 200f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(rightEye.x - eyeR, rightEye.y - eyeR * 0.6f),
            size = Size(eyeR * 2f, eyeR * 1.6f),
            style = stroke
        )
    } else {
        // Glossy 3D cartoon eyes with twin specular highlights
        drawCircle(DeepNavy, eyeR, leftEye)
        drawCircle(DeepNavy, eyeR, rightEye)
        drawCircle(Color.White, eyeR * 0.36f, leftEye + Offset(-eyeR * 0.28f, -eyeR * 0.28f))
        drawCircle(Color.White, eyeR * 0.36f, rightEye + Offset(-eyeR * 0.28f, -eyeR * 0.28f))
        drawCircle(Color.White.copy(alpha = 0.7f), eyeR * 0.16f, leftEye + Offset(eyeR * 0.28f, eyeR * 0.28f))
        drawCircle(Color.White.copy(alpha = 0.7f), eyeR * 0.16f, rightEye + Offset(eyeR * 0.28f, eyeR * 0.28f))
    }

    // Rosy cheeks
    drawOval(
        color = Color(0xFFFF7DA8).copy(alpha = 0.48f),
        topLeft = Offset(leftEye.x - eyeR * 1.55f, leftEye.y + eyeR * 0.85f),
        size = Size(eyeR * 1.7f, eyeR * 1.0f)
    )
    drawOval(
        color = Color(0xFFFF7DA8).copy(alpha = 0.48f),
        topLeft = Offset(rightEye.x - eyeR * 0.15f, rightEye.y + eyeR * 0.85f),
        size = Size(eyeR * 1.7f, eyeR * 1.0f)
    )

    // Cute button nose
    drawOval(
        color = noseColor,
        topLeft = Offset(mouthCenter.x - eyeR * 0.65f, mouthCenter.y - eyeR * 1.15f),
        size = Size(eyeR * 1.3f, eyeR * 0.88f)
    )
    drawCircle(Color.White.copy(alpha = 0.45f), eyeR * 0.22f, Offset(mouthCenter.x - eyeR * 0.18f, mouthCenter.y - eyeR * 0.82f))

    // Expressive cute smile
    val mouthStroke = Stroke(width = (eyeR * 0.36f).coerceAtLeast(2.5f), cap = StrokeCap.Round)
    when (mood) {
        MascotMood.WRONG -> {
            // Gentle cute "oh!" rounded mouth (never angry or sad)
            drawCircle(
                color = Color(0xFFD14B72),
                radius = eyeR * 0.42f,
                center = mouthCenter + Offset(0f, eyeR * 0.45f)
            )
        }
        MascotMood.SOLVED, MascotMood.LEVEL_UNLOCKED, MascotMood.REWARD_EARNED -> {
            // Big open laughing smile!
            drawArc(
                color = Color(0xFFD14B72),
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = true,
                topLeft = Offset(mouthCenter.x - eyeR * 1.05f, mouthCenter.y - eyeR * 0.15f),
                size = Size(eyeR * 2.1f, eyeR * 1.5f)
            )
            drawArc(
                color = DeepNavy,
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(mouthCenter.x - eyeR * 1.05f, mouthCenter.y - eyeR * 0.15f),
                size = Size(eyeR * 2.1f, eyeR * 1.5f),
                style = mouthStroke
            )
        }
        else -> {
            // Warm storybook smile
            drawArc(
                color = DeepNavy,
                startAngle = 15f,
                sweepAngle = 150f,
                useCenter = false,
                topLeft = Offset(mouthCenter.x - eyeR * 0.95f, mouthCenter.y - eyeR * 0.25f),
                size = Size(eyeR * 1.9f, eyeR * 1.2f),
                style = mouthStroke
            )
        }
    }
}

private fun DrawScope.drawFuzzyFox(mood: MascotMood) {
    val w = size.width
    val h = size.height
    drawGroundShadow()

    // Fluffy fox tail peeking on right
    drawOval(
        brush = Brush.radialGradient(listOf(Color(0xFFFFA544), TangerineOrange)),
        topLeft = Offset(w * 0.62f, h * 0.56f),
        size = Size(w * 0.32f, h * 0.24f)
    )
    drawOval(
        color = Color(0xFFFFF7E6),
        topLeft = Offset(w * 0.79f, h * 0.58f),
        size = Size(w * 0.15f, h * 0.14f)
    )

    // Chubby body
    drawOval(
        brush = Brush.verticalGradient(listOf(Color(0xFFFF9F40), Color(0xFFE86A17))),
        topLeft = Offset(w * 0.26f, h * 0.54f),
        size = Size(w * 0.48f, h * 0.36f)
    )
    drawOval(
        color = Color(0xFFFFF5E1),
        topLeft = Offset(w * 0.36f, h * 0.62f),
        size = Size(w * 0.28f, h * 0.24f)
    )

    // Pointed Fox Ears
    val leftEar = Path().apply {
        moveTo(w * 0.22f, h * 0.36f)
        lineTo(w * 0.16f, h * 0.12f)
        lineTo(w * 0.40f, h * 0.25f)
        close()
    }
    val rightEar = Path().apply {
        moveTo(w * 0.78f, h * 0.36f)
        lineTo(w * 0.84f, h * 0.12f)
        lineTo(w * 0.60f, h * 0.25f)
        close()
    }
    drawPath(leftEar, Color(0xFFE86A17))
    drawPath(rightEar, Color(0xFFE86A17))

    val innerLeft = Path().apply {
        moveTo(w * 0.25f, h * 0.33f)
        lineTo(w * 0.21f, h * 0.18f)
        lineTo(w * 0.36f, h * 0.26f)
        close()
    }
    val innerRight = Path().apply {
        moveTo(w * 0.75f, h * 0.33f)
        lineTo(w * 0.79f, h * 0.18f)
        lineTo(w * 0.64f, h * 0.26f)
        close()
    }
    drawPath(innerLeft, Color(0xFFFFE0B2))
    drawPath(innerRight, Color(0xFFFFE0B2))

    // 3D Shaded Fox Head
    drawOval(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFFB257), TangerineOrange, Color(0xFFD96400)),
            center = Offset(w * 0.44f, h * 0.34f),
            radius = w * 0.46f
        ),
        topLeft = Offset(w * 0.17f, h * 0.21f),
        size = Size(w * 0.66f, h * 0.48f)
    )

    // Cream fox cheek fur
    drawOval(
        color = Color(0xFFFFF7E6),
        topLeft = Offset(w * 0.19f, h * 0.44f),
        size = Size(w * 0.32f, h * 0.23f)
    )
    drawOval(
        color = Color(0xFFFFF7E6),
        topLeft = Offset(w * 0.49f, h * 0.44f),
        size = Size(w * 0.32f, h * 0.23f)
    )

    drawExpressiveEyesAndSmile(
        leftEye = Offset(w * 0.38f, h * 0.44f),
        rightEye = Offset(w * 0.62f, h * 0.44f),
        eyeR = w * 0.064f,
        mouthCenter = Offset(w * 0.50f, h * 0.56f),
        mood = mood,
        noseColor = DeepNavy
    )
}

private fun DrawScope.drawPandiPanda(mood: MascotMood) {
    val w = size.width
    val h = size.height
    drawGroundShadow()

    // Round black panda ears
    drawCircle(Color(0xFF263248), w * 0.13f, Offset(w * 0.24f, h * 0.23f))
    drawCircle(Color(0xFF263248), w * 0.13f, Offset(w * 0.76f, h * 0.23f))
    drawCircle(Color(0xFF3E4E68), w * 0.06f, Offset(w * 0.24f, h * 0.23f))
    drawCircle(Color(0xFF3E4E68), w * 0.06f, Offset(w * 0.76f, h * 0.23f))

    // Cute chubby body + paws
    drawOval(
        color = Color(0xFF263248),
        topLeft = Offset(w * 0.24f, h * 0.56f),
        size = Size(w * 0.52f, h * 0.34f)
    )
    drawOval(
        color = Color(0xFFFFFFFF),
        topLeft = Offset(w * 0.34f, h * 0.61f),
        size = Size(w * 0.32f, h * 0.26f)
    )

    // Tiny green bamboo leaf on tummy
    drawOval(
        color = MeadowGreen,
        topLeft = Offset(w * 0.64f, h * 0.66f),
        size = Size(w * 0.16f, h * 0.08f)
    )

    // 3D glossy white Panda Head
    drawOval(
        brush = Brush.radialGradient(
            colors = listOf(Color.White, Color(0xFFF3F6FC), Color(0xFFDDE5F2)),
            center = Offset(w * 0.44f, h * 0.34f),
            radius = w * 0.45f
        ),
        topLeft = Offset(w * 0.18f, h * 0.20f),
        size = Size(w * 0.64f, h * 0.50f)
    )

    // Cute dark panda eye patches
    drawOval(
        color = Color(0xFF263248),
        topLeft = Offset(w * 0.26f, h * 0.36f),
        size = Size(w * 0.20f, h * 0.17f)
    )
    drawOval(
        color = Color(0xFF263248),
        topLeft = Offset(w * 0.54f, h * 0.36f),
        size = Size(w * 0.20f, h * 0.17f)
    )

    // White eye gleam inside dark patches if not happy-closed
    val happy = mood == MascotMood.SOLVED || mood == MascotMood.LEVEL_UNLOCKED || mood == MascotMood.REWARD_EARNED
    if (!happy) {
        drawCircle(Color.White, w * 0.068f, Offset(w * 0.37f, h * 0.44f))
        drawCircle(Color.White, w * 0.068f, Offset(w * 0.63f, h * 0.44f))
    }

    drawExpressiveEyesAndSmile(
        leftEye = Offset(w * 0.37f, h * 0.44f),
        rightEye = Offset(w * 0.63f, h * 0.44f),
        eyeR = w * 0.052f,
        mouthCenter = Offset(w * 0.50f, h * 0.57f),
        mood = mood,
        noseColor = Color(0xFF263248)
    )
}

private fun DrawScope.drawBoboBunny(mood: MascotMood) {
    val w = size.width
    val h = size.height
    drawGroundShadow()

    // Tall cute Bunny Ears
    drawOval(
        brush = Brush.verticalGradient(listOf(Color(0xFFFFF8FB), Color(0xFFF6D9E7))),
        topLeft = Offset(w * 0.25f, h * 0.04f),
        size = Size(w * 0.18f, h * 0.36f)
    )
    drawOval(
        color = Color(0xFFFF9EC0),
        topLeft = Offset(w * 0.295f, h * 0.09f),
        size = Size(w * 0.09f, h * 0.24f)
    )
    drawOval(
        brush = Brush.verticalGradient(listOf(Color(0xFFFFF8FB), Color(0xFFF6D9E7))),
        topLeft = Offset(w * 0.57f, h * 0.04f),
        size = Size(w * 0.18f, h * 0.36f)
    )
    drawOval(
        color = Color(0xFFFF9EC0),
        topLeft = Offset(w * 0.615f, h * 0.09f),
        size = Size(w * 0.09f, h * 0.24f)
    )

    // Chubby bunny body + pink bow
    drawOval(
        brush = Brush.verticalGradient(listOf(Color(0xFFFFF7FB), Color(0xFFF7D7E8))),
        topLeft = Offset(w * 0.26f, h * 0.58f),
        size = Size(w * 0.48f, h * 0.32f)
    )
    drawCircle(BerryPink, w * 0.055f, Offset(w * 0.50f, h * 0.69f))

    // Soft cream-pink Bunny Head
    drawOval(
        brush = Brush.radialGradient(
            colors = listOf(Color.White, Color(0xFFFFF0F6), Color(0xFFF3CFE0)),
            center = Offset(w * 0.45f, h * 0.40f),
            radius = w * 0.42f
        ),
        topLeft = Offset(w * 0.19f, h * 0.27f),
        size = Size(w * 0.62f, h * 0.44f)
    )

    drawExpressiveEyesAndSmile(
        leftEye = Offset(w * 0.38f, h * 0.47f),
        rightEye = Offset(w * 0.62f, h * 0.47f),
        eyeR = w * 0.060f,
        mouthCenter = Offset(w * 0.50f, h * 0.58f),
        mood = mood,
        noseColor = BerryPink
    )
}

private fun DrawScope.drawLeoLion(mood: MascotMood) {
    val w = size.width
    val h = size.height
    drawGroundShadow()

    // Cute body
    drawOval(
        brush = Brush.verticalGradient(listOf(Color(0xFFFFD54F), Color(0xFFF9A825))),
        topLeft = Offset(w * 0.26f, h * 0.58f),
        size = Size(w * 0.48f, h * 0.32f)
    )
    drawOval(
        color = Color(0xFFFFF3C4),
        topLeft = Offset(w * 0.36f, h * 0.64f),
        size = Size(w * 0.28f, h * 0.22f)
    )

    // Fluffy scalloped golden-orange lion mane (12 puffs around head!)
    val cx = w * 0.50f
    val cy = h * 0.44f
    val maneOrbit = w * 0.27f
    for (i in 0 until 12) {
        val angle = (i * 2.0 * PI) / 12.0
        val px = cx + (cos(angle) * maneOrbit).toFloat()
        val py = cy + (sin(angle) * maneOrbit * 0.92).toFloat()
        drawCircle(
            color = if (i % 2 == 0) Color(0xFFE67E22) else Color(0xFFD35400),
            radius = w * 0.115f,
            center = Offset(px, py)
        )
    }

    // Little round ears
    drawCircle(SunshineGold, w * 0.09f, Offset(w * 0.28f, h * 0.24f))
    drawCircle(SunshineGold, w * 0.09f, Offset(w * 0.72f, h * 0.24f))
    drawCircle(Color(0xFFFFECB3), w * 0.045f, Offset(w * 0.28f, h * 0.24f))
    drawCircle(Color(0xFFFFECB3), w * 0.045f, Offset(w * 0.72f, h * 0.24f))

    // 3D Shaded Lion Face
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFFE57F), SunshineYellow, SunshineGold),
            center = Offset(w * 0.44f, h * 0.38f),
            radius = w * 0.34f
        ),
        radius = w * 0.255f,
        center = Offset(cx, cy)
    )

    drawExpressiveEyesAndSmile(
        leftEye = Offset(w * 0.40f, h * 0.42f),
        rightEye = Offset(w * 0.60f, h * 0.42f),
        eyeR = w * 0.055f,
        mouthCenter = Offset(w * 0.50f, h * 0.53f),
        mood = mood,
        noseColor = Color(0xFF79421B)
    )
}

/**
 * Live interactive mascot reaction strip shown during gameplay so the child's chosen pal
 * cheers when starting, encourages gently on mistakes, and celebrates solving!
 */
@Composable
fun MascotReactionBanner(
    character: MascotCharacter,
    accessory: MascotAccessory,
    mood: MascotMood,
    message: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = CardWhite.copy(alpha = 0.94f),
        shadowElevation = 4.dp,
        modifier = modifier
            .fillMaxWidth()
            .border(2.5.dp, character.accentColor.copy(alpha = 0.75f), RoundedCornerShape(22.dp))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AnimatedMascotCharacter(
                character = character,
                mood = mood,
                accessory = accessory,
                size = 54.dp
            )
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${character.displayName} the ${character.species}",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = character.accentColor
                )
                AnimatedContent(
                    targetState = message,
                    transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(150)) },
                    label = "mascot_speech"
                ) { text ->
                    Text(
                        text = text,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = DeepNavy,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
