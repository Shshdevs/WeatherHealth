package com.praktika.weatherhealth.presentation.ui.components

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.model.Weather
import com.praktika.weatherhealth.presentation.ui.cards.WeatherConditionAction
import com.praktika.weatherhealth.presentation.ui.cards.WeatherConditionCardItem

@SuppressLint("DefaultLocale")
@Composable
fun WeatherConditionGrid(weather: Weather, expanded: Boolean, onExpand: () -> Unit) {
    Column(Modifier.animateContentSize()) {
        WeatherConditionAction(String.format("%.1f °C", weather.temperature), onExpand)
        if (expanded) {
            Spacer(Modifier.height(10.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    WeatherConditionCardItem(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.pressure,
                        title = R.string.weather_pressure,
                        subtitle = String.format("%.1f hPa", weather.pressure)
                    )

                    WeatherConditionCardItem(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.raindrops,
                        title = R.string.weather_humidity,
                        subtitle = String.format("%.1f", weather.humidity) + '%'
                    )

                    WeatherConditionCardItem(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.wind,
                        title = R.string.weather_wind_speed,
                        subtitle = String.format("%.1f m/s", weather.windSpeed)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    WeatherConditionCardItem(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.rain,
                        title = R.string.weather_precipitation,
                        subtitle = String.format("%.1f mm", weather.precipitation)
                    )
                    Log.d("precipitation", weather.precipitation.toString())
                    WeatherConditionCardItem(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.thunder,
                        title = R.string.weather_thunderstorm_probability,
                        subtitle = String.format("%.1f", weather.thunderstormProbability) + '%'
                    )

                    WeatherConditionCardItem(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.cloud,
                        title = R.string.weather_cloud_cover,
                        subtitle = String.format("Kp %.1f", weather.cloudCover)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    WeatherConditionCardItem(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.sun,
                        title = R.string.weather_sunshine_duration,
                        subtitle = String.format("%.1f h", weather.sunshineDuration)
                    )

                    WeatherConditionCardItem(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.magnet,
                        title = R.string.weather_kp_index,
                        subtitle = String.format("%.1f", weather.kpIndex)
                    )

                    WeatherConditionCardItem(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.daisy,
                        title = R.string.weather_pollen_index,
                        subtitle = String.format("%.1f", weather.pollenIndex)
                    )
                }
            }
        }
    }
}