package com.praktika.weatherhealth.presentation.ui.components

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

@Composable
fun CoffeeADayComponent(
    cups: Int,
    onCupsChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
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
                        painter = painterResource(R.drawable.coffee),
                        contentDescription = stringResource(R.string.coffee_today),
                        modifier = Modifier.size(28.dp),
                        colorFilter = ColorFilter.tint(purpleMain)
                    )
                }
                Spacer(Modifier.width(5.dp))
                Column {
                    Text(
                        stringResource(R.string.coffee_today),
                        color = titleTextColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        stringResource(R.string.how_much_coffee),
                        color = secondaryTextColor,
                        fontSize = 14.sp,
                    )
                }

            }

            Spacer(Modifier)
            IconStepSlider(
                cups.toFloat() / 10, { onCupsChange((it*10).toInt()) },
                step = 0.1f,
                items = 5,
                icon = R.drawable.coffee_filled,
                iconSize = 62.dp,
            )
            Spacer(Modifier)
            Text(
                "$cups " + stringResource(
                    when (cups) {
                        0 -> R.string.plural_cups
                        1 -> R.string.one_cup
                        in 2..4 -> R.string.two_four_cups
                        else -> R.string.plural_cups
                    }
                ),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = titleTextColor
            )
            Text(
                stringResource(
                    when (cups) {
                        0 -> R.string.no_coffee
                        in 1..2 -> R.string.coffee_okay
                        in 3..4 -> R.string.coffee_much
                        else -> R.string.coffee_too_much
                    }
                ),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = titleTextColor.copy(0.4f)
            )
        }
    }
}