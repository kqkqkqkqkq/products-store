package com.example.productsStore.domain.cart.model

data class Cart(
    val id: Long?,
    val title: String?,
    val products: List<CartProduct>,
)
