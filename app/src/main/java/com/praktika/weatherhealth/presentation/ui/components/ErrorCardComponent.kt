package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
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
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun ErrorCardComponent(onRetry: () -> Unit, modifier: Modifier = Modifier) {
    ElevatedCard(modifier = modifier, colors = CardDefaults.cardColors(whiteCardColor)) {
        Column(
            Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(painterResource(R.drawable.postbox), "Error", modifier = Modifier.size(300.dp))
            Text(
                stringResource(R.string.something_went_wrong),
                fontSize = 18.sp,
                color = titleTextColor.copy(0.8f),
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(5.dp))

            Text(
                stringResource(R.string.something_went_wrong_desc),
                fontSize = 14.sp,
                color = secondaryTextColor
            )
            Spacer(Modifier.height(10.dp))
            Button(onClick = onRetry, shape = RoundedCornerShape(10.dp)) {
                Text(stringResource(R.string.retry))
            }
        }
    }
}