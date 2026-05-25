package com.praktika.weatherhealth.presentation.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.IconStepSlider

@SuppressLint("DefaultLocale")
@Composable
fun WaterADayComponent(
    water: Float,
    onWaterChange: (Float) -> Unit,
    modifier: Modifier,
) {
    ElevatedCard(
        modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Column(
            Modifier.padding(vertical = 20.dp, horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(purpleMain.copy(0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.raindrops),
                        contentDescription = stringResource(R.string.water_today),
                        modifier = Modifier.size(28.dp),
                        colorFilter = ColorFilter.tint(purpleMain)
                    )
                }
                Spacer(Modifier.width(5.dp))
                Column {
                    Text(
                        stringResource(R.string.water_today),
                        color = titleTextColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        stringResource(R.string.how_much_water),
                        color = secondaryTextColor,
                        fontSize = 14.sp,
                    )
                }

            }

            Spacer(Modifier)
            IconStepSlider(
                water, onWaterChange,
                R.drawable.water_glass,
                iconSize = 46.dp,
            )
            Spacer(Modifier)
            Text(
                String.format("%.1f", water) + ' ' + stringResource(
                    when (water.toString().last().digitToInt()) {
                        1 -> R.string.one_liter
                        in 2..4 -> R.string.two_four_liter
                        else -> R.string.plural_liters
                    }
                ),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = secondaryTextColor
            )
            Text(
                stringResource(R.string.recommended_litres),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = secondaryTextColor.copy(0.7f)
            )
        }
    }
}