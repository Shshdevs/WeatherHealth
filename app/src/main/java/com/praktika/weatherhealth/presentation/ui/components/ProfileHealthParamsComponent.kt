package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.presentation.ui.theme.onCardSecondaryText
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText
import com.praktika.weatherhealth.presentation.ui.theme.purple
import com.praktika.weatherhealth.presentation.ui.theme.purpleLight
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteTinted
import com.praktika.weatherhealth.presentation.ui.widgets.Chip

@Composable
fun ProfileHealthParamsComponent(user: User, modifier: Modifier = Modifier) {
    ElevatedCard(modifier = modifier, colors = CardDefaults.elevatedCardColors(whiteCardColor)) {
        Row(Modifier.padding(10.dp)) {
            Box(
                Modifier
                    .size(64.dp)
                    .background(purpleLight, CircleShape)
            ) {
                Icon(
                    painterResource(R.drawable.heart_pulse),
                    "Health",
                    tint = purpleMain,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(42.dp)
                )
            }
            Spacer(Modifier.width(10.dp))

            Column {
                Text(
                    stringResource(R.string.profile_health_params),
                    fontSize = 18.sp,
                    color = onCardTitleText,
                    fontWeight = FontWeight.SemiBold
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        stringResource(R.string.profile_meteosensitivity),
                        fontSize = 12.sp,
                        color = onCardTitleText.copy(0.8f),
                        fontWeight = FontWeight.Normal
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        user.meteosensitivityScore.toString(),
                        fontSize = 20.sp,
                        color = onCardSecondaryText,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "/10",
                        fontSize = 12.sp,
                        color = onCardSecondaryText,
                        fontWeight = FontWeight.Normal
                    )
                    Spacer(Modifier.width(5.dp))
                    Chip(
                        when (user.meteosensitivityScore) {
                            in 1..3 -> stringResource(R.string.profile_meteosensitivity_low)
                            in 4..7 -> stringResource(R.string.profile_meteosensitivity_medium)
                            else -> stringResource(R.string.profile_meteosensitivity_high)
                        }, fontSize = 10.sp
                    )
                }
                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = modifier.height(10.dp).offset(x = (-10).dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    repeat(10) { index ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(3.dp))
                                .background(if (index <= user.meteosensitivityScore - 1) purpleMain else whiteTinted)
                        )
                    }
                }
                Spacer(Modifier.weight(1f))
                Text(
                    stringResource(R.string.profile_is_used_for_personalization),
                    fontSize = 14.sp,
                    color = secondaryTextColor,
                )
            }
        }
    }
}