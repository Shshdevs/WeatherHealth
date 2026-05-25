package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.extensions.getDrawable
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.SymptomChip

@Composable
fun PossibleSymptomsComponent(symptoms: List<Symptom>) {
    ElevatedCard(colors = CardDefaults.cardColors(whiteCardColor)) {
        Column(Modifier.padding(10.dp)) {
            Text(
                stringResource(R.string.possible_symptoms),
                color = onCardTitleText,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(10.dp))
            FlowRow(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                symptoms.forEach { symptom ->
                    SymptomChip(
                        symptom.getDrawable(),
                        stringResource(symptom.toStringRes())
                    )
                }
            }
        }
    }
}