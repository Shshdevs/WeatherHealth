package com.praktika.weatherhealth.presentation.ui.cards

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.custom.DismissableCardFrame
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.red
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor


@Composable
fun SettingsCard(
    onDismiss: () -> Unit,
    onNotificationsSettings: () -> Unit,
    onChangePassword: () -> Unit,
    onLogOut: () -> Unit,
) {
    DismissableCardFrame(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 240.dp),
        paddingValues = PaddingValues(20.dp),
        onDismissRequest = onDismiss,
        content = {
            Text(
                stringResource(R.string.settings),
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                color = titleTextColor
            )

            Spacer(Modifier.height(20.dp))
            OutlinedButton(
                onClick = onNotificationsSettings,
                colors = ButtonDefaults.outlinedButtonColors(whiteCardColor, purpleMain),
                border = BorderStroke(1.dp, purpleMain),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(painterResource(R.drawable.bell), "Notifications")
                Spacer(Modifier.width(10.dp))
                Text(stringResource(R.string.settings_notifications))
            }

            Button(
                onClick = onChangePassword,
                colors = ButtonDefaults.buttonColors(purpleMain, whiteCardColor),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(painterResource(R.drawable.lock), "Password")
                Spacer(Modifier.width(10.dp))
                Text(stringResource(R.string.settings_change_my_password))
            }
            Button(
                onClick = onLogOut,
                colors = ButtonDefaults.buttonColors(red, whiteCardColor),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(painterResource(R.drawable.exit), "Log out")
                Spacer(Modifier.width(10.dp))
                Text(stringResource(R.string.settings_log_out))
            }
        }
    )
}