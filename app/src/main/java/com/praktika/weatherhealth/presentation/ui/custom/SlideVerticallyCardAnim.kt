package com.praktika.weatherhealth.presentation.ui.custom

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Composable

@Composable
fun SlideVerticallyCardAnim(
    visible: Boolean,
    content: @Composable (AnimatedVisibilityScope.() -> Unit),
) {
    AnimatedVisibility(
        visible,
        enter = slideInVertically { it / 2 },
        exit = slideOutVertically { it / 2 },
        content = content
    )
}