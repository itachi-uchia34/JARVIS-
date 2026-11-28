package com.jarvis.app.ui.face

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.jarvis.app.ui.theme.JarvisGreen
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

/** Time in seconds, updated about 30 times per second. */
@Composable
fun rememberAnimationTime(): Float {
    val time by produceState(initialValue = 0f) {
        val start = System.nanoTime()
        while (true) {
            value = (System.nanoTime() - start) / 1_000_000_000f
            delay(33)
        }
    }
    return time
}

/** Faint horizontal scanlines drawn over the content. */
fun DrawScope.drawScanlines(spacingPx: Float = 4f, alpha: Float = 0.08f) {
    var y = 0f
    while (y < size.height) {
        drawLine(
            color = Color.Black.copy(alpha = alpha),
            start = Offset(0f, y),
            end = Offset(size.width, y),
            strokeWidth = 1f
        )
        y += spacingPx
    }
}

/** A moving scan bar that sweeps down the screen. */
fun DrawScope.drawScanBar(time: Float) {
    val period = 3.2f
    val phase = (time % period) / period
    val y = size.height * phase
    drawRect(
        color = JarvisGreen.copy(alpha = 0.12f),
        topLeft = Offset(0f, y),
        size = Size(size.width, 24f)
    )
}

/** Matrix-style falling particles. Positions are derived from time, not stored state. */
class MatrixParticles(count: Int = 60, seed: Int = 42) {
    private val rnd = Random(seed)
    private val xs = FloatArray(count) { rnd.nextFloat() }
    private val speeds = FloatArray(count) { 0.05f + rnd.nextFloat() * 0.15f }
    private val offsets = FloatArray(count) { rnd.nextFloat() }

    fun draw(scope: DrawScope, time: Float) {
        with(scope) {
            for (i in xs.indices) {
                val progress = ((offsets[i] + time * speeds[i]) % 1f)
                val x = xs[i] * size.width
                val y = progress * size.height
                val flicker = 0.4f + 0.6f * ((sin(time * 6f + i) + 1f) / 2f)
                drawCircle(
                    color = JarvisGreen.copy(alpha = 0.25f * flicker),
                    radius = 2f,
                    center = Offset(x, y)
                )
            }
        }
    }
}
