package com.example.myapplication.presentation

import androidx.lifecycle.ViewModel
import com.example.myapplication.data.ShopListRepositoryImpl
import com.example.myapplication.domain.DeleteShopItemUseCase
import com.example.myapplication.domain.EditeShopItemUseCase
import com.example.myapplication.domain.GetShopListUseCase
import com.example.myapplication.domain.ShopItem

class MainViewModel: ViewModel() {
    private val repository= ShopListRepositoryImpl
    private val getShopListUseCase= GetShopListUseCase(repository)
    private val editeShopItemUseCase= EditeShopItemUseCase(repository)
    private val deleteShopItemUseCase= DeleteShopItemUseCase(repository)

    val shopList = getShopListUseCase.getShopList()

    fun changeEnabledState(shopItem: ShopItem){
        val newItem = shopItem.copy(enabled = !shopItem.enabled)
        editeShopItemUseCase.editeShopItem(newItem)
    }
    fun deleteShopItem(shopItem: ShopItem){
        deleteShopItemUseCase.deleteShopItem(shopItem)
    }
}