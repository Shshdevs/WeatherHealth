package com.praktika.weatherhealth.presentation.ui.custom

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun ContinueWithGoogleButton(onContinueWithGoogle: () -> Unit) {
    OutlinedButton(onContinueWithGoogle,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = whiteCardColor,
            contentColor = purpleMain,
        ),
        border = BorderStroke(2.dp, purpleMain.copy(0.2f)),
        contentPadding = PaddingValues(15.dp, 15.dp)) {
        Icon(painterResource(R.drawable.google), "Google")
        Spacer(Modifier.width(10.dp))
        Text(stringResource(R.string.continue_with_google))
    }
}