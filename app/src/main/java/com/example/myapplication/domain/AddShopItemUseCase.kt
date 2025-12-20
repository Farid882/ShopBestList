package com.example.myapplication.domain

class AddShopItemUseCase(private val shopItemRepository: ShopListRepository) {
    fun addShopItem(shopItem: ShopItem) {
        shopItemRepository.addShopItem(shopItem)
    }
}