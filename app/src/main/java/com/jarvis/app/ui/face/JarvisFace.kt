package com.jarvis.app.ui.face

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import com.jarvis.app.ui.theme.JarvisBlack
import com.jarvis.app.ui.theme.JarvisDeepGreen
import com.jarvis.app.ui.theme.JarvisGreen
import kotlin.math.sin

/**
 * Procedural pixel face, drawn with simple shapes so it can animate per state.
 */
@Composable
fun JarvisFace(
    state: JarvisState,
    modifier: Modifier = Modifier
) {
    val t = rememberAnimationTime()
    val particles = remember { MatrixParticles() }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .border(1.dp, JarvisGreen.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
            .background(JarvisDeepGreen, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            particles.draw(this, t)
            drawScanBar(t)
            drawFaceBase(state, t)
            drawScanlines()
        }
    }
}

private fun DrawScope.drawFaceBase(state: JarvisState, t: Float) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val faceH = size.height * 0.78f
    val faceW = size.height * 0.62f

    drawCircle(
        color = JarvisGreen.copy(alpha = 0.10f + 0.05f * pulse(state, t)),
        radius = faceW * 0.9f,
        center = Offset(cx, cy)
    )

    val cell = faceW / 14f
    val glitch = if (state == JarvisState.THINKING && (t * 7f).toInt() % 9 == 0) cell * 0.5f else 0f
    for (gx in -7..6) {
        for (gy in -9..9) {
            val nx = gx / 7f
            val ny = gy / 9f
            if (nx * nx / 0.85f + ny * ny > 1f) continue
            val px = cx + gx * cell + glitch
            val py = cy + gy * cell
            drawRect(
                color = JarvisBlack.copy(alpha = 0.95f),
                topLeft = Offset(px, py),
                size = Size(cell * 0.92f, cell * 0.92f)
            )
            if (nx * nx / 0.85f + ny * ny > 0.72f) {
                drawRect(
                    color = JarvisGreen.copy(alpha = 0.18f),
                    topLeft = Offset(px, py),
                    size = Size(cell * 0.92f, cell * 0.92f)
                )
            }
        }
    }

    drawEyes(state, cx, cy, cell, t)
    drawMouth(state, cx, cy, cell, t)
}

private fun DrawScope.drawEyes(state: JarvisState, cx: Float, cy: Float, cell: Float, t: Float) {
    val eyeOpen = when (state) {
        JarvisState.IDLE -> if ((t * 0.6f) % 4f > 3.8f) 0.15f else 1f
        JarvisState.LISTENING -> 1.15f
        JarvisState.THINKING -> 0.6f + 0.3f * sin(t * 4f)
        JarvisState.SPEAKING -> 1f
    }
    val eyeY = cy - cell * 1.5f
    val eyeDx = cell * 2.8f
    val h = cell * 1.1f * eyeOpen
    for (side in listOf(-1f, 1f)) {
        drawRect(
            color = JarvisGreen,
            topLeft = Offset(cx + side * eyeDx - cell * 0.9f, eyeY - h / 2f),
            size = Size(cell * 1.8f, h)
        )
    }
}

private fun DrawScope.drawMouth(state: JarvisState, cx: Float, cy: Float, cell: Float, t: Float) {
    val mouthY = cy + cell * 4f
    val openAmount = if (state == JarvisState.SPEAKING) 0.5f + 0.5f * sin(t * 18f) else 0f
    val h = cell * (0.25f + openAmount * 1.2f)
    drawRect(
        color = JarvisGreen,
        topLeft = Offset(cx - cell * 1.6f, mouthY - h / 2f),
        size = Size(cell * 3.2f, h)
    )
}

private fun pulse(state: JarvisState, t: Float): Float = when (state) {
    JarvisState.IDLE -> 0f
    JarvisState.LISTENING -> sin(t * 5f) * 0.5f + 0.5f
    JarvisState.THINKING -> sin(t * 9f) * 0.5f + 0.5f
    JarvisState.SPEAKING -> sin(t * 12f) * 0.5f + 0.5f
}
