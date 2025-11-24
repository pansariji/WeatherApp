package com.weatherapp.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import com.weatherapp.util.WeatherAnimation

@Composable
fun WeatherAnimationBackground(
    animationType: WeatherAnimation,
    modifier: Modifier = Modifier
) {
    when (animationType) {
        WeatherAnimation.RAIN -> RainAnimation(modifier)
        WeatherAnimation.SNOW -> SnowAnimation(modifier)
        WeatherAnimation.SUN -> SunAnimation(modifier)
        WeatherAnimation.CLOUDS -> CloudsAnimation(modifier)
        WeatherAnimation.CLEAR -> {}
    }
}

@Composable
fun RainAnimation(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "rain")
    val rainOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rain_offset"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val dropCount = 50
        val dropSpacing = size.width / dropCount

        for (i in 0 until dropCount) {
            val x = i * dropSpacing
            val y = (rainOffset * size.height + i * 20) % (size.height + 100)
            
            drawLine(
                color = Color(0xAA87CEEB),
                start = Offset(x, y),
                end = Offset(x, y + 20),
                strokeWidth = 2f
            )
        }
    }
}

@Composable
fun SnowAnimation(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "snow")
    val snowOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "snow_offset"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val flakeCount = 30
        val flakeSpacing = size.width / flakeCount

        for (i in 0 until flakeCount) {
            val x = (i * flakeSpacing + snowOffset * 50) % size.width
            val y = (snowOffset * size.height + i * 30) % (size.height + 100)
            
            drawCircle(
                color = Color.White.copy(alpha = 0.8f),
                radius = 3f,
                center = Offset(x, y)
            )
        }
    }
}

@Composable
fun SunAnimation(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "sun")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sun_rotation"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val centerX = size.width / 2
        val centerY = size.height / 4
        val radius = 60f

        rotate(rotation, Offset(centerX, centerY)) {
            // Sun rays
            for (i in 0 until 8) {
                val angle = (i * 45) * (Math.PI / 180).toFloat()
                val startX = centerX + radius * kotlin.math.cos(angle)
                val startY = centerY + radius * kotlin.math.sin(angle)
                val endX = centerX + (radius + 20) * kotlin.math.cos(angle)
                val endY = centerY + (radius + 20) * kotlin.math.sin(angle)

                drawLine(
                    color = Color(0xFFFFD700),
                    start = Offset(startX, startY),
                    end = Offset(endX, endY),
                    strokeWidth = 4f
                )
            }
        }

        // Sun center
        drawCircle(
            color = Color(0xFFFFD700),
            radius = radius,
            center = Offset(centerX, centerY)
        )
    }
}

@Composable
fun CloudsAnimation(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "clouds")
    val cloudOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(10000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "cloud_offset"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        drawCloud(Offset(size.width * 0.2f + cloudOffset * 100, size.height * 0.2f))
        drawCloud(Offset(size.width * 0.6f + cloudOffset * 80, size.height * 0.3f))
        drawCloud(Offset(size.width * 0.4f + cloudOffset * 120, size.height * 0.15f))
    }
}

private fun DrawScope.drawCloud(center: Offset) {
    val cloudColor = Color.White.copy(alpha = 0.7f)
    val radius = 40f
    
    // Main cloud body
    drawCircle(cloudColor, radius, center)
    drawCircle(cloudColor, radius * 0.8f, Offset(center.x - radius * 0.6f, center.y))
    drawCircle(cloudColor, radius * 0.9f, Offset(center.x + radius * 0.6f, center.y))
    drawCircle(cloudColor, radius * 0.7f, Offset(center.x - radius * 0.3f, center.y - radius * 0.3f))
    drawCircle(cloudColor, radius * 0.8f, Offset(center.x + radius * 0.3f, center.y - radius * 0.3f))
}

