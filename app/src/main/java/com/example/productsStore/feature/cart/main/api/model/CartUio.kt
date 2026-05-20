package com.example.productsStore.feature.cart.main.api.model

data class CartUio(
    val id: Long? = null,
    val title: String? = null,
    val products: List<CartProductUio> = emptyList(),
)
