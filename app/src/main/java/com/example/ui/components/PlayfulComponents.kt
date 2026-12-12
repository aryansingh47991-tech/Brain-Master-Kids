package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.draw.scale
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MascotAccessory
import com.example.ui.theme.CardWhite
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SkyLight
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SoftBorder
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange

/**
 * Tactile chunky cartoon 3D button with bottom bevel shadow that presses down smoothly on tap.
 */
@Composable
fun BouncyCartoonButton(
    text: String,
    color: Color,
    shadowColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    textColor: Color = Color.White,
    height: Dp = 56.dp,
    cornerRadius: Dp = 22.dp,
    enabled: Boolean = true,
    testTag: String? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val isHovered by interactionSource.collectIsHoveredAsState()
    val pressOffset by animateDpAsState(
        targetValue = when {
            isPressed && enabled -> 4.dp
            isHovered && enabled -> (-1).dp
            else -> 0.dp
        },
        label = "btn_press"
    )
    val hoverScale by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (isHovered && enabled && !isPressed) 1.02f else 1f,
        label = "btn_hover_scale"
    )

    val actualColor = if (enabled) color else Color(0xFFBDC6D9)
    val actualShadow = if (enabled) shadowColor else Color(0xFF96A2BA)

    Box(
        modifier = modifier
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .scale(hoverScale)
            .defaultMinSize(minWidth = 48.dp, minHeight = height + 6.dp)
            .pointerHoverIcon(if (enabled) PointerIcon.Hand else PointerIcon.Default)
            .hoverable(interactionSource = interactionSource, enabled = enabled)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = onClick
            )
    ) {
        // 3D bottom ledge shadow
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .offset(y = 5.dp)
                .clip(RoundedCornerShape(cornerRadius))
                .background(actualShadow)
        )
        // Main top face
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .offset(y = pressOffset)
                .clip(RoundedCornerShape(cornerRadius))
                .background(
                    Brush.verticalGradient(
                        listOf(
                            actualColor.copy(alpha = if (isHovered) 1f else 0.96f),
                            actualColor
                        )
                    )
                )
                .border(
                    width = if (isHovered && enabled) 3.dp else 2.dp,
                    color = Color.White.copy(alpha = if (isHovered) 0.7f else 0.35f),
                    shape = RoundedCornerShape(cornerRadius)
                ),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                if (icon != null) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = textColor,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    ),
                    color = textColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun RoundIconActionButton(
    icon: ImageVector,
    contentDescription: String,
    backgroundColor: Color,
    iconTint: Color = Color.White,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    testTag: String? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val hoverScale by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (isHovered) 1.07f else 1f,
        label = "round_hover_scale"
    )
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = backgroundColor,
        shadowElevation = if (isHovered) 7.dp else 4.dp,
        interactionSource = interactionSource,
        modifier = modifier
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .scale(hoverScale)
            .pointerHoverIcon(PointerIcon.Hand)
            .hoverable(interactionSource)
            .size(size)
            .border(
                width = if (isHovered) 3.dp else 2.dp,
                color = Color.White.copy(alpha = if (isHovered) 0.9f else 0.65f),
                shape = CircleShape
            )
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = iconTint,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun StatBadgePill(
    emoji: String,
    value: String,
    containerColor: Color,
    borderColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(containerColor)
            .border(2.dp, borderColor, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = emoji, fontSize = 16.sp)
        Spacer(Modifier.width(5.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
            color = DeepNavy
        )
    }
}

/**
 * Animated cartoon Owl Mascot ("Hootie") drawn in crisp Compose Canvas,
 * complete with gentle bobbing, blinking eyes, flapping wing, and equipped accessory!
 */
@Composable
fun AnimatedOwlMascot(
    accessory: MascotAccessory,
    modifier: Modifier = Modifier,
    size: Dp = 110.dp,
    cheering: Boolean = false
) {
    val infinite = rememberInfiniteTransition(label = "owl_anim")
    val bob by infinite.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            animation = tween(if (cheering) 380 else 1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "owl_bob"
    )
    val blink by infinite.animateFloat(
        initialValue = 1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3200),
            repeatMode = RepeatMode.Restart
        ),
        label = "owl_blink"
    )

    Box(
        modifier = modifier
            .size(size)
            .offset(y = bob.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val cy = h * 0.56f

            // Soft ground shadow
            drawOval(
                color = Color(0x22000000),
                topLeft = Offset(w * 0.24f, h * 0.88f),
                size = Size(w * 0.52f, h * 0.10f)
            )

            // Little orange feet
            drawOval(
                color = TangerineOrange,
                topLeft = Offset(w * 0.30f, h * 0.80f),
                size = Size(w * 0.16f, h * 0.11f)
            )
            drawOval(
                color = TangerineOrange,
                topLeft = Offset(w * 0.54f, h * 0.80f),
                size = Size(w * 0.16f, h * 0.11f)
            )

            // Cute wings
            drawOval(
                color = Color(0xFF7B48EA),
                topLeft = Offset(w * 0.08f, if (cheering) h * 0.34f else h * 0.45f),
                size = Size(w * 0.22f, h * 0.34f)
            )
            drawOval(
                color = Color(0xFF7B48EA),
                topLeft = Offset(w * 0.70f, if (cheering) h * 0.34f else h * 0.45f),
                size = Size(w * 0.22f, h * 0.34f)
            )

            // Round chubby owl body
            drawOval(
                color = GrapeViolet,
                topLeft = Offset(w * 0.18f, h * 0.22f),
                size = Size(w * 0.64f, h * 0.64f)
            )

            // Ear tufts
            val leftEar = Path().apply {
                moveTo(w * 0.23f, h * 0.32f)
                lineTo(w * 0.18f, h * 0.16f)
                lineTo(w * 0.35f, h * 0.24f)
                close()
            }
            val rightEar = Path().apply {
                moveTo(w * 0.77f, h * 0.32f)
                lineTo(w * 0.82f, h * 0.16f)
                lineTo(w * 0.65f, h * 0.24f)
                close()
            }
            drawPath(leftEar, Color(0xFF7B48EA))
            drawPath(rightEar, Color(0xFF7B48EA))

            // Cream tummy patch
            drawOval(
                color = Color(0xFFFFF5DC),
                topLeft = Offset(w * 0.30f, h * 0.54f),
                size = Size(w * 0.40f, h * 0.29f)
            )

            // Big friendly white eye circles
            val eyeRadius = w * 0.135f
            val leftEyeCenter = Offset(w * 0.37f, cy - h * 0.12f)
            val rightEyeCenter = Offset(w * 0.63f, cy - h * 0.12f)
            drawCircle(Color.White, eyeRadius, leftEyeCenter)
            drawCircle(Color.White, eyeRadius, rightEyeCenter)
            drawCircle(DeepNavy.copy(alpha = 0.2f), eyeRadius, leftEyeCenter, style = Stroke(2f))
            drawCircle(DeepNavy.copy(alpha = 0.2f), eyeRadius, rightEyeCenter, style = Stroke(2f))

            // Pupils + sparkle
            val pupilR = eyeRadius * 0.54f * blink
            drawCircle(DeepNavy, pupilR, leftEyeCenter + Offset(2f, 1f))
            drawCircle(DeepNavy, pupilR, rightEyeCenter + Offset(-2f, 1f))
            drawCircle(Color.White, pupilR * 0.34f, leftEyeCenter + Offset(-3f, -4f))
            drawCircle(Color.White, pupilR * 0.34f, rightEyeCenter + Offset(-5f, -4f))

            // Rosy cheeks
            drawOval(
                color = Color(0xFFFF8DB3).copy(alpha = 0.55f),
                topLeft = Offset(w * 0.22f, h * 0.49f),
                size = Size(w * 0.12f, h * 0.07f)
            )
            drawOval(
                color = Color(0xFFFF8DB3).copy(alpha = 0.55f),
                topLeft = Offset(w * 0.66f, h * 0.49f),
                size = Size(w * 0.12f, h * 0.07f)
            )

            // Golden beak
            val beak = Path().apply {
                moveTo(cx - w * 0.06f, h * 0.50f)
                lineTo(cx + w * 0.06f, h * 0.50f)
                lineTo(cx, h * 0.59f)
                close()
            }
            drawPath(beak, SunshineYellow)
            drawPath(beak, SunshineGold, style = Stroke(2f))

            // Subtle tummy feather scallops
            drawRoundRect(
                color = Color(0xFFE8D5B0),
                topLeft = Offset(cx - w * 0.09f, h * 0.65f),
                size = Size(w * 0.06f, h * 0.03f),
                cornerRadius = CornerRadius(8f, 8f)
            )
            drawRoundRect(
                color = Color(0xFFE8D5B0),
                topLeft = Offset(cx + w * 0.03f, h * 0.65f),
                size = Size(w * 0.06f, h * 0.03f),
                cornerRadius = CornerRadius(8f, 8f)
            )
        }

        // Equipped accessory badge perched neatly on top of owl's head
        Text(
            text = accessory.emoji,
            fontSize = (size.value * 0.28f).sp,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-2).dp)
        )
    }
}

@Composable
fun StarRow(
    stars: Int,
    maxStars: Int = 3,
    starSize: Dp = 20.dp,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..maxStars) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = if (i <= stars) "Earned star" else "Empty star",
                tint = if (i <= stars) SunshineYellow else Color(0xFFD8DFEE),
                modifier = Modifier.size(starSize)
            )
        }
    }
}

/**
 * Shared Gameplay Top HUD containing Level Info, Coins, Hint, Sound, Restart, and Pause buttons.
 */
@Composable
fun GameplayTopHud(
    title: String,
    subtitle: String,
    accentColor: Color,
    coins: Int,
    freeHintsLeft: Int,
    soundEnabled: Boolean,
    musicEnabled: Boolean,
    onHintClick: () -> Unit,
    onSoundToggle: () -> Unit,
    onMusicToggle: () -> Unit,
    onRestartClick: () -> Unit,
    onPauseClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            RoundIconActionButton(
                icon = Icons.Rounded.Pause,
                contentDescription = "Pause game",
                backgroundColor = SkyPrimary,
                onClick = onPauseClick,
                size = 48.dp,
                testTag = "hud_pause_button"
            )

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = DeepNavy,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = accentColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            RoundIconActionButton(
                icon = if (musicEnabled) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                contentDescription = if (musicEnabled) "Mute music" else "Enable music",
                backgroundColor = if (musicEnabled) GrapeViolet else Color(0xFF95A3BC),
                onClick = onMusicToggle,
                size = 48.dp,
                testTag = "hud_music_button"
            )

            RoundIconActionButton(
                icon = if (soundEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                contentDescription = if (soundEnabled) "Mute sound effects" else "Enable sound effects",
                backgroundColor = if (soundEnabled) MeadowGreen else Color(0xFF95A3BC),
                onClick = onSoundToggle,
                size = 48.dp,
                testTag = "hud_sound_button"
            )

            RoundIconActionButton(
                icon = Icons.Rounded.Refresh,
                contentDescription = "Restart level",
                backgroundColor = TangerineOrange,
                onClick = onRestartClick,
                size = 48.dp,
                testTag = "hud_restart_button"
            )
        }

        // Secondary compact action bar: Coins + Hint button
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatBadgePill(
                emoji = "🪙",
                value = coins.toString(),
                containerColor = CardWhite,
                borderColor = SunshineYellow
            )

            Surface(
                onClick = onHintClick,
                shape = RoundedCornerShape(50),
                color = SunshineYellow,
                shadowElevation = 3.dp,
                modifier = Modifier
                    .testTag("hud_hint_button")
                    .defaultMinSize(minHeight = 48.dp)
                    .border(2.dp, Color.White, RoundedCornerShape(50))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = "Use hint",
                        tint = DeepNavy,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (freeHintsLeft > 0) "Hint (Free)" else "Hint (5🪙)",
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepNavy
                    )
                }
            }
        }
    }
}

@Composable
fun StorybookBackground(
    topColor: Color = SkyLight,
    bottomColor: Color = Color(0xFFFFFDF5),
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(topColor, bottomColor)
                )
            )
    ) {
        // Playful floating pastel bubbles
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = Color.White.copy(alpha = 0.45f),
                radius = size.width * 0.24f,
                center = Offset(size.width * 0.12f, size.height * 0.10f)
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.35f),
                radius = size.width * 0.18f,
                center = Offset(size.width * 0.88f, size.height * 0.18f)
            )
            drawCircle(
                color = SunshineYellow.copy(alpha = 0.12f),
                radius = size.width * 0.28f,
                center = Offset(size.width * 0.90f, size.height * 0.85f)
            )
            drawCircle(
                color = MeadowGreen.copy(alpha = 0.10f),
                radius = size.width * 0.22f,
                center = Offset(size.width * 0.08f, size.height * 0.82f)
            )
        }
        content()
    }
}

@Composable
fun PlayfulButton(
    text: String,
    icon: ImageVector? = null,
    containerColor: Color = SkyPrimary,
    shadowColor: Color = Color(0xFF1565C0),
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    testTag: String? = null,
    onClick: () -> Unit
) {
    BouncyCartoonButton(
        text = text,
        color = containerColor,
        shadowColor = shadowColor,
        onClick = onClick,
        modifier = modifier,
        icon = icon,
        height = 52.dp,
        cornerRadius = 20.dp,
        enabled = enabled,
        testTag = testTag
    )
}

@Composable
fun PlayfulIconCircleButton(
    icon: ImageVector,
    contentDescription: String,
    containerColor: Color,
    iconTint: Color = Color.White,
    testTag: String? = null,
    onClick: () -> Unit
) {
    RoundIconActionButton(
        icon = icon,
        contentDescription = contentDescription,
        backgroundColor = containerColor,
        iconTint = iconTint,
        onClick = onClick,
        testTag = testTag
    )
}

@Composable
fun CartoonMascot(
    mascot: com.example.model.MascotCharacter,
    mood: com.example.model.MascotMood = com.example.model.MascotMood.WELCOMING,
    accessory: MascotAccessory? = null,
    size: Dp = 104.dp,
    modifier: Modifier = Modifier
) {
    AnimatedMascotCharacter(
        character = mascot,
        mood = mood,
        accessory = accessory,
        modifier = modifier,
        size = size
    )
}

@Composable
fun MascotReactionBanner(
    mascot: com.example.model.MascotCharacter,
    mood: com.example.model.MascotMood,
    message: String,
    accessory: MascotAccessory,
    modifier: Modifier = Modifier
) {
    MascotReactionBanner(
        character = mascot,
        accessory = accessory,
        mood = mood,
        message = message,
        modifier = modifier
    )
}
