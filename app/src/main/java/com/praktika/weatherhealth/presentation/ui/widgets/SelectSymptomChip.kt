package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.gray
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText
import com.praktika.weatherhealth.presentation.ui.theme.purpleLight
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun SelectSymptomChip(
    icon: Int,
    title: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(CircleShape)
            .border(1.dp, if (selected) purpleMain else gray, CircleShape)
            .background(if (selected) purpleLight else whiteCardColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Icon(
            painter = painterResource(icon),
            contentDescription = title,
            modifier = Modifier.size(24.dp),
            tint = purpleMain
        )

        Text(
            text = title,
            color = onCardTitleText,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            lineHeight = 17.sp
        )
        Icon(
            painterResource(R.drawable.save), "Select",
            tint = if (selected) purpleMain else Transparent,
            modifier = Modifier.size(24.dp)
            )
    }
}