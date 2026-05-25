package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.custom.YesNoToggle
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun TookAPillComponent(
    tookAPill: Boolean,
    onChange: (Boolean) -> Unit,
    modifier: Modifier,
) {
    ElevatedCard(
        modifier.fillMaxWidth(), colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Row(
            Modifier.padding(vertical = 20.dp, horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(Modifier.width(200.dp)) {
                Text(
                    stringResource(R.string.drugs),
                    color = titleTextColor,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    stringResource(R.string.have_you_drug),
                    color = secondaryTextColor,
                    fontSize = 14.sp,
                )
            }

            Spacer(Modifier.weight(1f))
            YesNoToggle(
                tookAPill,
                onChange,
                shape = CircleShape, modifier = Modifier
            )
        }
    }
}