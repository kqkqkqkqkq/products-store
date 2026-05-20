package com.example.productsStore.feature.products.main.api

sealed class ProductsMainState {
    object Initial : ProductsMainState()
    object Loading : ProductsMainState()
    data class Error(val message: String?) : ProductsMainState()
    data class Content(val content: ProductsMainContent) : ProductsMainState()
}

fun ProductsMainState.getContent() = when (this) {
    is ProductsMainState.Content -> this.content
    else -> null
}
