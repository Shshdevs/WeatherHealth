package com.praktika.weatherhealth.presentation.ui.alerts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.red
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogOutAlert(visible: Boolean, onLogOut: () -> Unit, onCancel: () -> Unit) {
    if (visible) {
        BasicAlertDialog(
            onDismissRequest = onCancel,
            modifier = Modifier.wrapContentHeight(),
            properties = DialogProperties()
        ) {
            OutlinedCard(
                colors = CardDefaults.outlinedCardColors(whiteCardColor, contentColor = red),
                border = BorderStroke(2.dp, red)
            ) {
                Column(
                    Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        stringResource(R.string.log_out_alert_title),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(5.dp))

                    Text(
                        stringResource(R.string.log_out_alert_subtitle),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(30.dp))
                    OutlinedButton(
                        onClick = onCancel, modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(whiteCardColor, red),
                        border = BorderStroke(2.dp, red)

                    ) {
                        Text(stringResource(R.string.cancel))
                    }
                    Spacer(Modifier.height(10.dp))
                    Button(
                        onClick = onLogOut, modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(red, whiteCardColor),
                    ) {
                        Text(stringResource(R.string.log_out_alert_yes))
                    }
                }
            }
        }
    }
}