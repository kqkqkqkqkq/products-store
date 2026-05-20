package com.example.productsStore.domain.cart

import com.example.productsStore.domain.cart.model.Cart

interface CartRepository {
    suspend fun getCarts(): List<Cart>
    suspend fun getCartById(id: Long): Cart?
    suspend fun createCart(cart: Cart): Cart
    suspend fun deleteCart(cart: Cart)
}
