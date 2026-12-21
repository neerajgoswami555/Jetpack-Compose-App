package com.soft.jetpackcompose.jetpack_compose.canvas.canvasanimation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private class Particle(var x: Float, var y: Float, var vx: Float, var vy: Float, var life: Float, val color: Color, val radius: Float)

// A tiny particle system. Instead of animate*AsState, we run our OWN frame loop:
// withFrameNanos suspends until the next screen frame and gives the time, so we can do physics with delta time.
// Tap anywhere to spawn a burst. Each particle moves, falls (gravity), fades, and is removed when its life ends.
@Preview(showBackground = true)
@Composable
fun ParticlesExample() {
    val particles = remember { mutableListOf<Particle>() }
    var frame by remember { mutableLongStateOf(0L) }          // changing this makes the Canvas redraw

    LaunchedEffect(Unit) {
        var last = 0L
        while (true) {
            withFrameNanos { now ->
                val dt = if (last == 0L) 0f else (now - last) / 1_000_000_000f
                last = now
                particles.forEach {
                    it.x += it.vx * dt
                    it.y += it.vy * dt
                    it.vy += 700f * dt                         // gravity, in pixels per second squared
                    it.life -= dt
                }
                particles.removeAll { it.life <= 0f }
                frame = now
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101820))
            .pointerInput(Unit) {
                detectTapGestures { pos ->
                    val hue = Random.nextFloat() * 360f
                    repeat(60) {
                        val angle = Random.nextFloat() * 2f * Math.PI.toFloat()
                        val speed = 150f + Random.nextFloat() * 650f
                        particles.add(
                            Particle(
                                pos.x, pos.y, cos(angle) * speed, sin(angle) * speed - 200f,
                                life = 0.8f + Random.nextFloat() * 1.0f,
                                color = Color.hsv((hue + Random.nextFloat() * 40f) % 360f, 0.8f, 1f),
                                radius = 3f + Random.nextFloat() * 6f
                            )
                        )
                    }
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            if (frame < 0) return@Canvas                         // reading `frame` subscribes this draw to it
            particles.forEach { p ->
                drawCircle(p.color.copy(alpha = p.life.coerceIn(0f, 1f)), p.radius, Offset(p.x, p.y))
            }
        }
        Text("Tap anywhere", color = Color.White.copy(alpha = 0.6f), modifier = Modifier.align(Alignment.TopCenter))
    }
}
