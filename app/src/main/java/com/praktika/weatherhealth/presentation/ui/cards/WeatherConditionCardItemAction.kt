package com.praktika.weatherhealth.presentation.ui.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.purpleLight
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteTinted

@Composable
fun WeatherConditionAction(degree: String, onClick:() -> Unit) {
    Column(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(whiteCardColor)
            .border(
                width = 1.dp,
                color = whiteTinted.copy(alpha = 0.7f),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(18.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 14.dp)
    ) {

        Row(verticalAlignment = Alignment.Companion.CenterVertically) {
            Box(
                modifier = Modifier.Companion
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(purpleLight),
                contentAlignment = Alignment.Companion.Center
            ) {
                Icon(
                    painterResource(R.drawable.temperature),
                    contentDescription = null,
                    tint = purpleMain,
                    modifier = Modifier.Companion
                        .fillMaxSize()
                        .padding(20.dp)
                )
            }

            Spacer(Modifier.Companion.width(8.dp))

            Column {
                Text(
                    text = stringResource(R.string.weather_temperature),
                    color = titleTextColor,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Companion.Center,
                    maxLines = 1
                )

                Spacer(Modifier.Companion.height(4.dp))

                Text(
                    text = degree,
                    color = titleTextColor.copy(0.8f),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Companion.SemiBold,
                    textAlign = TextAlign.Companion.Center,
                    maxLines = 1
                )
            }

            Spacer(Modifier.Companion.weight(1f))
            Column(horizontalAlignment = Alignment.End){
                Text(
                    text = stringResource(R.string.view_all),
                    color = titleTextColor.copy(0.6f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Companion.SemiBold,
                    textAlign = TextAlign.Companion.End,
                )

                Text(
                    text = stringResource(R.string.weather_condition),
                    color = titleTextColor.copy(0.8f),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Companion.SemiBold,
                    textAlign = TextAlign.Companion.End,
                    modifier = Modifier.width(150.dp)
                )
            }
        }
    }
}