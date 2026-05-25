package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Placeable
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ChipRow(
    items: List<String>,
    modifier: Modifier = Modifier,
    horizontalGap: Dp = 8.dp,
) {
    SubcomposeLayout(modifier = modifier) { constraints ->

        val spacingPx = horizontalGap.roundToPx()
        val maxWidth = constraints.maxWidth

        val placeables = items.map { text ->
            subcompose(text) {
                Chip(text = text)
            }.first().measure(constraints.copy(minWidth = 0, minHeight = 0))
        }

        val hiddenPlaceable = subcompose("hidden") {
            Chip(text = "+99")
        }.first().measure(constraints.copy(minWidth = 0, minHeight = 0))

        val visible = mutableListOf<Placeable>()
        var usedWidth = 0
        var hiddenCount = 0

        for ((index, placeable) in placeables.withIndex()) {

            val nextWidth =
                if (visible.isEmpty()) placeable.width
                else usedWidth + spacingPx + placeable.width

            val remaining = placeables.size - (index + 1)

            val needHiddenChip = remaining > 0
            val reserveWidth =
                if (needHiddenChip) spacingPx + hiddenPlaceable.width else 0

            if (nextWidth + reserveWidth <= maxWidth) {
                visible += placeable
                usedWidth = nextWidth
            } else {
                hiddenCount = placeables.size - index
                break
            }
        }

        val finalHidden = if (hiddenCount > 0) {
            subcompose("final_hidden") {
                Chip(text = "+$hiddenCount")
            }.first().measure(constraints.copy(minWidth = 0, minHeight = 0))
        } else null

        layout(maxWidth, visible.maxOfOrNull { it.height } ?: 0) {
            var x = 0

            visible.forEachIndexed { index, p ->
                p.placeRelative(x, 0)
                x += p.width
                if (index != visible.lastIndex || finalHidden != null) {
                    x += spacingPx
                }
            }

            finalHidden?.placeRelative(x, 0)
        }
    }
}


