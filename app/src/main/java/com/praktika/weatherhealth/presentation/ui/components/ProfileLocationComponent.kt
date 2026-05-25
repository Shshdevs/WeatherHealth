package com.praktika.weatherhealth.presentation.ui.components

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.presentation.ui.theme.green
import com.praktika.weatherhealth.presentation.ui.theme.greenLight
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText
import com.praktika.weatherhealth.presentation.ui.theme.purple
import com.praktika.weatherhealth.presentation.ui.theme.purpleLight
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.red
import com.praktika.weatherhealth.presentation.ui.theme.redLight
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.IconChip

@Composable
fun ProfileLocationComponent(user: User, modifier: Modifier = Modifier) {
    var locationPermissionsGranted by remember { mutableStateOf(false) }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->
            locationPermissionsGranted =
                permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                        permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
            )
        )
    }

    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Row(Modifier.padding(10.dp)) {
            Box(
                Modifier
                    .size(64.dp)
                    .background(purpleLight, CircleShape)
            ) {
                Icon(
                    painterResource(R.drawable.location),
                    "Location",
                    tint = purpleMain,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(42.dp)
                )
            }
            Spacer(Modifier.width(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(
                    stringResource(R.string.profile_location),
                    fontSize = 18.sp,
                    color = onCardTitleText,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    stringResource(R.string.profile_location_is_used_for_forecast),
                    fontSize = 12.sp,
                    color = secondaryTextColor
                )
                Text(
                    "${user.country}, ${user.city}",
                    fontSize = 12.sp,
                    color = secondaryTextColor
                )
                IconChip(
                    R.drawable.location,
                    text = stringResource(if (locationPermissionsGranted) R.string.profile_location_is_active else R.string.profile_location_is_not_active),
                    color = if (locationPermissionsGranted) green else red,
                    backgroundColor = if (locationPermissionsGranted) greenLight else redLight,
                    iconSize = 18.dp,
                    textSize = 10.sp,
                    modifier = Modifier.offset(x = (-5).dp)
                )
            }
        }
    }
}