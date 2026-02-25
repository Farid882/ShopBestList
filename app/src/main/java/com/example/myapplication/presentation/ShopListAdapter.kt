package com.example.myapplication.presentation

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import com.example.myapplication.R
import com.example.myapplication.domain.ShopItem

class ShopListAdapter : ListAdapter<ShopItem, ShopItemViewHolder>(
    ShopItemDiffCallback()
) {
    var onShopLongClickListener: ((ShopItem) -> Unit)? = null
    var onShopClickListener: ((ShopItem) -> Unit)? = null

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): ShopItemViewHolder {
        var count = 0
        Log.d("ShopListAdapter", "createViewHolder : count = ${++count}")
        val layout = when (viewType) {
            VIEW_TYPE_ENABLED -> R.layout.item_shop_enabled
            VIEW_TYPE_DISABLED -> R.layout.shop_item_disabled
            else -> throw RuntimeException("UKNOWE ITEM")
        }
        val view = LayoutInflater.from(parent.context)
            .inflate(layout, parent, false)
        return ShopItemViewHolder(view)
    }


    override fun onBindViewHolder(
        holder: ShopItemViewHolder,
        position: Int,
    ) {
        val shopItem = currentList[position]
        if (shopItem.enabled) {
            holder.tv_name.text = shopItem.name
            holder.tv_count.text = shopItem.count.toString()

        } else {
            holder.tv_name.text = ""
            holder.tv_count.text = shopItem.count.toString()
        }
        holder.view.setOnLongClickListener {
            onShopLongClickListener?.invoke(shopItem)
            true
        }
        holder.view.setOnClickListener {
            onShopClickListener?.invoke(shopItem)
        }
    }

    override fun getItemViewType(position: Int): Int {

        val item = currentList[position]
        return if (item.enabled) {
            VIEW_TYPE_ENABLED
        } else {
            VIEW_TYPE_DISABLED
        }
    }


    companion object {
        const val VIEW_TYPE_ENABLED = 100
        const val VIEW_TYPE_DISABLED = 101
        const val MAX_POOL_SIZE = 20
    }

}