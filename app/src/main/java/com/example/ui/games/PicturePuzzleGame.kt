package com.example.ui.games

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas as AndroidCanvas
import android.graphics.Paint
import android.graphics.RectF
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.SoundEngine
import com.example.model.Difficulty
import com.example.ui.theme.CardWhite
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GrapePale
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.SunshineYellow
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun PicturePuzzleGame(
    levelId: Int,
    variantIndex: Int,
    difficulty: Difficulty,
    restartKey: Int,
    hintTrigger: Int,
    soundEngine: SoundEngine,
    onMistake: () -> Unit,
    onComplete: () -> Unit
) {
    val context = LocalContext.current
    val gridSize = when (difficulty) {
        Difficulty.EASY -> 2
        Difficulty.MEDIUM -> 3
        Difficulty.HARD -> 4
    }
    val totalTiles = gridSize * gridSize

    val puzzleBitmap: ImageBitmap = remember(variantIndex) {
        loadOrBuildPuzzleBitmap(context, variantIndex).asImageBitmap()
    }

    // board[slotIndex] = originalPieceIndex (solved when board[i] == i for all i)
    var board by remember(levelId, difficulty, restartKey) {
        mutableStateOf(createScrambledBoard(totalTiles, levelId * 59 + difficulty.ordinal * 17 + restartKey * 7))
    }
    var selectedSlot by remember(levelId, difficulty, restartKey) { mutableStateOf<Int?>(null) }
    var hintedSlots by remember(levelId, difficulty, restartKey) { mutableStateOf<Set<Int>>(emptySet()) }
    var showPreview by remember(levelId, difficulty, restartKey) { mutableStateOf(false) }
    var moves by remember(levelId, difficulty, restartKey) { mutableIntStateOf(0) }
    var completed by remember(levelId, difficulty, restartKey) { mutableStateOf(false) }

    // Hint: automatically swaps one wrong tile into its exact right position and highlights it!
    LaunchedEffect(hintTrigger) {
        if (hintTrigger > 0 && !completed) {
            val wrongSlot = board.indices.firstOrNull { board[it] != it }
            if (wrongSlot != null) {
                val targetPiece = wrongSlot
                val currentLocOfTarget = board.indexOf(targetPiece)
                if (currentLocOfTarget >= 0 && currentLocOfTarget != wrongSlot) {
                    val mutable = board.toMutableList()
                    val temp = mutable[wrongSlot]
                    mutable[wrongSlot] = mutable[currentLocOfTarget]
                    mutable[currentLocOfTarget] = temp
                    board = mutable
                    selectedSlot = null
                    hintedSlots = setOf(wrongSlot)
                    soundEngine.playHint()
                    if (mutable.indices.all { mutable[it] == it }) {
                        completed = true
                        delay(300)
                        onComplete()
                    }
                }
            }
        }
    }

    LaunchedEffect(showPreview) {
        if (showPreview) {
            delay(2000)
            showPreview = false
        }
    }

    val correctCount = board.indices.count { board[it] == it }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = GrapePale,
            modifier = Modifier
                .widthIn(max = 500.dp)
                .fillMaxWidth()
                .border(2.dp, GrapeViolet.copy(alpha = 0.45f), RoundedCornerShape(22.dp))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Tap 2 pieces to swap!",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = DeepNavy
                    )
                    Text(
                        text = "Correct: $correctCount / $totalTiles • Moves: $moves",
                        style = MaterialTheme.typography.labelMedium,
                        color = GrapeViolet
                    )
                }

                Surface(
                    onClick = {
                        soundEngine.playTap()
                        showPreview = !showPreview
                    },
                    shape = RoundedCornerShape(50),
                    color = GrapeViolet,
                    modifier = Modifier.testTag("picture_peek_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Visibility,
                            contentDescription = "Peek completed picture",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text = if (showPreview) "Hide" else "Peek",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(14.dp))

        // Square Puzzle Board
        Box(
            modifier = Modifier
                .widthIn(max = 420.dp)
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(24.dp))
                .background(CardWhite)
                .border(4.dp, GrapeViolet, RoundedCornerShape(24.dp))
                .padding(6.dp)
        ) {
            if (showPreview) {
                Image(
                    bitmap = puzzleBitmap,
                    contentDescription = "Completed picture preview",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(18.dp))
                )
            } else {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    for (row in 0 until gridSize) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            for (col in 0 until gridSize) {
                                val slotIdx = row * gridSize + col
                                val pieceIdx = board[slotIdx]
                                val isSelected = selectedSlot == slotIdx
                                val isCorrect = pieceIdx == slotIdx
                                val isHinted = slotIdx in hintedSlots

                                Box(
                                    modifier = Modifier
                                        .testTag("picture_tile_$slotIdx")
                                        .weight(1f)
                                        .fillMaxSize()
                                        .clip(RoundedCornerShape(12.dp))
                                        .border(
                                            width = when {
                                                isSelected -> 4.dp
                                                isHinted -> 4.dp
                                                isCorrect -> 2.dp
                                                else -> 1.dp
                                            },
                                            color = when {
                                                isSelected -> SunshineYellow
                                                isHinted -> MeadowGreen
                                                isCorrect -> MeadowGreen.copy(alpha = 0.7f)
                                                else -> Color.White
                                            },
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                        .clickable(enabled = !completed) {
                                            val first = selectedSlot
                                            if (first == null) {
                                                soundEngine.playTap()
                                                selectedSlot = slotIdx
                                            } else if (first == slotIdx) {
                                                soundEngine.playTap()
                                                selectedSlot = null
                                            } else {
                                                val mutable = board.toMutableList()
                                                val tmp = mutable[first]
                                                mutable[first] = mutable[slotIdx]
                                                mutable[slotIdx] = tmp
                                                board = mutable
                                                selectedSlot = null
                                                hintedSlots = emptySet()
                                                moves++

                                                val nowCorrect = mutable[first] == first || mutable[slotIdx] == slotIdx
                                                if (nowCorrect) {
                                                    soundEngine.playMatch()
                                                } else {
                                                    soundEngine.playFlip()
                                                    if (moves > totalTiles * 2) onMistake()
                                                }

                                                if (mutable.indices.all { mutable[it] == it }) {
                                                    completed = true
                                                    onComplete()
                                                }
                                            }
                                        }
                                ) {
                                    // Draw exact cropped slice of the artwork for pieceIdx
                                    Canvas(modifier = Modifier.fillMaxSize()) {
                                        val srcRow = pieceIdx / gridSize
                                        val srcCol = pieceIdx % gridSize
                                        val tileW = puzzleBitmap.width / gridSize
                                        val tileH = puzzleBitmap.height / gridSize
                                        drawImage(
                                            image = puzzleBitmap,
                                            srcOffset = IntOffset(srcCol * tileW, srcRow * tileH),
                                            srcSize = IntSize(tileW, tileH),
                                            dstSize = IntSize(size.width.toInt().coerceAtLeast(1), size.height.toInt().coerceAtLeast(1))
                                        )
                                    }

                                    // Subtle corner indicator when locked into right place on Easy
                                    if (isCorrect && difficulty == Difficulty.EASY) {
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .padding(4.dp)
                                                .clip(RoundedCornerShape(50))
                                                .background(MeadowGreen)
                                                .padding(horizontal = 5.dp, vertical = 1.dp)
                                        ) {
                                            Text("✓", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))
        Text(
            text = if (showPreview) "Showing full picture..." else "Tip: Tap Peek anytime to see the whole image!",
            style = MaterialTheme.typography.bodySmall,
            color = MutedSlate
        )
    }
}

private fun createScrambledBoard(totalTiles: Int, seed: Int): List<Int> {
    val rng = Random(seed)
    val solved = List(totalTiles) { it }
    var candidate = solved.shuffled(rng)
    var tries = 0
    while ((candidate == solved || candidate.indices.count { candidate[it] == it } >= totalTiles - 1) && tries < 20) {
        candidate = solved.shuffled(rng)
        tries++
    }
    if (candidate == solved) {
        candidate = solved.reversed()
    }
    return candidate
}

private fun loadOrBuildPuzzleBitmap(context: android.content.Context, variantIndex: Int): Bitmap {
    // Use our 4 generated high-res storybook illustrations for variants 0..3,
    // and crisp vibrant programmatic storybook Bitmap scenes for variants 4..7!
    val drawableRes = when (variantIndex % 8) {
        0 -> R.drawable.img_puzzle_jungle_1797011063227
        1 -> R.drawable.img_puzzle_space_1797011064360
        2 -> R.drawable.img_puzzle_ocean_1797011065147
        3 -> R.drawable.img_hero_mascot_1797011063773
        else -> null
    }
    if (drawableRes != null) {
        val raw = BitmapFactory.decodeResource(context.resources, drawableRes)
        if (raw != null) {
            // Center-crop to a clean square so every tile slice has crisp 1:1 proportions
            val side = minOf(raw.width, raw.height)
            val x = (raw.width - side) / 2
            val y = (raw.height - side) / 2
            return Bitmap.createBitmap(raw, x, y, side, side)
        }
    }
    return createProgrammaticStorybookBitmap(variantIndex)
}

private fun createProgrammaticStorybookBitmap(variantIndex: Int): Bitmap {
    val size = 600
    val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    val c = AndroidCanvas(bmp)
    val p = Paint(Paint.ANTI_ALIAS_FLAG)

    when (variantIndex % 4) {
        0 -> {
            // Sunny Castle
            p.color = android.graphics.Color.parseColor("#67C6FF")
            c.drawRect(0f, 0f, 600f, 400f, p)
            p.color = android.graphics.Color.parseColor("#4CD97B")
            c.drawRect(0f, 380f, 600f, 600f, p)
            // Sun
            p.color = android.graphics.Color.parseColor("#FFD54F")
            c.drawCircle(110f, 110f, 62f, p)
            // Castle Towers
            p.color = android.graphics.Color.parseColor("#FFF3E0")
            c.drawRect(130f, 220f, 230f, 440f, p)
            c.drawRect(370f, 220f, 470f, 440f, p)
            c.drawRect(210f, 260f, 390f, 440f, p)
            // Purple Roofs
            p.color = android.graphics.Color.parseColor("#8E54FF")
            val roof1 = android.graphics.Path().apply { moveTo(115f, 220f); lineTo(180f, 120f); lineTo(245f, 220f); close() }
            val roof2 = android.graphics.Path().apply { moveTo(355f, 220f); lineTo(420f, 120f); lineTo(485f, 220f); close() }
            c.drawPath(roof1, p)
            c.drawPath(roof2, p)
            // Castle Gate
            p.color = android.graphics.Color.parseColor("#FF8C24")
            c.drawRoundRect(RectF(260f, 340f, 340f, 440f), 40f, 40f, p)
            // Flowers
            p.color = android.graphics.Color.parseColor("#FF4D8D")
            c.drawCircle(90f, 500f, 28f, p)
            c.drawCircle(510f, 510f, 32f, p)
            p.color = android.graphics.Color.parseColor("#FFC107")
            c.drawCircle(90f, 500f, 12f, p)
            c.drawCircle(510f, 510f, 14f, p)
        }
        1 -> {
            // Rainbow Train
            p.color = android.graphics.Color.parseColor("#81D4FA")
            c.drawRect(0f, 0f, 600f, 420f, p)
            p.color = android.graphics.Color.parseColor("#66BB6A")
            c.drawRect(0f, 410f, 600f, 600f, p)
            // Rainbow stripes
            val rbColors = listOf("#FF5252", "#FF9800", "#FFEB3B", "#4CAF50", "#2196F3")
            rbColors.forEachIndexed { i, hex ->
                p.color = android.graphics.Color.parseColor(hex)
                p.style = Paint.Style.STROKE
                p.strokeWidth = 22f
                val inset = 40f + i * 22f
                c.drawArc(RectF(inset, inset, 600f - inset, 620f - inset), 180f, 180f, false, p)
            }
            p.style = Paint.Style.FILL
            // Engine + Cars
            p.color = android.graphics.Color.parseColor("#FF5252")
            c.drawRoundRect(RectF(80f, 290f, 250f, 430f), 20f, 20f, p)
            p.color = android.graphics.Color.parseColor("#FFC107")
            c.drawRoundRect(RectF(270f, 310f, 410f, 430f), 20f, 20f, p)
            p.color = android.graphics.Color.parseColor("#8E54FF")
            c.drawRoundRect(RectF(430f, 310f, 550f, 430f), 20f, 20f, p)
            // Wheels
            p.color = android.graphics.Color.parseColor("#1D2A44")
            listOf(125f, 210f, 315f, 375f, 470f, 520f).forEach { x ->
                c.drawCircle(x, 445f, 28f, p)
            }
        }
        2 -> {
            // Happy Dinosaurs
            p.color = android.graphics.Color.parseColor("#FFE082")
            c.drawRect(0f, 0f, 600f, 360f, p)
            p.color = android.graphics.Color.parseColor("#81C784")
            c.drawRect(0f, 350f, 600f, 600f, p)
            // Volcano
            p.color = android.graphics.Color.parseColor("#8D6E63")
            val vol = android.graphics.Path().apply { moveTo(350f, 360f); lineTo(470f, 130f); lineTo(590f, 360f); close() }
            c.drawPath(vol, p)
            // Cute Green Dino
            p.color = android.graphics.Color.parseColor("#18B87A")
            c.drawOval(RectF(110f, 280f, 320f, 460f), p)
            c.drawRoundRect(RectF(230f, 150f, 300f, 330f), 30f, 30f, p)
            c.drawCircle(295f, 165f, 52f, p)
            // Dino spots & eye
            p.color = android.graphics.Color.parseColor("#FFC107")
            c.drawCircle(180f, 350f, 22f, p)
            c.drawCircle(230f, 390f, 18f, p)
            p.color = android.graphics.Color.WHITE
            c.drawCircle(312f, 155f, 14f, p)
            p.color = android.graphics.Color.BLACK
            c.drawCircle(316f, 155f, 7f, p)
        }
        else -> {
            // Fruit Garden
            p.color = android.graphics.Color.parseColor("#B3E5FC")
            c.drawRect(0f, 0f, 600f, 600f, p)
            p.color = android.graphics.Color.parseColor("#FF5252")
            c.drawCircle(165f, 180f, 90f, p) // Apple
            p.color = android.graphics.Color.parseColor("#FFC107")
            c.drawCircle(435f, 180f, 90f, p) // Orange/Lemon
            p.color = android.graphics.Color.parseColor("#8E54FF")
            c.drawCircle(165f, 430f, 88f, p) // Berry
            p.color = android.graphics.Color.parseColor("#18B87A")
            c.drawCircle(435f, 430f, 88f, p) // Melon
            p.color = android.graphics.Color.WHITE
            listOf(165f to 180f, 435f to 180f, 165f to 430f, 435f to 430f).forEach { (x, y) ->
                c.drawCircle(x - 24f, y - 14f, 12f, p)
                c.drawCircle(x + 24f, y - 14f, 12f, p)
            }
        }
    }
    return bmp
}
