package com.example.myapplication.presentation

import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.ItemTouchHelper.RIGHT
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.ShopListRepositoryImpl.deleteShopItem

class SwipeToDeleteCallback(
    private val adapter: ShopListAdapter, swipeDirs: Int
) : ItemTouchHelper.SimpleCallback(ItemTouchHelper.LEFT or RIGHT, swipeDirs){
    override fun onMove(
        recyclerView: RecyclerView,
        viewHolder: RecyclerView.ViewHolder,
        target: RecyclerView.ViewHolder,
    ): Boolean {
        return false
    }

    override fun onSwiped(
        viewHolder: RecyclerView.ViewHolder,
        direction: Int,
    ) {
        val position = viewHolder.getAbsoluteAdapterPosition()
        val item =adapter.shopList[position]
        deleteShopItem(item)
    }

}