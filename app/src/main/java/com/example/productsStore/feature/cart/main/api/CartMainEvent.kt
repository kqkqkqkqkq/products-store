package com.example.productsStore.feature.cart.main.api

import com.example.productsStore.feature.cart.main.api.model.CartUio

sealed interface CartMainEvent {
    object GetCarts: CartMainEvent
    data class CreateCart(val cart: CartUio): CartMainEvent
    data class UpdateCartToCreate(val cart: CartUio?): CartMainEvent
    data class DeleteCart(val cart: CartUio): CartMainEvent
}
