package com.bor96dev.recyclercompose

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import kotlin.math.abs
import kotlin.math.roundToInt

@Composable
fun SwipeCard(
    onSwipeTop: () -> Unit,
    swipeThreshold: Float = 600f,
    sensitivityFactor: Float = 3f,
    content: @Composable () -> Unit
) {
    var offset by remember { mutableStateOf(0f) }
    var dismissTop by remember { mutableStateOf(false) }
    val density = LocalDensity.current.density

    val animatedOffset by animateFloatAsState(
        targetValue = if (dismissTop) -swipeThreshold else offset,
        finishedListener = {
            if (dismissTop) {
                onSwipeTop.invoke()
            }
        }
    )
    Box(
        modifier = Modifier
            .offset { IntOffset(0, offset.roundToInt()) }
            .pointerInput(Unit) {
                detectVerticalDragGestures(
                    onDragEnd = {
                        if (offset < -swipeThreshold / 2) {
                            dismissTop = true
                        } else {
                            offset = 0f
                        }
                    },
                    onDragCancel = {
                        offset = 0f
                    }
                )
                { change, _ ->
                    val verticalDrag = change.positionChange().y
                    if (verticalDrag < 0 || (verticalDrag > 0 && offset < 0)) {
                        offset += (verticalDrag / density) * sensitivityFactor
                    }
                    if (offset < -swipeThreshold) {
                        dismissTop = true
                    }
                    if (change.positionChange() != Offset.Zero) change.consume()
                }
            }
            .graphicsLayer(
                alpha = 1f - abs(animatedOffset / swipeThreshold),
            )
    ) {
        content()
    }
}