package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.presentation.ui.theme.nightColorTint
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun RoundTabRow(
    tabsText: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(CircleShape)
            .background(whiteCardColor)
            .border(
                width = 1.dp,
                color = purpleMain,
                shape = CircleShape
            )
    ) {
        tabsText.forEachIndexed { index, tabText ->
            val background by animateColorAsState(
                targetValue = if (index == selectedIndex) nightColorTint else Transparent,
                label = "segmentBackground"
            )

            val textColor by animateColorAsState(
                targetValue = if (index == selectedIndex) whiteCardColor else titleTextColor,
                label = "segmentText"
            )

            Box(
                modifier = modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(background)
                    .clickable(onClick = { onSelect(index) })
                    .padding(10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tabText,
                    color = textColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}