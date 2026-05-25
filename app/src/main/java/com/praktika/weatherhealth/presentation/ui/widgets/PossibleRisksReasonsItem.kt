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
import com.praktika.weatherhealth.domain.enums.RiskReason
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText

@Composable
fun PossibleRisksReasonsItem(riskReasons: List<RiskReason>, modifier: Modifier = Modifier.Companion) {
    Column(modifier) {
        Text(
            stringResource(R.string.possible_risk_reasons),
            fontSize = 14.sp,
            fontWeight = FontWeight.Companion.SemiBold,
            color = onCardTitleText,
            modifier = Modifier.Companion.padding(start = 8.dp)
        )
        Spacer(Modifier.Companion.height(5.dp))
        ChipRow(riskReasons.map { stringResource(it.toStringRes()) })
    }
}