package com.praktika.weatherhealth.presentation.ui.custom

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.gray
import com.praktika.weatherhealth.presentation.ui.theme.nightColorTint
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun YesNoToggle(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(22.dp),
    textSize: TextUnit = 16.sp,
    height: Dp = 48.dp
) {
    Row(
        modifier = modifier
            .height(height)
            .clip(shape)
            .background(whiteCardColor)
            .border(
                width = 1.dp,
                color = gray,
                shape = shape
            )
    ) {
        ToggleSegment(
            text = stringResource(R.string.yes),
            selected = checked,
            shape = shape,
            onClick = { onCheckedChange(true) },
            modifier = Modifier.weight(1f),
            textSize = textSize
        )

        ToggleSegment(
            text = stringResource(R.string.no),
            selected = !checked,
            shape = shape,
            onClick = { onCheckedChange(false) },
            modifier = Modifier.weight(1f),
            textSize = textSize
        )
    }
}

@Composable
private fun ToggleSegment(
    text: String,
    selected: Boolean,
    shape: Shape,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    textSize: TextUnit = 16.sp,
) {
    val background by animateColorAsState(
        targetValue = if (selected) nightColorTint else Color.Transparent,
        label = "segmentBackground"
    )

    val textColor by animateColorAsState(
        targetValue = if (selected) whiteCardColor else titleTextColor,
        label = "segmentText"
    )

    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(shape)
            .background(background)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = textSize,
            fontWeight = FontWeight.Medium
        )
    }
}