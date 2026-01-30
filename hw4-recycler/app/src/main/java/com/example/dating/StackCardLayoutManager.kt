package com.example.dating

import androidx.recyclerview.widget.RecyclerView
import kotlin.math.min

class StackCardLayoutManager : RecyclerView.LayoutManager() {

    private val maxVisible = 3

    override fun generateDefaultLayoutParams(): RecyclerView.LayoutParams {
        return RecyclerView.LayoutParams(
            RecyclerView.LayoutParams.MATCH_PARENT,
            RecyclerView.LayoutParams.WRAP_CONTENT
        )
    }

    override fun onLayoutChildren(recycler: RecyclerView.Recycler, state: RecyclerView.State) {
        if (itemCount == 0) {
            removeAndRecycleAllViews(recycler)
            return
        }

        detachAndScrapAttachedViews(recycler)

        val visibleCount = min(maxVisible, itemCount)

        // 1) сначала добавляем карты (нижние → средние → верхние)
        for (i in visibleCount - 1 downTo 0) {
            val view = recycler.getViewForPosition(i)
            addView(view)
            measureChildWithMargins(view, 0, 0)

            val width = getDecoratedMeasuredWidth(view)
            val height = getDecoratedMeasuredHeight(view)
            val left = (this.width - width) / 2
            val top = (this.height - height) / 2

            layoutDecorated(view, left, top, left + width, top + height)
        }

        // 2) следим за руками
        // childCount-1 → top
        // childCount-2 → middle
        // childCount-3 → bottom
        for (index in 0 until childCount) {
            val view = getChildAt(index) ?: continue

            val level = childCount - 1 - index

            if (level == 0) {
                view.scaleX = 1f
                view.scaleY = 1f
                view.translationY = 0f
                view.alpha = 1f
                view.translationZ = 3f
            } else if (level == 1) {
                view.scaleX = 0.92f
                view.scaleY = 0.92f
                view.translationY = 30f
                view.alpha = 0.85f
                view.translationZ = 2f
            } else if (level == 2) {
                view.scaleX = 0.84f
                view.scaleY = 0.84f
                view.translationY = 60f
                view.alpha = 0.7f
                view.translationZ = 1f
            }
        }
    }

    override fun canScrollVertically() = false
    override fun canScrollHorizontally() = false
}