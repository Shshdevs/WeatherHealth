package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.extensions.getDrawable
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.SelectSymptomChip

@Composable
fun SelectSymptomsComponent(
    opened: Boolean,
    selectedSymptoms: List<Symptom>,
    onSymptomClick: (Symptom) -> Unit,
    onOpenedChange:() -> Unit,
    modifier: Modifier,
) {
    ElevatedCard(
        modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Column(Modifier.padding(20.dp).animateContentSize()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text(
                        stringResource(R.string.what_are_your_symptoms),
                        color = titleTextColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        stringResource(R.string.choose_your_symptoms),
                        color = secondaryTextColor,
                        fontSize = 14.sp,
                    )
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onOpenedChange) {
                    Icon(
                        painterResource(R.drawable.next), "Open",
                        modifier = Modifier.rotate(
                            if (opened) -90f else 90f
                        )
                    )
                }
            }
            if (opened) {
                Spacer(Modifier.height(10.dp))

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Symptom.entries.forEach { symptom ->
                        SelectSymptomChip(
                            symptom.getDrawable(),
                            stringResource(symptom.toStringRes()),
                            selected = symptom in selectedSymptoms,
                            onClick = { onSymptomClick(symptom) },
                            modifier = Modifier
                        )
                    }
                }
            }
        }
    }
}