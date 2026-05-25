package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.animation.graphics.ExperimentalAnimationGraphicsApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.ui.custom.DottedProgressSlider
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@OptIn(ExperimentalAnimationGraphicsApi::class)
@Composable
fun MoodFaceComponent(
    wellBeingScore: Int,
    onWellBeingScoreChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(
        modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Column {
            Column(Modifier.padding(20.dp)) {
                Text(
                    stringResource(R.string.how_do_you_feel),
                    color = titleTextColor,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    stringResource(R.string.rate_you_condition),
                    color = secondaryTextColor,
                    fontSize = 14.sp,
                )
            }
            Column {
                Box(
                    Modifier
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
                        painterResource(R.drawable.dreamy_hills),
                        "Hills"
                    )
                    Image(
                        painterResource(wellBeingScore.toFaceMood().getDrawable()),
                        "Face Mood",
                        modifier = Modifier
                            .align(Alignment.Center)
                            .size(120.dp)
                    )
                }

                DottedProgressSlider(
                    wellBeingScore, onWellBeingScoreChange,
                    modifier = Modifier.offset(y = (-40).dp),
                    activeColor = purpleMain,
                    thumbColor = purpleMain,
                    inactiveColor = Color(0xFFC0AECD),
                )

                Row(Modifier
                    .align(Alignment.CenterHorizontally)
                    .offset(y = (-20).dp)) {
                    Text(
                        stringResource(R.string.today),
                        fontSize = 14.sp,
                        color = secondaryTextColor
                    )
                    Text(
                        ' ' + stringResource(wellBeingScore.toFaceMood().getString()),
                        fontSize = 14.sp,
                        color = titleTextColor,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

        }
    }
}

enum class FaceMood {
    VERY_BAD,
    BAD,
    NORMAL,
    GOOD,
    VERY_GOOD
}


fun Int.toFaceMood(): FaceMood {
    return when {
        this <= 2 -> FaceMood.VERY_BAD
        this <= 4 -> FaceMood.BAD
        this <= 6 -> FaceMood.NORMAL
        this <= 8 -> FaceMood.GOOD
        else -> FaceMood.VERY_GOOD
    }
}

fun FaceMood.getDrawable(): Int {
    return when (this) {
        FaceMood.VERY_BAD -> R.drawable.very_bad
        FaceMood.BAD -> R.drawable.bad
        FaceMood.NORMAL -> R.drawable.normal
        FaceMood.GOOD -> R.drawable.good
        FaceMood.VERY_GOOD -> R.drawable.very_good
    }
}

fun FaceMood.getString(): Int {
    return when (this) {
        FaceMood.VERY_BAD -> R.string.very_bad
        FaceMood.BAD -> R.string.bad
        FaceMood.NORMAL -> R.string.normal
        FaceMood.GOOD -> R.string.good
        FaceMood.VERY_GOOD -> R.string.very_good
    }
}