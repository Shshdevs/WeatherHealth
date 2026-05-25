package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.MlModelStatus
import com.praktika.weatherhealth.domain.extensions.monthStringRes
import com.praktika.weatherhealth.domain.model.UserMlModel
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText
import com.praktika.weatherhealth.presentation.ui.theme.orange
import com.praktika.weatherhealth.presentation.ui.theme.orangeLight
import com.praktika.weatherhealth.presentation.ui.theme.purple
import com.praktika.weatherhealth.presentation.ui.theme.purpleLight
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.IconChip
import com.praktika.weatherhealth.presentation.ui.widgets.InfoChip

@Composable
fun ProfileUserModelComponent(mlModel: UserMlModel, modifier: Modifier = Modifier) {
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Row(Modifier.padding(10.dp)) {
            Box(
                Modifier
                    .size(64.dp)
                    .background(purpleLight, CircleShape)
            ) {
                Icon(
                    painterResource(R.drawable.brain),
                    "ML",
                    tint = purpleMain,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(42.dp)
                )
            }
            Spacer(Modifier.width(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    stringResource(R.string.profile_user_model),
                    fontSize = 18.sp,
                    color = onCardTitleText,
                    fontWeight = FontWeight.SemiBold
                )
                IconChip(
                    R.drawable.hourglass,
                    text = stringResource(
                        if (mlModel.status == MlModelStatus.NOT_TRAINED) R.string.profile_model_is_not_trained
                        else R.string.profile_model_is_trained
                    ),
                    color = orange,
                    backgroundColor = orangeLight,
                    iconSize = 24.dp,
                    textSize = 12.sp
                )
                Text(
                    stringResource(
                        if (mlModel.status == MlModelStatus.NOT_TRAINED) R.string.profile_model_is_not_trained_desc
                        else R.string.profile_model_is_trained_desc
                    ),
                    fontSize = 12.sp,
                    color = secondaryTextColor
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    InfoChip(
                        icon = R.drawable.diary,
                        title = stringResource(R.string.profile_model_entries),
                        value = mlModel.entriesCount.toString(),
                        modifier = Modifier.weight(1f),
                        containerColor = purpleLight,
                        color = titleTextColor
                    )
                    InfoChip(
                        icon = R.drawable.clock,
                        title = stringResource(R.string.profile_model_updated),
                        value = "${mlModel.updatedAt.day} ${stringResource(mlModel.updatedAt.monthStringRes())} ${mlModel.updatedAt.year}",
                        modifier = Modifier.weight(1.7f),
                        containerColor = purpleLight,
                        color = titleTextColor
                    )
                }
            }
        }
    }
}