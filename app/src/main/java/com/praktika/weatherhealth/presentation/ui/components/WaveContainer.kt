package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import com.praktika.weatherhealth.presentation.ui.theme.purple
import com.praktika.weatherhealth.presentation.ui.theme.purpleLight


@Composable
fun WaveContainer(
    modifier: Modifier = Modifier,
    backColor: Color = purple.copy(0.8f),
    foregroundColor: Color = purpleLight.copy(0.8f),
    content: @Composable BoxScope.() -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
    ) {

        Canvas(
            modifier = Modifier.matchParentSize()
        ) {
            val waveBack = Path().apply {
                moveTo(0f, size.height * 0.55f)

                cubicTo(
                    size.width * 0.20f, size.height * 0.35f,
                    size.width * 0.38f, size.height * 0.70f,
                    size.width * 0.55f, size.height * 0.52f
                )

                cubicTo(
                    size.width * 0.72f, size.height * 0.35f,
                    size.width * 0.88f, size.height * 0.60f,
                    size.width, size.height * 0.42f
                )

                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                close()
            }

            drawPath(
                path = waveBack,
                color = backColor
            )

            val waveFront = Path().apply {
                moveTo(0f, size.height * 0.70f)

                cubicTo(
                    size.width * 0.22f, size.height * 0.52f,
                    size.width * 0.42f, size.height * 0.92f,
                    size.width * 0.62f, size.height * 0.68f
                )

                cubicTo(
                    size.width * 0.82f, size.height * 0.48f,
                    size.width * 0.92f, size.height * 0.82f,
                    size.width, size.height * 0.60f
                )

                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                close()
            }

            drawPath(
                path = waveFront,
                color = foregroundColor
            )
        }

        content()
    }
}