package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun IconStepSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    icon: Int,
    modifier: Modifier = Modifier,
    step: Float = 0.2f,
    items: Int = 10,
    iconSize: Dp = 42.dp,
    activeAlpha: Float = 1f,
    inactiveAlpha: Float = 0.3f,
) {
    val selectedItems = (value / step)
        .roundToInt()
        .coerceIn(0, items)

    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        maxItemsInEachRow = items
    ) {
        repeat(items) { index ->
            val isSelected = index < selectedItems
            val newValue = if (index + 1 == selectedItems) {
                0f
            } else {
                (index + 1) * step
            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable {
                        onValueChange(newValue)
                    },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(icon),
                    contentDescription = null,
                    modifier = Modifier.size(iconSize),
                    alpha = if (isSelected) activeAlpha else inactiveAlpha
                )
            }
        }
    }
}