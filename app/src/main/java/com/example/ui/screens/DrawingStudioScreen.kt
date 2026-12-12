package com.example.ui.screens

import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Redo
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SoundEngine
import com.example.audio.VoiceEngine
import com.example.ui.components.LearningCategoryBackdrop
import com.example.ui.components.PlayfulButton
import com.example.ui.components.PlayfulIconCircleButton
import com.example.ui.theme.BerryPink
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenDark
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.TangerineOrange
import java.io.File
import java.io.FileOutputStream
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

private data class DrawStroke(
    val points: List<Offset>,
    val color: Color,
    val widthPx: Float
)

private data class CanvasSticker(
    val emoji: String,
    val pos: Offset
)

private enum class StudioTemplate(val label: String) {
    FREE_DRAW("🎨 Free Draw"),
    ABC_TRACE("🔤 ABC Trace"),
    HINDI_TRACE("🪷 Hindi Trace"),
    NUM_TRACE("🔢 0–9 Trace"),
    COLOR_PAGE("🦋 Coloring")
}

@Composable
fun DrawingStudioScreen(
    drawingsSavedCount: Int,
    soundEngine: SoundEngine,
    voiceEngine: VoiceEngine,
    onArtworkSaved: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current

    var template by remember { mutableStateOf(StudioTemplate.FREE_DRAW) }
    val abcLetters = remember { ('A'..'Z').map { it.toString() } }
    val hindiLetters = remember { listOf("अ", "आ", "इ", "ई", "उ", "क", "ख", "ग", "घ", "च", "प", "म", "र", "स") }
    val digits = remember { (0..9).map { it.toString() } }
    val coloringPages = remember { listOf("Butterfly", "Star", "House", "Flower") }

    var guideIdx by remember { mutableIntStateOf(0) }
    val palette = remember {
        listOf(
            Color(0xFFFF3D5A), Color(0xFFFF9100), Color(0xFFFFD600),
            Color(0xFF43A047), Color(0xFF1CB0F6), Color(0xFF8E24AA),
            Color(0xFFEC407A), Color(0xFF795548), Color(0xFF1F2A44), Color.White
        )
    }
    var selectedColor by remember { mutableStateOf(palette[0]) }
    var brushWidth by remember { mutableFloatStateOf(16f) }
    var activeSticker by remember { mutableStateOf<String?>(null) }
    var statusBanner by remember { mutableStateOf("Pick a color, trace letters, or stamp cute stickers! ✨") }

    val strokes = remember { mutableStateListOf<DrawStroke>() }
    val redoStack = remember { mutableStateListOf<DrawStroke>() }
    val activePoints = remember { mutableStateListOf<Offset>() }
    val stickers = remember { mutableStateListOf<CanvasSticker>() }

    val currentGuideText = when (template) {
        StudioTemplate.ABC_TRACE -> abcLetters[guideIdx % abcLetters.size]
        StudioTemplate.HINDI_TRACE -> hindiLetters[guideIdx % hindiLetters.size]
        StudioTemplate.NUM_TRACE -> digits[guideIdx % digits.size]
        StudioTemplate.COLOR_PAGE -> coloringPages[guideIdx % coloringPages.size]
        StudioTemplate.FREE_DRAW -> ""
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LearningCategoryBackdrop()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 780.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PlayfulIconCircleButton(
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    containerColor = Color.White,
                    iconTint = InkDark,
                    testTag = "drawing_back",
                    onClick = onBack
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "🎨 Writing & Drawing Studio",
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Saved Artworks: $drawingsSavedCount • $statusBanner",
                        style = MaterialTheme.typography.labelSmall,
                        color = InkMuted,
                        maxLines = 1
                    )
                }
                PlayfulIconCircleButton(
                    icon = Icons.AutoMirrored.Filled.Undo,
                    contentDescription = "Undo",
                    containerColor = Color.White,
                    iconTint = InkDark,
                    onClick = {
                        if (strokes.isNotEmpty()) {
                            soundEngine.playTap()
                            redoStack.add(strokes.removeAt(strokes.lastIndex))
                        }
                    }
                )
                PlayfulIconCircleButton(
                    icon = Icons.AutoMirrored.Filled.Redo,
                    contentDescription = "Redo",
                    containerColor = Color.White,
                    iconTint = InkDark,
                    onClick = {
                        if (redoStack.isNotEmpty()) {
                            soundEngine.playTap()
                            strokes.add(redoStack.removeAt(redoStack.lastIndex))
                        }
                    }
                )
                PlayfulIconCircleButton(
                    icon = Icons.Default.Delete,
                    contentDescription = "Clear canvas",
                    containerColor = BerryPink,
                    iconTint = Color.White,
                    onClick = {
                        soundEngine.playTap()
                        strokes.clear()
                        redoStack.clear()
                        stickers.clear()
                        statusBanner = "Fresh clean canvas ready!"
                    }
                )
            }

            // Mode switcher tabs
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(StudioTemplate.entries) { mode ->
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .clickable {
                                soundEngine.playTap()
                                template = mode
                                guideIdx = 0
                                activeSticker = null
                            },
                        shape = RoundedCornerShape(14.dp),
                        color = if (template == mode) BerryPink else Color.White,
                        border = BorderStroke(1.5.dp, BerryPink.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = mode.label,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (template == mode) Color.White else InkDark,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Guide Selector Bar (for Tracing & Coloring)
            if (template != StudioTemplate.FREE_DRAW) {
                val options = when (template) {
                    StudioTemplate.ABC_TRACE -> abcLetters
                    StudioTemplate.HINDI_TRACE -> hindiLetters
                    StudioTemplate.NUM_TRACE -> digits
                    StudioTemplate.COLOR_PAGE -> coloringPages
                    StudioTemplate.FREE_DRAW -> emptyList()
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(options.indices.toList()) { idx ->
                        val item = options[idx]
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    soundEngine.playTap()
                                    guideIdx = idx
                                    strokes.clear()
                                    voiceEngine.speakHindi(item)
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = if (guideIdx == idx) SkyPrimary else Color.White
                        ) {
                            Text(
                                text = item,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                color = if (guideIdx == idx) Color.White else InkDark,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }

            // Interactive Drawing Canvas Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .testTag("drawing_canvas_card"),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(3.dp, SkyPrimary.copy(alpha = 0.6f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    // Tracing Letter Ghost Guide
                    if (template == StudioTemplate.ABC_TRACE || template == StudioTemplate.HINDI_TRACE || template == StudioTemplate.NUM_TRACE) {
                        Text(
                            text = currentGuideText,
                            fontSize = 180.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0x22000000),
                            modifier = Modifier.align(Alignment.Center),
                            textAlign = TextAlign.Center
                        )
                    }

                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(selectedColor, brushWidth, activeSticker) {
                                detectTapGestures { offset ->
                                    val st = activeSticker
                                    if (st != null) {
                                        soundEngine.playMatch()
                                        stickers.add(CanvasSticker(st, offset))
                                    } else {
                                        redoStack.clear()
                                        strokes.add(DrawStroke(listOf(offset, offset + Offset(1f, 1f)), selectedColor, brushWidth))
                                    }
                                }
                            }
                            .pointerInput(selectedColor, brushWidth, activeSticker) {
                                detectDragGestures(
                                    onDragStart = { start ->
                                        if (activeSticker == null) {
                                            redoStack.clear()
                                            activePoints.clear()
                                            activePoints.add(start)
                                        }
                                    },
                                    onDrag = { change, _ ->
                                        if (activeSticker == null) {
                                            change.consume()
                                            activePoints.add(change.position)
                                        }
                                    },
                                    onDragEnd = {
                                        if (activeSticker == null && activePoints.isNotEmpty()) {
                                            strokes.add(DrawStroke(activePoints.toList(), selectedColor, brushWidth))
                                            activePoints.clear()
                                        }
                                    }
                                )
                            }
                    ) {
                        // Draw Coloring Page Outlines
                        if (template == StudioTemplate.COLOR_PAGE) {
                            drawColoringPageOutline(currentGuideText)
                        }

                        // Draw completed strokes
                        strokes.forEach { stroke ->
                            if (stroke.points.size >= 2) {
                                val path = Path().apply {
                                    moveTo(stroke.points.first().x, stroke.points.first().y)
                                    for (i in 1 until stroke.points.size) {
                                        lineTo(stroke.points[i].x, stroke.points[i].y)
                                    }
                                }
                                drawPath(
                                    path = path,
                                    color = stroke.color,
                                    style = Stroke(width = stroke.widthPx, cap = StrokeCap.Round, join = StrokeJoin.Round)
                                )
                            }
                        }
                        // Draw active live stroke
                        if (activePoints.size >= 2) {
                            val path = Path().apply {
                                moveTo(activePoints.first().x, activePoints.first().y)
                                for (i in 1 until activePoints.size) {
                                    lineTo(activePoints[i].x, activePoints[i].y)
                                }
                            }
                            drawPath(
                                path = path,
                                color = selectedColor,
                                style = Stroke(width = brushWidth, cap = StrokeCap.Round, join = StrokeJoin.Round)
                            )
                        }
                    }

                    // Render stamped stickers
                    stickers.forEach { st ->
                        Text(
                            text = st.emoji,
                            fontSize = 36.sp,
                            modifier = Modifier.padding(
                                start = (st.pos.x / 3f).coerceAtLeast(0f).dp,
                                top = (st.pos.y / 3f).coerceAtLeast(0f).dp
                            )
                        )
                    }
                }
            }

            // Color Palette & Eraser
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items(palette) { color ->
                    val isEraser = color == Color.White
                    val isSel = selectedColor == color && activeSticker == null
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(color)
                            .border(
                                width = if (isSel) 4.dp else 2.dp,
                                color = if (isSel) InkDark else Color(0xFFB0BEC5),
                                shape = CircleShape
                            )
                            .clickable {
                                soundEngine.playTap()
                                activeSticker = null
                                selectedColor = color
                                statusBanner = if (isEraser) "Eraser selected!" else "Brush ready!"
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        if (isEraser) Text("🧽", fontSize = 18.sp)
                    }
                }
            }

            // Brush Sizes + Stickers + Save Artwork button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf(8f to "S", 18f to "M", 30f to "L").forEach { (w, lbl) ->
                    Surface(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .clickable {
                                soundEngine.playTap()
                                activeSticker = null
                                brushWidth = w
                            },
                        shape = CircleShape,
                        color = if (brushWidth == w && activeSticker == null) SkyPrimary else Color.White
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = lbl,
                                color = if (brushWidth == w && activeSticker == null) Color.White else InkDark,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
                listOf("⭐", "🦋", "🌈", "❤️").forEach { sticker ->
                    Surface(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .clickable {
                                soundEngine.playTap()
                                activeSticker = if (activeSticker == sticker) null else sticker
                                statusBanner = if (activeSticker != null) "Tap canvas to stamp $sticker!" else "Brush mode!"
                            },
                        shape = CircleShape,
                        color = if (activeSticker == sticker) SunshineGold else Color.White
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(sticker, fontSize = 18.sp)
                        }
                    }
                }
                Spacer(Modifier.weight(1f))
                PlayfulButton(
                    text = "Save +15🪙",
                    icon = Icons.Default.Save,
                    containerColor = MeadowGreen,
                    shadowColor = MeadowGreenDark,
                    testTag = "save_artwork_button",
                    onClick = {
                        // Save real PNG snapshot locally in app files directory
                        runCatching {
                            val dir = File(context.filesDir, "artworks").apply { mkdirs() }
                            val file = File(dir, "art_${System.currentTimeMillis()}.png")
                            val bmp = Bitmap.createBitmap(600, 600, Bitmap.Config.ARGB_8888)
                            val c = android.graphics.Canvas(bmp)
                            c.drawColor(android.graphics.Color.WHITE)
                            val paint = android.graphics.Paint().apply {
                                isAntiAlias = true
                                style = android.graphics.Paint.Style.STROKE
                                strokeCap = android.graphics.Paint.Cap.ROUND
                            }
                            strokes.forEach { s ->
                                paint.color = s.color.toArgb()
                                paint.strokeWidth = s.widthPx
                                for (i in 1 until s.points.size) {
                                    c.drawLine(s.points[i - 1].x, s.points[i - 1].y, s.points[i].x, s.points[i].y, paint)
                                }
                            }
                            FileOutputStream(file).use { out ->
                                bmp.compress(Bitmap.CompressFormat.PNG, 90, out)
                            }
                        }
                        onArtworkSaved()
                        voiceEngine.speakHindi("वाह! आपकी सुंदर ड्राइंग सेव हो गई! आपने पंद्रह कॉइन्स जीते!")
                        statusBanner = "Saved to your Art Gallery! +15 Coins 🪙"
                    }
                )
            }
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawColoringPageOutline(pageName: String) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = min(size.width, size.height) * 0.34f
    val outline = Stroke(width = 6f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    val ink = Color(0xFF455A64)
    when (pageName) {
        "Butterfly" -> {
            drawOval(ink, Offset(cx - r * 1.05f, cy - r * 0.85f), Size(r * 0.95f, r * 0.85f), style = outline)
            drawOval(ink, Offset(cx + r * 0.1f, cy - r * 0.85f), Size(r * 0.95f, r * 0.85f), style = outline)
            drawOval(ink, Offset(cx - r * 0.8f, cy + r * 0.05f), Size(r * 0.72f, r * 0.7f), style = outline)
            drawOval(ink, Offset(cx + r * 0.08f, cy + r * 0.05f), Size(r * 0.72f, r * 0.7f), style = outline)
            drawOval(ink, Offset(cx - r * 0.16f, cy - r * 0.5f), Size(r * 0.32f, r * 1.15f), style = outline)
        }
        "Star" -> {
            val path = Path()
            for (i in 0 until 10) {
                val rad = if (i % 2 == 0) r else r * 0.46f
                val a = (i * 36.0 - 90.0) * PI / 180.0
                val x = cx + (cos(a) * rad).toFloat()
                val y = cy + (sin(a) * rad).toFloat()
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            path.close()
            drawPath(path, ink, style = outline)
        }
        "House" -> {
            drawRect(ink, Offset(cx - r * 0.75f, cy - r * 0.05f), Size(r * 1.5f, r * 0.95f), style = outline)
            val roof = Path().apply {
                moveTo(cx - r * 0.95f, cy - r * 0.05f)
                lineTo(cx, cy - r * 0.98f)
                lineTo(cx + r * 0.95f, cy - r * 0.05f)
                close()
            }
            drawPath(roof, ink, style = outline)
            drawRect(ink, Offset(cx - r * 0.2f, cy + r * 0.35f), Size(r * 0.4f, r * 0.55f), style = outline)
        }
        else -> { // Flower
            for (i in 0 until 6) {
                val a = (i * 60.0) * PI / 180.0
                drawCircle(ink, r * 0.38f, Offset(cx + (cos(a) * r * 0.56f).toFloat(), cy + (sin(a) * r * 0.56f).toFloat()), style = outline)
            }
            drawCircle(ink, r * 0.36f, Offset(cx, cy), style = outline)
        }
    }
}
