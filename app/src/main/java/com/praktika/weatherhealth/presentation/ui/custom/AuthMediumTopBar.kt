package com.praktika.weatherhealth.presentation.ui.custom

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthMediumTopBar(title: String, quoteIcon: Int, quote: String, onBackClicked: () -> Unit) {
    LargeTopAppBar(
        title = {
            Column {
                Text(title, color = titleTextColor, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painterResource(quoteIcon),
                        "Quote Icon",
                        modifier = Modifier.size(18.dp),
                        tint = purpleMain.copy(0.8f)
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(quote, fontSize = 14.sp, color = purpleMain.copy(0.8f))
                }
            }
        },
        modifier = Modifier.fillMaxWidth().padding(start = 5.dp),
        navigationIcon = {
            IconButton(onBackClicked) {
                Icon(
                    painterResource(R.drawable.next), "Back",
                    modifier = Modifier
                        .rotate(180f)
                        .scale(1.5f),
                    tint = titleTextColor
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            whiteBackground
        ),
    )
}
