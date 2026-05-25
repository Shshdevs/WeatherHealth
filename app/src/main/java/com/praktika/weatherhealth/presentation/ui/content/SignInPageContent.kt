package com.praktika.weatherhealth.presentation.ui.content

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.events.SignInPageEvents
import com.praktika.weatherhealth.presentation.model.SignInPageUiModel
import com.praktika.weatherhealth.presentation.ui.alerts.ForgotPasswordAlert
import com.praktika.weatherhealth.presentation.ui.alerts.LoadingDialogAlert
import com.praktika.weatherhealth.presentation.ui.custom.AuthMediumTopBar
import com.praktika.weatherhealth.presentation.ui.custom.ContinueWithGoogleButton
import com.praktika.weatherhealth.presentation.ui.custom.CustomTextField
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.OrContinueWith

@Composable
fun SignInPageContent(
    signInPageUiModel: SignInPageUiModel,
    onEvent: (SignInPageEvents) -> Unit,
) {
    val focusManager = LocalFocusManager.current
    Column(
        Modifier
            .fillMaxSize()
            .background(whiteBackground)
    ) {
        AuthMediumTopBar(
            stringResource(R.string.sign_in_account),
            R.drawable.heart,
            stringResource(R.string.sign_in_quote)
        ) { onEvent(SignInPageEvents.OnGoBack) }

        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            CustomTextField(
                value = signInPageUiModel.email,
                onValueChange = { onEvent(SignInPageEvents.OnEmailChange(it)) },
                label = "Email",
                "example@mail.com",
                leadingIcon = R.drawable.mail,
                isError = signInPageUiModel.isEmailError,
                errorText = stringResource(R.string.invalid_email),
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Next,
                    keyboardType = KeyboardType.Email
                ),
                keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
            )

            CustomTextField(
                value = signInPageUiModel.password,
                onValueChange = { onEvent(SignInPageEvents.OnPasswordChange(it)) },
                label = stringResource(R.string.password),
                "Password",
                leadingIcon = R.drawable.lock,
                isError = signInPageUiModel.isPasswordError,
                errorText = stringResource(R.string.wrong_password),
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Done,
                    keyboardType = KeyboardType.Password
                ),
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                visualTransformation = if (signInPageUiModel.showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { onEvent(SignInPageEvents.OnChangeShowPassword) }) {
                        Icon(
                            painterResource(if (signInPageUiModel.showPassword) R.drawable.eye_crossed else R.drawable.eye),
                            "Show password"
                        )
                    }
                }
            )

            Text(
                stringResource(R.string.forgot_password),
                modifier = Modifier
                    .align(Alignment.End)
                    .clickable(
                        onClick = { onEvent(SignInPageEvents.OnChangeForgotPassword) }
                    ),
                color = purpleMain,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
            Button(
                { onEvent(SignInPageEvents.OnSignIn) },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = purpleMain,
                    contentColor = whiteCardColor
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.sign_in))
            }

            OrContinueWith()

            ContinueWithGoogleButton { onEvent(SignInPageEvents.OnGoogleSignIn) }

            Row(
                Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable(onClick = { onEvent(SignInPageEvents.OnNavigateSignUp) }),
            ) {
                Text(stringResource(R.string.not_signed_up), color = purpleMain.copy(0.8f))
                Spacer(Modifier.width(5.dp))
                Text(
                    stringResource(R.string.create),
                    color = purpleMain,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
    LoadingDialogAlert(signInPageUiModel.showLoading)
    ForgotPasswordAlert(
        visible = signInPageUiModel.showForgotPasswordDialog,
        email = signInPageUiModel.email,
        isEmailError = signInPageUiModel.isEmailError,
        onEmailChange = { onEvent(SignInPageEvents.OnEmailChange(it)) },
        onSendLink = { onEvent(SignInPageEvents.OnSendPasswordResetLink) },
        onClose = { onEvent(SignInPageEvents.OnChangeForgotPassword) }
    )
}