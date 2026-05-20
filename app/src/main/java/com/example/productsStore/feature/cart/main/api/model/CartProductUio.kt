package com.example.productsStore.feature.cart.main.api.model

data class CartProductUio(
    val id: Long?,
    val title: String?,
    val description: String?,
    val rating: Double?,
    val price: Double?,
    val weight: Double?,
    val availabilityStatus: String?,
    val warrantyInformation: String?,
    val quantity: Int,
)
