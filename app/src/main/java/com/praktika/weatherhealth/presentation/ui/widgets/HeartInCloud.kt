package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain

@Preview
@Composable
fun HeartInCloud(modifier: Modifier = Modifier, size: Dp = 42.dp, color: Color = purpleMain) {
    Box(modifier.size(size), contentAlignment = Alignment.Center) {
        Icon(
            painterResource(R.drawable.cloud_heart),
            "Cloud",
            tint = color
        )
        Icon(
            painterResource(R.drawable.heart),
            "Heart",
            tint = color,
            modifier = Modifier.scale(1.7f)
        )
    }
}