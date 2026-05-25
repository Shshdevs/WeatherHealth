package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.presentation.ui.theme.green
import com.praktika.weatherhealth.presentation.ui.theme.greenLight

@Composable
fun IconChip(
    icon: Int,
    text: String,
    modifier: Modifier = Modifier,
    color: Color = green,
    backgroundColor: Color = greenLight,
    iconSize: Dp = 24.dp,
    textSize: TextUnit = 14.sp,
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(backgroundColor)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painterResource(icon),
            "MedicationsTaken",
            tint = color,
            modifier = Modifier.size(iconSize)
        )
        Spacer(Modifier.width(5.dp))
        Text(
            text = text,
            color = color,
            fontSize = textSize,
            fontWeight = FontWeight.Medium
        )
    }
}