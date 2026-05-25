package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.gray
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground

@Composable
fun OrContinueWith() {
    Box(contentAlignment = Alignment.Center) {
        Box(Modifier
            .fillMaxWidth()
            .background(gray.copy(0.6f), CircleShape)
            .height(1.dp)
        )
        Text(
            stringResource(R.string.or_continue_with),
            color = gray,
            fontSize = 12.sp,
            modifier = Modifier
                .background(
                    whiteBackground
                )
                .padding(10.dp)
        )
    }
}