package com.example.myapplication.domain

import androidx.lifecycle.LiveData

interface ShopListRepository {
    fun addShopItem(shopItem: ShopItem)
    fun deleteShopItem(shopItem: ShopItem)
    fun editeShopItem(shopItem: ShopItem)
    fun getShopItem(shopItemID: Int): ShopItem

    fun getShopList(): LiveData<List<ShopItem>>
}