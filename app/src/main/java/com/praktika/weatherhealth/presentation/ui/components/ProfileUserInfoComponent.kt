package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.extensions.monthStringRes
import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.presentation.ui.theme.green
import com.praktika.weatherhealth.presentation.ui.theme.greenLight
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.IconChip

@Composable
fun ProfileUserInfoComponent(user: User, onEditProfile: () -> Unit, modifier: Modifier = Modifier) {
    ElevatedCard(modifier = modifier, colors = CardDefaults.elevatedCardColors(whiteCardColor)) {
        Row(
            Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.width(180.dp)) {
                Text(
                    user.name.ifBlank { stringResource(R.string.undefined) },
                    fontSize = 24.sp,
                    color = onCardTitleText,
                    fontWeight = FontWeight.SemiBold,

                )
                Text(user.email, fontSize = 16.sp, color = secondaryTextColor)

                IconChip(
                    if (user.profileFilled) R.drawable.save else R.drawable.cancel,
                    text = stringResource(if (user.profileFilled) R.string.profile_filled else R.string.profile_not_filled),
                    modifier = Modifier.offset(x = (-10).dp),
                    color = green,
                    backgroundColor = greenLight
                )
                Text(
                    stringResource(R.string.profile_in_app_since) + ' '
                            + user.createdAt?.day + ' ' + user.createdAt?.monthStringRes()
                        ?.let { stringResource(it) } + ' '
                            + user.createdAt?.year,
                    fontSize = 14.sp,
                    color = secondaryTextColor
                )
            }
            Spacer(Modifier.weight(1f))
            Text(
                stringResource(R.string.profile_edit_profile),
                fontSize = 12.sp,
                color = secondaryTextColor,
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = onEditProfile)
            )
        }
    }

}