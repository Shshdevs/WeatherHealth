package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor

@Composable
fun InRowItem(
    icon: Int,
    text: String,
    size: Dp = 24.dp,
    modifier: Modifier,
    tint: Color? = titleTextColor,
) {
    Row(modifier, verticalAlignment = Alignment.Companion.CenterVertically) {
        Image(
            painterResource(icon),
            null,
            colorFilter = tint?.let { ColorFilter.tint(it) },
            modifier = Modifier.Companion.size(size)
        )
        Spacer(Modifier.Companion.width(5.dp))
        Text(
            text,
            color = titleTextColor,
            fontSize = 14.sp,
            fontWeight = FontWeight.Companion.SemiBold
        )
    }
}