package com.praktika.weatherhealth.presentation.ui.content

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.events.AuthMainPageEvents
import com.praktika.weatherhealth.presentation.ui.custom.ContinueWithGoogleButton
import com.praktika.weatherhealth.presentation.ui.widgets.HeartInCloud
import com.praktika.weatherhealth.presentation.ui.widgets.OrContinueWith
import com.praktika.weatherhealth.presentation.ui.theme.purple
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@Composable
fun AuthMainPageContent(
    onEvent: (AuthMainPageEvents) -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(whiteBackground),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            Modifier
                .offset(y = 10.dp, x  = 15.dp)
                .height(310.dp)
                .fillMaxWidth()
                .graphicsLayer(compositingStrategy = CompositingStrategy.Offscreen)
                .drawWithContent {
                    drawContent()
                    drawRect(
                        brush = Brush.verticalGradient(
                            0.7f to whiteBackground,
                            0.95f to Transparent,
                            1f to Transparent
                        ), blendMode = BlendMode.DstIn
                    )
                }
        ) {
            Image(
                painterResource(R.drawable.calm),
                "Calm",
                modifier = Modifier
                    .height(320.dp)
                    .fillMaxWidth()
            )
        }
        HeartInCloud(modifier = Modifier, size = 72.dp, color = purple)

        Text(
            stringResource(R.string.app_name),
            color = titleTextColor,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(10.dp))
        Text(
            stringResource(R.string.auth_quote),
            modifier = Modifier.width(200.dp),
            color = titleTextColor,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Medium
        )
        Spacer(Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp), verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                { onEvent(AuthMainPageEvents.NavigateSignUp) },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = purpleMain,
                    contentColor = whiteCardColor
                ),
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(stringResource(R.string.create_account))
            }
            OutlinedButton(
                { onEvent(AuthMainPageEvents.NavigateSignIn) },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = whiteBackground,
                    contentColor = purpleMain
                ),
                border = BorderStroke(1.dp, purpleMain),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.sign_in))
            }
            OrContinueWith()
            ContinueWithGoogleButton { onEvent(AuthMainPageEvents.GoogleSignIn) }
        }
    }
}