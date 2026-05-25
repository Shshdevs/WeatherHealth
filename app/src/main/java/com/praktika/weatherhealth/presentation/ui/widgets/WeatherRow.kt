package com.praktika.weatherhealth.presentation.ui.widgets

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.model.Weather
import kotlin.math.roundToInt

@SuppressLint("DefaultLocale")
@Composable
fun WeatherRow(weather: Weather, modifier: Modifier = Modifier) {
    Row(
        modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        InRowItem(
            R.drawable.temperature,
            String.format("%.1f °C", weather.temperature),
            modifier = Modifier
        )
        InRowItem(
            R.drawable.pressure,
            "${weather.pressure.roundToInt()} hPa",
            modifier = Modifier
        )
        InRowItem(
            R.drawable.rain,
            String.format("%.2f mm", weather.precipitation),
            modifier = Modifier
        )
        InRowItem(
            R.drawable.magnet,
            "Kp ${String.format("%.2f", weather.kpIndex)}",
            size = 20.dp,
            modifier = Modifier
        )
    }

}

