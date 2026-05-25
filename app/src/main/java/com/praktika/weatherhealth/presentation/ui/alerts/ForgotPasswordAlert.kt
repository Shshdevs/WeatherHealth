package com.praktika.weatherhealth.presentation.ui.alerts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.custom.CustomTextField
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import kotlinx.coroutines.delay


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotPasswordAlert(
    visible: Boolean,
    email: String,
    isEmailError: Boolean,
    onEmailChange: (String) -> Unit,
    onSendLink: () -> Unit,
    onClose: () -> Unit,
) {
    var timer by remember { mutableIntStateOf(0) }
    val focusManager = LocalFocusManager.current
    LaunchedEffect(timer) {
        delay(1000)
        if (timer != 0) timer -= 1
    }
    if (visible) {
        BasicAlertDialog(
            onDismissRequest = onClose,
            modifier = Modifier.wrapContentHeight(),
            properties = DialogProperties()
        ) {
            OutlinedCard(
                colors = CardDefaults.outlinedCardColors(whiteCardColor, contentColor = purpleMain),
                border = BorderStroke(2.dp, purpleMain)
            ) {
                Column(
                    Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        stringResource(R.string.reset_password_alert_title),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(5.dp))

                    Text(
                        stringResource(R.string.reset_password_alert_desc),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(30.dp))

                    CustomTextField(
                        value = email,
                        onValueChange = onEmailChange,
                        label = "Email",
                        "example@mail.com",
                        leadingIcon = R.drawable.mail,
                        isError = isEmailError,
                        errorText = stringResource(R.string.invalid_email),
                        keyboardOptions = KeyboardOptions.Default.copy(
                            imeAction = ImeAction.Done,
                            keyboardType = KeyboardType.Email
                        ),
                        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() })
                    )
                    Spacer(Modifier.height(10.dp))

                    Button(
                        onClick = {
                            if (timer == 0) {
                                onSendLink()
                                timer = 30
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(purpleMain, whiteCardColor),
                    ) {
                        Text(stringResource(R.string.reset_password_alert_send_link) + if (timer != 0) " ($timer)" else "")
                    }
                    OutlinedButton(
                        onClick = onClose, modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(whiteCardColor, purpleMain),
                        border = BorderStroke(2.dp, purpleMain)

                    ) {
                        Text(stringResource(R.string.reset_password_alert_close))
                    }
                }
            }
        }
    }
}