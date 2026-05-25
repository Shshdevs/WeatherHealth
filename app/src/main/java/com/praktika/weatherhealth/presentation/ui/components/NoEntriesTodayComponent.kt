package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun NoEntriesTodayComponent(onAddEntry: () -> Unit, modifier: Modifier) {
    ElevatedCard(

        colors = CardDefaults.elevatedCardColors(whiteCardColor),
        modifier = modifier
    ) {
        Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Image(painterResource(R.drawable.diary_pic), "Diary", modifier = Modifier.size(200.dp))
            Spacer(Modifier.height(20.dp))
            Text(
                stringResource(R.string.no_entries_today),
                color = titleTextColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(10.dp))
            Text(
                stringResource(R.string.no_entries_today_desc),
                color = secondaryTextColor,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(10.dp))
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onAddEntry,
                colors = ButtonDefaults.buttonColors(purpleMain, whiteCardColor)
            ) {
                Icon(painterResource(R.drawable.add_note), "Add note")
                Spacer(Modifier.width(10.dp))
                Text(stringResource(R.string.no_entries_today_action))
            }
        }
    }
}