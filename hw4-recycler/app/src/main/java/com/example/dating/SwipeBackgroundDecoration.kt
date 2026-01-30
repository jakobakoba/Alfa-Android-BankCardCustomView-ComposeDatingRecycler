package com.example.dating

import android.graphics.Canvas
import android.graphics.Paint
import androidx.recyclerview.widget.RecyclerView
import androidx.core.graphics.toColorInt

class SwipeBackgroundDecoration : RecyclerView.ItemDecoration() {

    private val leftPaint = Paint().apply { color = "#FF4081".toColorInt() }
    private val rightPaint = Paint().apply { color = "#2196F3".toColorInt() }
    private var swipeDirection: Int = 0
    private var swipePosition: Int = -1

    fun setSwipe(position: Int, direction: Int) {
        swipePosition = position
        swipeDirection = direction
    }

    fun clearSwipe() {
        swipePosition = -1
    }

    override fun onDrawOver(c: Canvas, parent: RecyclerView, state: RecyclerView.State) {
        if (swipePosition == -1) return

        val child = parent.findViewHolderForAdapterPosition(swipePosition)?.itemView ?: return
        val paint = when {
            swipeDirection < 0 -> leftPaint
            swipeDirection > 0 -> rightPaint
            else -> return
        }

        c.drawRect(
            child.left.toFloat(),
            child.top.toFloat(),
            child.right.toFloat(),
            child.bottom.toFloat(),
            paint
        )
    }
}