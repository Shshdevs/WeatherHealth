package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import io.github.alexzhirkevich.compottie.Compottie
import io.github.alexzhirkevich.compottie.LottieCompositionSpec
import io.github.alexzhirkevich.compottie.rememberLottieComposition
import io.github.alexzhirkevich.compottie.rememberLottiePainter

@Composable
fun LoadingComponent(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val composition by rememberLottieComposition {
        LottieCompositionSpec.JsonString(
            context.resources
                .openRawResource(R.raw.weather_wind)
                .bufferedReader()
                .use { it.readText() }
        )
    }
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = rememberLottiePainter(
                composition = composition,
                iterations = Compottie.IterateForever
            ),
            contentDescription = "Logo animation",
            modifier = Modifier.size(300.dp),
            contentScale = ContentScale.Crop
        )

        Text(
            stringResource(R.string.loading),
            fontSize = 18.sp,
            color = titleTextColor.copy(0.8f),
            fontWeight = FontWeight.SemiBold
        )
    }
}
