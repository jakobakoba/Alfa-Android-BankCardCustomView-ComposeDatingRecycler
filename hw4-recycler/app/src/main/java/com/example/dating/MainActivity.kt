package com.example.dating

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        val adapter = UserAdapter()
        val layoutManager = StackCardLayoutManager()
        val decoration = SwipeBackgroundDecoration()

        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = adapter
        recyclerView.addItemDecoration(decoration)
        recyclerView.itemAnimator = SwipeItemAnimator()

        val itemTouchHelper = ItemTouchHelper(StackSwipeCallback(adapter, decoration))
        itemTouchHelper.attachToRecyclerView(recyclerView)

        adapter.submitList(DataMock.getUsers())
    }
}