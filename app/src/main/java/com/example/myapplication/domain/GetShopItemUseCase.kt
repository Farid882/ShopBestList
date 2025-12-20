package com.example.myapplication.domain

class GetShopItemUseCase(private val shopItemRepository: ShopListRepository) {
    fun getShopItem(shopItemID: Int): ShopItem {
        return shopItemRepository.getShopItem(shopItemID)
    }
}