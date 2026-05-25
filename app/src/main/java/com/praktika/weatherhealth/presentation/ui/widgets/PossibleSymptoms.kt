package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText

@Composable
fun PossibleSymptoms(symptoms: List<Symptom>, modifier: Modifier = Modifier) {
    Column(modifier) {
        Text(
            stringResource(R.string.possible_symptoms),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = onCardTitleText,
            modifier = Modifier.padding(start = 8.dp)
        )
        Spacer(Modifier.height(5.dp))
        ChipRow(symptoms.map { stringResource(it.toStringRes()) })
    }
}

