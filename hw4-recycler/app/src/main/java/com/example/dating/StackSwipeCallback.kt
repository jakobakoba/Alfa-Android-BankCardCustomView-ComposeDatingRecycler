package com.example.dating

import android.graphics.Canvas
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import kotlin.math.abs

class StackSwipeCallback(
   private val adapter: UserAdapter,
   private val decoration: SwipeBackgroundDecoration
) : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.UP) {


   override fun onMove(
       recyclerView: RecyclerView,
       viewHolder: RecyclerView.ViewHolder,
       target: RecyclerView.ViewHolder
   ): Boolean = false

    override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
        val position = viewHolder.bindingAdapterPosition
        if (position != 0) {
            adapter.notifyItemChanged(position)
            return
        }

        decoration.clearSwipe()

        val newList = adapter.currentList.toMutableList()
        if (newList.isNotEmpty()) {
            newList.removeAt(0)
            adapter.submitList(newList)
        }
    }


   override fun onChildDraw(
       c: Canvas,
       recyclerView: RecyclerView,
       viewHolder: RecyclerView.ViewHolder,
       dX: Float,
       dY: Float,
       actionState: Int,
       isCurrentlyActive: Boolean
   ) {
       if (actionState == ItemTouchHelper.ACTION_STATE_SWIPE) {
           val direction = when {
               dX > 0 -> 1
               dX < 0 -> -1
               else -> 0
           }


           decoration.setSwipe(viewHolder.adapterPosition, direction)
           recyclerView.postInvalidate()


           viewHolder.itemView.translationX = dX
           viewHolder.itemView.alpha = 1f - abs(dX) / (recyclerView.width * 0.8f)


           super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive)
       } else {
           super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive)
       }
   }

   override fun clearView(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder) {
       super.clearView(recyclerView, viewHolder)
       viewHolder.itemView.translationX = 0f
       viewHolder.itemView.alpha = 1f
       decoration.clearSwipe()
       recyclerView.postInvalidate()
   }

   override fun getSwipeThreshold(viewHolder: RecyclerView.ViewHolder): Float = 0.3f

   override fun getSwipeEscapeVelocity(defaultValue: Float): Float = defaultValue * 0.5f
}