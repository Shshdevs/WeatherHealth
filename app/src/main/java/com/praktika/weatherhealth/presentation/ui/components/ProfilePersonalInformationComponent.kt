package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.extensions.monthStringRes
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.presentation.ui.theme.gray
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.RowedItem

@Composable
fun ProfilePersonalInformationComponent(user: User, modifier: Modifier = Modifier) {
    ElevatedCard(modifier = modifier, colors = CardDefaults.elevatedCardColors(whiteCardColor)) {
        Column(Modifier.padding(20.dp)) {
            Text(
                stringResource(R.string.profile_personal_info),
                color = onCardTitleText,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(10.dp))
            user.birthDate?.let {
                RowedItem(
                    R.drawable.cake,
                    stringResource(R.string.profile_date_of_birth),
                    "${it.day} ${stringResource(it.monthStringRes())} ${it.year}"
                )
            }
            Spacer(Modifier.height(2.dp))

            Box(
                Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .padding(start = 44.dp)
                    .background(gray.copy(0.2f), CircleShape)
            )
            Spacer(Modifier.height(2.dp))

            RowedItem(
                R.drawable.heart,
                stringResource(R.string.profile_health_category),
                stringResource(user.healthCategory.toStringRes())
            )
        }
    }
}