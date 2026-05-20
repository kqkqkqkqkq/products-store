package com.example.productsStore.feature.cart.main.api

sealed class CartMainState {
    object Initial : CartMainState()
    object Loading : CartMainState()
    data class Error(val message: String?) : CartMainState()
    data class Content(val content: CartMainContent) : CartMainState()
}

fun CartMainState.getContent() = when(this) {
    is CartMainState.Content -> this.content
    else -> null
}
