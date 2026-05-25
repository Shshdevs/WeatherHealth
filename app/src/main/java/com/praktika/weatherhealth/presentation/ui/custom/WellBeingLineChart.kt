package com.praktika.weatherhealth.presentation.ui.custom

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.praktika.weatherhealth.presentation.model.WellbeingChartPoint
import com.praktika.weatherhealth.presentation.ui.theme.green
import com.praktika.weatherhealth.presentation.ui.theme.purpleLight
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteTinted

@Composable
fun WellBeingLineChart(
    points: List<WellbeingChartPoint>,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        if (points.isEmpty()) return@Canvas

        val sortedPoints = points.sortedBy { it.day }

        val minScore = 1f
        val maxScore = 10f

        val chartLeft = 8.dp.toPx()
        val chartRight = size.width - 8.dp.toPx()
        val chartTop = 8.dp.toPx()
        val chartBottom = size.height - 8.dp.toPx()

        val chartWidth = chartRight - chartLeft
        val chartHeight = chartBottom - chartTop

        fun xForIndex(index: Int): Float {
            if (sortedPoints.size == 1) {
                return chartLeft + chartWidth / 2f
            }

            val normalized = index.toFloat() / (sortedPoints.lastIndex).toFloat()
            return chartLeft + normalized * chartWidth
        }

        fun yForScore(score: Float): Float {
            val normalized = ((score - minScore) / (maxScore - minScore))
                .coerceIn(0f, 1f)

            return chartBottom - normalized * chartHeight
        }

        val offsets = sortedPoints.mapIndexed { index, point ->
            Offset(
                x = xForIndex(index),
                y = yForScore(point.score),
            )
        }

        offsets.forEach { offset ->
            drawLine(
                color = whiteTinted,
                start = Offset(offset.x, chartTop),
                end = Offset(offset.x, chartBottom),
                strokeWidth = 1.dp.toPx(),
                pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(
                    intervals = floatArrayOf(8f, 8f),
                    phase = 0f,
                ),
            )
        }

        drawLine(
            color = whiteTinted,
            start = Offset(chartLeft, chartBottom),
            end = Offset(chartRight, chartBottom),
            strokeWidth = 1.dp.toPx(),
        )

        if (offsets.size >= 2) {
            val fillPath = Path().apply {
                moveTo(offsets.first().x, chartBottom)
                lineTo(offsets.first().x, offsets.first().y)

                offsets.forEachIndexed { index, point ->
                    if (index == 0) {
                        moveTo(point.x, point.y)
                    } else {
                        val previous = offsets[index - 1]
                        val controlX = (previous.x + point.x) / 2f

                        cubicTo(
                            x1 = controlX,
                            y1 = previous.y,
                            x2 = controlX,
                            y2 = point.y,
                            x3 = point.x,
                            y3 = point.y,
                        )
                    }
                }

                lineTo(offsets.last().x, chartBottom)
                close()
            }

            drawPath(
                path = fillPath,
                color = purpleLight.copy(alpha = 0.45f),
            )

            val linePath = Path().apply {
                offsets.forEachIndexed { index, point ->
                    if (index == 0) {
                        moveTo(point.x, point.y)
                    } else {
                        val previous = offsets[index - 1]
                        val controlX = (previous.x + point.x) / 2f

                        cubicTo(
                            x1 = controlX,
                            y1 = previous.y,
                            x2 = controlX,
                            y2 = point.y,
                            x3 = point.x,
                            y3 = point.y,
                        )
                    }
                }
            }

            drawPath(
                path = linePath,
                color = purpleMain,
                style = Stroke(
                    width = 2.2.dp.toPx(),
                    cap = StrokeCap.Round,
                ),
            )
        }

        val bestPoint = sortedPoints.maxByOrNull { it.score }
        val lowPoint = sortedPoints.minByOrNull { it.score }

        sortedPoints.forEachIndexed { index, point ->
            val offset = Offset(
                x = xForIndex(index),
                y = yForScore(point.score),
            )

            val isBest = point == bestPoint
            val isLow = point == lowPoint

            val pointColor = when {
                isBest -> purpleMain
                isLow -> green
                else -> purpleMain
            }

            val outerRadius = when {
                isBest || isLow -> 8.dp.toPx()
                else -> 4.5.dp.toPx()
            }

            val innerRadius = when {
                isBest || isLow -> 5.dp.toPx()
                else -> 3.dp.toPx()
            }

            drawCircle(
                color = whiteCardColor,
                radius = outerRadius,
                center = offset,
            )

            drawCircle(
                color = pointColor,
                radius = innerRadius,
                center = offset,
            )
        }
    }
}