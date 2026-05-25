package com.praktika.weatherhealth.presentation.ui.custom

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.round

@Composable
fun DottedProgressSlider(
    value: Int,
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    marks: Int = 10,
    dotRadius: Dp = 5.dp,
    thumbRadius: Dp = 14.dp,
    trackHeight: Dp = 4.dp,
    activeColor: Color = Color(0xFF6E3482),
    inactiveColor: Color = Color(0xFFC0AECD),
    thumbColor: Color = Color(0xFF6E3482),
    textColor: Color = Color(0xFF49225B),
) {
    val density = LocalDensity.current
    val dotRadiusPx = with(density) { dotRadius.toPx() }
    val thumbRadiusPx = with(density) { thumbRadius.toPx() }
    val trackHeightPx = with(density) { trackHeight.toPx() }

    val currentMark = value.coerceIn(1, marks)
    val intervals = marks - 1

    fun offsetToMark(offsetX: Float, width: Float): Int {
        val startX = thumbRadiusPx
        val endX = width - thumbRadiusPx
        val usableWidth = endX - startX

        val raw = ((offsetX - startX) / usableWidth).coerceIn(0f, 1f)
        return (round(raw * intervals).toInt() + 1).coerceIn(1, marks)
    }

    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .pointerInput(marks) {
                    detectTapGestures { offset ->
                        onValueChange(offsetToMark(offset.x, size.width.toFloat()))
                    }
                }
                .pointerInput(marks) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            onValueChange(offsetToMark(offset.x, size.width.toFloat()))
                        },
                        onDrag = { change, _ ->
                            onValueChange(offsetToMark(change.position.x, size.width.toFloat()))
                        }
                    )
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val centerY = size.height / 2f
                val startX = thumbRadiusPx
                val endX = size.width - thumbRadiusPx
                val usableWidth = endX - startX

                val progress = (currentMark - 1) / intervals.toFloat()
                val currentX = startX + usableWidth * progress

                drawRoundRect(
                    color = inactiveColor,
                    topLeft = Offset(startX, centerY - trackHeightPx / 2f),
                    size = Size(usableWidth, trackHeightPx),
                    cornerRadius = CornerRadius(trackHeightPx / 2f)
                )

                drawRoundRect(
                    color = activeColor,
                    topLeft = Offset(startX, centerY - trackHeightPx / 2f),
                    size = Size(currentX - startX, trackHeightPx),
                    cornerRadius = CornerRadius(trackHeightPx / 2f)
                )

                for (i in 0 until marks) {
                    val markProgress = i / intervals.toFloat()
                    val x = startX + usableWidth * markProgress

                    drawCircle(
                        color = if (i + 1 <= currentMark) activeColor else inactiveColor,
                        radius = dotRadiusPx,
                        center = Offset(x, centerY)
                    )
                }

                drawCircle(
                    color = Color.White,
                    radius = thumbRadiusPx + 4.dp.toPx(),
                    center = Offset(currentX, centerY)
                )

                drawCircle(
                    color = thumbColor,
                    radius = thumbRadiusPx,
                    center = Offset(currentX, centerY)
                )

                drawCircle(
                    color = Color.White,
                    radius = thumbRadiusPx * 0.45f,
                    center = Offset(currentX, centerY)
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = thumbRadius),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            for (i in 1..marks) {
                Text(
                    text = i.toString(),
                    color = if (i == currentMark) activeColor else textColor,
                    fontSize = 14.sp,
                    fontWeight = if (i == currentMark) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}