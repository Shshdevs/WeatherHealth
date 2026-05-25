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
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.events.SignUpPageEvents
import com.praktika.weatherhealth.presentation.model.SignUpPageUiModel
import com.praktika.weatherhealth.presentation.ui.alerts.LoadingDialogAlert
import com.praktika.weatherhealth.presentation.ui.custom.ContinueWithGoogleButton
import com.praktika.weatherhealth.presentation.ui.custom.AuthMediumTopBar
import com.praktika.weatherhealth.presentation.ui.custom.CustomTextField
import com.praktika.weatherhealth.presentation.ui.widgets.OrContinueWith
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun SignUpPageContent(
    signUpPageUiModel: SignUpPageUiModel = SignUpPageUiModel(),
    onEvent: (SignUpPageEvents) -> Unit = {},
) {
    val focusManager = LocalFocusManager.current
    Column(
        Modifier
            .fillMaxSize()
            .background(whiteBackground)
    ) {
        AuthMediumTopBar(
            stringResource(R.string.create_account),
            R.drawable.flower,
            stringResource(R.string.sign_up_quote)
        ) { onEvent(SignUpPageEvents.OnGoBack) }

        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            CustomTextField(
                value = signUpPageUiModel.email,
                onValueChange = { onEvent(SignUpPageEvents.OnEmailChange(it)) },
                label = "Email",
                "example@mail.com",
                leadingIcon = R.drawable.mail,
                isError = signUpPageUiModel.isEmailError || signUpPageUiModel.isEmailCollision,
                errorText = if (signUpPageUiModel.isEmailCollision) stringResource(R.string.email_sign_up_collision) else stringResource(
                    R.string.invalid_email
                ),
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next, keyboardType = KeyboardType.Email),
                keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
            )

            CustomTextField(
                value = signUpPageUiModel.password,
                onValueChange = { onEvent(SignUpPageEvents.OnPasswordChange(it)) },
                label = stringResource(R.string.password),
                "Password",
                leadingIcon = R.drawable.lock,
                isError = signUpPageUiModel.isPasswordLengthError,
                errorText = stringResource(R.string.paswword_length_error),
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next, keyboardType = KeyboardType.Password),
                keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                visualTransformation = if (signUpPageUiModel.showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { onEvent(SignUpPageEvents.OnChangeShowPassword) }) {
                        Icon(
                            painterResource(if (signUpPageUiModel.showPassword) R.drawable.eye_crossed else R.drawable.eye),
                            "Show password"
                        )
                    }
                }
            )

            CustomTextField(
                value = signUpPageUiModel.repeatPassword,
                onValueChange = { onEvent(SignUpPageEvents.OnRepeatPasswordChange(it)) },
                label = stringResource(R.string.repeat_password),
                "Password",
                leadingIcon = R.drawable.lock,
                isError = signUpPageUiModel.isRepeatPasswordError,
                errorText = stringResource(R.string.passwords_dont_match),
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done, keyboardType = KeyboardType.Password),
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                visualTransformation = if (signUpPageUiModel.showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { onEvent(SignUpPageEvents.OnChangeShowPassword) }) {
                        Icon(
                            painterResource(if (signUpPageUiModel.showPassword) R.drawable.eye_crossed else R.drawable.eye),
                            "Show password"
                        )
                    }
                }
            )

            Button(
                { onEvent(SignUpPageEvents.OnSignUp) },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = purpleMain,
                    contentColor = whiteCardColor
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.create))
            }

            OrContinueWith()

            ContinueWithGoogleButton { onEvent(SignUpPageEvents.OnGoogleSignIn) }

            Row(
                Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable(onClick = { onEvent(SignUpPageEvents.OnNavigateSignIn) }),
            ) {
                Text(stringResource(R.string.already_signed_up), color = purpleMain.copy(0.8f))
                Spacer(Modifier.width(5.dp))
                Text(
                    stringResource(R.string.sign_in),
                    color = purpleMain,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
    LoadingDialogAlert(signUpPageUiModel.showLoading)
}