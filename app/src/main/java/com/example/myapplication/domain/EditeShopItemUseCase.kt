package com.example.myapplication.domain

class EditeShopItemUseCase(private val shopItemRepository: ShopListRepository) {
    fun editeShopItem(shopItem: ShopItem){
        shopItemRepository.editeShopItem(shopItem)
    }
}