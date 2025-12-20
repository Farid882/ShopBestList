package com.example.myapplication.domain

class EditeShopItemUseCase(private val shopItemRepository: ShopListRepository) {
    fun editeShopItemUseCase(shopItem: ShopItem){
        shopItemRepository.editeShopItem(shopItem)
    }
}