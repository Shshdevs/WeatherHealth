package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun DateTimePill(date: String, hour: String, modifier: Modifier = Modifier) {
    ElevatedCard(
        modifier,
        shape = CircleShape,
        colors = CardDefaults.cardColors(
            whiteCardColor,
            titleTextColor
        )
    ) {
        Row(
            Modifier.padding(vertical = 10.dp, horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(R.drawable.calendar), "Date")
                Spacer(Modifier.width(5.dp))
                Text(date, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            }
            Spacer(Modifier.width(20.dp))

            Spacer(
                Modifier
                    .width(1.dp)
                    .background(titleTextColor.copy(0.6f), CircleShape)
                    .height(25.dp)
            )
            Spacer(Modifier.width(20.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(R.drawable.clock), "Date")
                Spacer(Modifier.width(5.dp))
                Text(hour, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}