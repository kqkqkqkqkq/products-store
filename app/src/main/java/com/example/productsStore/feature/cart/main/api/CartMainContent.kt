package com.example.productsStore.feature.cart.main.api

import com.example.productsStore.feature.cart.main.api.model.CartUio

data class CartMainContent(
    val carts: List<CartUio>,
    val cartToCreate: CartUio? = null,
)
