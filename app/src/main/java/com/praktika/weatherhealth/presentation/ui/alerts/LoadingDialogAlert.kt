package com.praktika.weatherhealth.presentation.ui.alerts

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.praktika.weatherhealth.presentation.ui.components.LoadingComponent
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoadingDialogAlert(visible: Boolean) {
    if (visible) {
        BasicAlertDialog(
            onDismissRequest = {},
            modifier = Modifier.height(400.dp),
            properties = DialogProperties(
                dismissOnBackPress = false,
                dismissOnClickOutside = false,
                usePlatformDefaultWidth = true
            )
        ) {
            ElevatedCard(colors = CardDefaults.elevatedCardColors(whiteCardColor)) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    LoadingComponent()
                }
            }
        }
    }
}