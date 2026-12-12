package com.example.ui.games

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.audio.SoundEngine
import com.example.model.Difficulty
import com.example.ui.theme.BerryPink
import com.example.ui.theme.CardWhite
import com.example.ui.theme.CoralRed
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowPale
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SoftBorder
import com.example.ui.theme.SunshinePale
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.TangerineOrange
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.random.Random

enum class PuzzleShapeType(val label: String, val fillColor: Color) {
    CIRCLE("Circle", SkyPrimary),
    SQUARE("Square", TangerineOrange),
    TRIANGLE("Triangle", MeadowGreen),
    STAR("Star", SunshineYellow),
    DIAMOND("Diamond", BerryPink),
    HEXAGON("Hexagon", GrapeViolet),
    PENTAGON("Pentagon", Color(0xFF00B8D4)),
    HEART("Heart", CoralRed)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ShapePuzzleGame(
    levelId: Int,
    variantIndex: Int,
    difficulty: Difficulty,
    restartKey: Int,
    hintTrigger: Int,
    soundEngine: SoundEngine,
    onMistake: () -> Unit,
    onComplete: () -> Unit
) {
    val shapeCount = when (difficulty) {
        Difficulty.EASY -> 4
        Difficulty.MEDIUM -> 6
        Difficulty.HARD -> 8
    }

    val targetShapes = remember(levelId, variantIndex, difficulty, restartKey) {
        val all = PuzzleShapeType.entries
        if (shapeCount == 4 && variantIndex == 0) {
            listOf(PuzzleShapeType.CIRCLE, PuzzleShapeType.SQUARE, PuzzleShapeType.TRIANGLE, PuzzleShapeType.STAR)
        } else {
            val rng = Random(levelId * 53 + difficulty.ordinal * 19 + restartKey * 7)
            all.shuffled(rng).take(shapeCount)
        }
    }

    val trayShapes = remember(levelId, variantIndex, difficulty, restartKey) {
        val rng = Random(levelId * 89 + difficulty.ordinal * 23 + restartKey * 13)
        var shuffled = targetShapes.shuffled(rng)
        if (shuffled == targetShapes) shuffled = targetShapes.reversed()
        shuffled
    }

    var selectedShape by remember(levelId, difficulty, restartKey) { mutableStateOf<PuzzleShapeType?>(null) }
    var matchedShapes by remember(levelId, difficulty, restartKey) { mutableStateOf<Set<PuzzleShapeType>>(emptySet()) }
    var wrongSlot by remember(levelId, difficulty, restartKey) { mutableStateOf<PuzzleShapeType?>(null) }
    var hintedShape by remember(levelId, difficulty, restartKey) { mutableStateOf<PuzzleShapeType?>(null) }
    var completed by remember(levelId, difficulty, restartKey) { mutableStateOf(false) }

    // Touch & Mouse Drag-and-Drop tracking in root coordinates
    var rootBounds by remember { mutableStateOf(Rect.Zero) }
    val slotBounds = remember(levelId, difficulty, restartKey) { mutableStateMapOf<PuzzleShapeType, Rect>() }
    val pieceBounds = remember(levelId, difficulty, restartKey) { mutableStateMapOf<PuzzleShapeType, Rect>() }
    var draggingShape by remember(levelId, difficulty, restartKey) { mutableStateOf<PuzzleShapeType?>(null) }
    var dragRootPosition by remember(levelId, difficulty, restartKey) { mutableStateOf(Offset.Zero) }
    var hoveredDropSlot by remember(levelId, difficulty, restartKey) { mutableStateOf<PuzzleShapeType?>(null) }

    LaunchedEffect(hintTrigger) {
        if (hintTrigger > 0 && !completed) {
            val nextMissing = targetShapes.firstOrNull { it !in matchedShapes }
            if (nextMissing != null) {
                selectedShape = nextMissing
                hintedShape = nextMissing
                soundEngine.playHint()
            }
        }
    }

    LaunchedEffect(wrongSlot) {
        if (wrongSlot != null) {
            delay(450)
            wrongSlot = null
        }
    }

    fun tryPlaceShape(piece: PuzzleShapeType, target: PuzzleShapeType) {
        if (completed || target in matchedShapes) return
        if (piece == target) {
            val updated = matchedShapes + target
            matchedShapes = updated
            selectedShape = null
            hintedShape = null
            soundEngine.playCorrect()
            if (updated.size == targetShapes.size) {
                completed = true
                onComplete()
            }
        } else {
            wrongSlot = target
            soundEngine.playWrong()
            onMistake()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .onGloballyPositioned { rootBounds = it.boundsInRoot() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MeadowPale,
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxWidth()
                    .border(2.dp, MeadowGreen.copy(alpha = 0.5f), RoundedCornerShape(22.dp))
            ) {
                Text(
                    text = when {
                        draggingShape != null -> "Drop the ${draggingShape!!.label} onto its shadow!"
                        selectedShape != null -> "Now tap the ${selectedShape!!.label} shadow slot!"
                        else -> "Drag a shape onto its shadow — or tap shape, then tap shadow!"
                    },
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = DeepNavy,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(14.dp)
                )
            }

            Spacer(Modifier.height(16.dp))

            // Target Silhouette Board
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = CardWhite,
                shadowElevation = 4.dp,
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxWidth()
                    .border(3.dp, SoftBorder, RoundedCornerShape(28.dp))
            ) {
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    targetShapes.forEach { target ->
                        val isMatched = target in matchedShapes
                        val isHintTarget = hintedShape == target
                        val isWrong = wrongSlot == target
                        val isDragHover = hoveredDropSlot == target && !isMatched
                        val slotScale by animateFloatAsState(
                            targetValue = when {
                                isDragHover -> 1.12f
                                isMatched -> 1.05f
                                isHintTarget -> 1.08f
                                else -> 1f
                            },
                            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                            label = "slot_scale"
                        )

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .testTag("shape_slot_${target.name.lowercase()}")
                                .onGloballyPositioned { coords ->
                                    slotBounds[target] = coords.boundsInRoot()
                                }
                                .scale(slotScale)
                                .pointerHoverIcon(if (!isMatched) PointerIcon.Hand else PointerIcon.Default)
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    when {
                                        isMatched -> MeadowPale
                                        isDragHover -> SunshinePale
                                        isWrong -> CoralRed.copy(alpha = 0.2f)
                                        isHintTarget -> SunshinePale
                                        else -> Color(0xFFF3F6FC)
                                    }
                                )
                                .border(
                                    width = if (isHintTarget || isMatched || isDragHover) 3.dp else 2.dp,
                                    color = when {
                                        isMatched -> MeadowGreen
                                        isDragHover -> SkyPrimary
                                        isWrong -> CoralRed
                                        isHintTarget -> SunshineYellow
                                        else -> SoftBorder
                                    },
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .clickable(enabled = !isMatched && !completed) {
                                    val pick = selectedShape
                                    if (pick == null) {
                                        soundEngine.playTap()
                                    } else {
                                        tryPlaceShape(pick, target)
                                    }
                                }
                                .padding(12.dp)
                        ) {
                            ShapeGraphic(
                                type = target,
                                isSilhouette = !isMatched,
                                size = 64.dp
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = if (isMatched) "✓ ${target.label}" else target.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isMatched) MeadowGreen else MutedSlate
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                text = "Colorful Shapes Tray (${matchedShapes.size}/${targetShapes.size} placed)",
                style = MaterialTheme.typography.titleSmall,
                color = MutedSlate
            )

            Spacer(Modifier.height(10.dp))

            // Draggable & Tappable Colorful Shapes Tray (works with Touch & Mouse!)
            FlowRow(
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                trayShapes.forEach { shape ->
                    val isPlaced = shape in matchedShapes
                    val isSelected = selectedShape == shape
                    val isBeingDragged = draggingShape == shape
                    val scale by animateFloatAsState(
                        targetValue = when {
                            isPlaced -> 0.78f
                            isBeingDragged -> 0.90f
                            isSelected -> 1.14f
                            else -> 1f
                        },
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                        label = "tray_scale"
                    )

                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = if (isPlaced) Color(0xFFE9EEF7) else CardWhite,
                        shadowElevation = if (isPlaced || isBeingDragged) 0.dp else if (isSelected) 8.dp else 4.dp,
                        modifier = Modifier
                            .testTag("shape_piece_${shape.name.lowercase()}")
                            .onGloballyPositioned { coords ->
                                pieceBounds[shape] = coords.boundsInRoot()
                            }
                            .scale(scale)
                            .pointerHoverIcon(if (!isPlaced) PointerIcon.Hand else PointerIcon.Default)
                            .border(
                                width = if (isSelected) 4.dp else 2.dp,
                                color = if (isSelected) SunshineYellow else SoftBorder,
                                shape = RoundedCornerShape(22.dp)
                            )
                            .clickable(enabled = !isPlaced && !completed) {
                                soundEngine.playTap()
                                selectedShape = shape
                            }
                            .pointerInput(shape, isPlaced, completed) {
                                if (isPlaced || completed) return@pointerInput
                                detectDragGestures(
                                    onDragStart = { localOffset ->
                                        val origin = pieceBounds[shape]?.topLeft ?: Offset.Zero
                                        draggingShape = shape
                                        selectedShape = shape
                                        dragRootPosition = origin + localOffset
                                        soundEngine.playTap()
                                    },
                                    onDrag = { change, dragAmount ->
                                        change.consume()
                                        dragRootPosition += dragAmount
                                        val hit = slotBounds.entries.firstOrNull { (slotType, rect) ->
                                            slotType !in matchedShapes && rect.inflate(24f).contains(dragRootPosition)
                                        }?.key
                                        hoveredDropSlot = hit
                                    },
                                    onDragEnd = {
                                        val dropSlot = slotBounds.entries.firstOrNull { (slotType, rect) ->
                                            slotType !in matchedShapes && rect.inflate(28f).contains(dragRootPosition)
                                        }?.key
                                        if (dropSlot != null) {
                                            tryPlaceShape(shape, dropSlot)
                                        }
                                        draggingShape = null
                                        hoveredDropSlot = null
                                    },
                                    onDragCancel = {
                                        draggingShape = null
                                        hoveredDropSlot = null
                                    }
                                )
                            }
                    ) {
                        Box(
                            modifier = Modifier.padding(14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            ShapeGraphic(
                                type = shape,
                                isSilhouette = false,
                                alpha = when {
                                    isPlaced -> 0.25f
                                    isBeingDragged -> 0.35f
                                    else -> 1f
                                },
                                size = 58.dp
                            )
                        }
                    }
                }
            }
        }

        // Floating dragged shape visual following touch finger or PC mouse cursor!
        val activeDrag = draggingShape
        if (activeDrag != null) {
            val localX = (dragRootPosition.x - rootBounds.left).roundToInt() - 96
            val localY = (dragRootPosition.y - rootBounds.top).roundToInt() - 96
            Box(
                modifier = Modifier
                    .offset { IntOffset(localX, localY) }
                    .size(78.dp),
                contentAlignment = Alignment.Center
            ) {
                ShapeGraphic(
                    type = activeDrag,
                    isSilhouette = false,
                    size = 72.dp
                )
            }
        }
    }
}

@Composable
fun ShapeGraphic(
    type: PuzzleShapeType,
    isSilhouette: Boolean,
    size: Dp = 64.dp,
    alpha: Float = 1f
) {
    Canvas(modifier = Modifier.size(size)) {
        val fill = if (isSilhouette) Color(0xFFCED8EC) else type.fillColor.copy(alpha = alpha)
        val strokeColor = if (isSilhouette) Color(0xFF93A3C2) else DeepNavy.copy(alpha = 0.22f * alpha)
        val strokeStyle = if (isSilhouette) {
            Stroke(
                width = 4f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
            )
        } else {
            Stroke(width = 4f)
        }

        drawPuzzleShape(type, fill, strokeColor, strokeStyle)
    }
}

private fun DrawScope.drawPuzzleShape(
    type: PuzzleShapeType,
    fill: Color,
    strokeColor: Color,
    strokeStyle: Stroke
) {
    val w = size.width
    val h = size.height
    val cx = w / 2f
    val cy = h / 2f
    val pad = w * 0.10f

    when (type) {
        PuzzleShapeType.CIRCLE -> {
            drawCircle(fill, radius = w * 0.40f, center = Offset(cx, cy))
            drawCircle(strokeColor, radius = w * 0.40f, center = Offset(cx, cy), style = strokeStyle)
        }
        PuzzleShapeType.SQUARE -> {
            val side = w - pad * 2
            drawRoundRect(
                color = fill,
                topLeft = Offset(pad, pad),
                size = Size(side, side),
                cornerRadius = CornerRadius(14f, 14f)
            )
            drawRoundRect(
                color = strokeColor,
                topLeft = Offset(pad, pad),
                size = Size(side, side),
                cornerRadius = CornerRadius(14f, 14f),
                style = strokeStyle
            )
        }
        PuzzleShapeType.TRIANGLE -> {
            val p = Path().apply {
                moveTo(cx, pad)
                lineTo(w - pad, h - pad)
                lineTo(pad, h - pad)
                close()
            }
            drawPath(p, fill, style = Fill)
            drawPath(p, strokeColor, style = strokeStyle)
        }
        PuzzleShapeType.STAR -> {
            val p = createStarPath(cx, cy, w * 0.43f, w * 0.20f, 5)
            drawPath(p, fill, style = Fill)
            drawPath(p, strokeColor, style = strokeStyle)
        }
        PuzzleShapeType.DIAMOND -> {
            val p = Path().apply {
                moveTo(cx, pad)
                lineTo(w - pad, cy)
                lineTo(cx, h - pad)
                lineTo(pad, cy)
                close()
            }
            drawPath(p, fill, style = Fill)
            drawPath(p, strokeColor, style = strokeStyle)
        }
        PuzzleShapeType.HEXAGON -> {
            val p = createPolygonPath(cx, cy, w * 0.41f, 6)
            drawPath(p, fill, style = Fill)
            drawPath(p, strokeColor, style = strokeStyle)
        }
        PuzzleShapeType.PENTAGON -> {
            val p = createPolygonPath(cx, cy, w * 0.41f, 5)
            drawPath(p, fill, style = Fill)
            drawPath(p, strokeColor, style = strokeStyle)
        }
        PuzzleShapeType.HEART -> {
            val p = Path().apply {
                moveTo(cx, h * 0.84f)
                cubicTo(w * 0.08f, h * 0.56f, w * 0.08f, h * 0.16f, cx, h * 0.34f)
                cubicTo(w * 0.92f, h * 0.16f, w * 0.92f, h * 0.56f, cx, h * 0.84f)
                close()
            }
            drawPath(p, fill, style = Fill)
            drawPath(p, strokeColor, style = strokeStyle)
        }
    }
}

private fun createPolygonPath(cx: Float, cy: Float, radius: Float, sides: Int): Path {
    val path = Path()
    for (i in 0 until sides) {
        val angle = -PI / 2.0 + (2.0 * PI * i / sides)
        val x = cx + (radius * cos(angle)).toFloat()
        val y = cy + (radius * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}

private fun createStarPath(cx: Float, cy: Float, outerR: Float, innerR: Float, points: Int): Path {
    val path = Path()
    for (i in 0 until points * 2) {
        val r = if (i % 2 == 0) outerR else innerR
        val angle = -PI / 2.0 + (PI * i / points)
        val x = cx + (r * cos(angle)).toFloat()
        val y = cy + (r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}
