package com.example.dating

import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.RecyclerView

class SwipeItemAnimator : DefaultItemAnimator() {
    init {
        removeDuration = 0
        addDuration = 0
        changeDuration = 0
        moveDuration = 0
    }

    override fun animateRemove(holder: RecyclerView.ViewHolder): Boolean {
        dispatchRemoveFinished(holder)
        return false
    }
}