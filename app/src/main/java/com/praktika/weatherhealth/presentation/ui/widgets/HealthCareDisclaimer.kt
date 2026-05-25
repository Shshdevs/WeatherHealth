package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Preview
@Composable
fun HealthCareDisclaimer() {

    ElevatedCard(colors = CardDefaults.cardColors(whiteCardColor, secondaryTextColor)) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp)
        ) {

            Text(
                stringResource(R.string.disclaimer), fontSize = 11.sp,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(30.dp))
            Image(
                painterResource(R.drawable.health_care),
                "Health Care",
                modifier = Modifier
                    .size(56.dp)
                    .scale(3.2f)

            )
            Spacer(Modifier.width(10.dp))
        }
    }
}