package com.bor96dev.hw4customview

import androidx.compose.foundation.Image
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs


private const val bankCardAspectRatio = 1.586f
@Composable
fun BankCardUi(
    rotationAngle: State<Float>,
    interactionSource: MutableInteractionSource,
    modifier: Modifier = Modifier
        .clickable(
            interactionSource = interactionSource,
            indication = LocalIndication.current,
            onClick = {}
        )
) {
    var showCardNumber by rememberSaveable { mutableStateOf(false) }

    val needRenderBackSide = remember {
        derivedStateOf {
            val normalizedAngle = abs(rotationAngle.value % 360f)
            normalizedAngle in 90f..270f
        }
    }

    val sideModifier = modifier
        .widthIn(min = 240.dp)
        .aspectRatio(bankCardAspectRatio)
        .graphicsLayer {
            rotationY = rotationAngle.value
            cameraDistance = 12.dp.toPx()
        }
        .clip(shape = RoundedCornerShape(20.dp))

    Box {
        Box(
            modifier = sideModifier
                .graphicsLayer {
                    alpha = if (needRenderBackSide.value) 1f else 0f
                    rotationY = 180f
                }
        ) {
            Image(
                painter = painterResource(R.drawable.loading),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.7f))
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 28.dp)
                    .height(40.dp)
                    .background(Color.Black)
            )
        }
        Box(
            modifier = sideModifier
                .graphicsLayer {
                    alpha = if (needRenderBackSide.value) 0f else 1f
                }
        ) {
            Image(
                painter = painterResource(R.drawable.loading),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (-8).dp, y = 12.dp)
                    .size(64.dp)
            )
            Text(
                text = "12/25",
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp),
                fontSize = 12.sp,
                color = Color.White
            )

            if (!showCardNumber) {

                Text(
                    text = "**** **** **** ****",
                    modifier = Modifier
                        .align(Alignment.Center)
                        .clickable { showCardNumber = true },
                    color = Color.White,
                    fontSize = 12.sp,
                )
                Text(
                    text = "Нажмите, чтобы показать",
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(top = 24.dp)
                        .clickable { showCardNumber = true }
                        .alpha(0.5f),
                    color = Color.White,
                    fontSize = 12.sp,
                )
            } else {
                Text(
                    text = "1234 5678 9012 3456",
                    modifier = Modifier
                        .align(Alignment.Center)
                        .clickable { showCardNumber = false },
                    color = Color.White,
                    fontSize = 12.sp,
                )
            }
        }
    }
}