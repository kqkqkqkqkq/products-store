package com.example.productsStore.domain.cart.model

data class CartProduct(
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
