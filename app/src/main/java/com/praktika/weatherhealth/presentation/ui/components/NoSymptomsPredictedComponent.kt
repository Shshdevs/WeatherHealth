package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun NoSymptomsPredictedComponent() {
    ElevatedCard(colors = CardDefaults.cardColors(whiteCardColor, secondaryTextColor)) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(painterResource(R.drawable.smile_beam), "Smile", modifier = Modifier.size(64.dp))
            Spacer(Modifier.height(10.dp))
            Text(
                stringResource(R.string.no_symptoms_predicted),
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.width(150.dp)
            )
        }
    }
}