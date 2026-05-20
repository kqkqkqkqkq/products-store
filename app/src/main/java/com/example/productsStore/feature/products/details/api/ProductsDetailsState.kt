package com.example.productsStore.feature.products.details.api

sealed class ProductsDetailsState {
    object Initial : ProductsDetailsState()
    object Loading : ProductsDetailsState()
    data class Error(val message: String?) : ProductsDetailsState()
    data class Content(val content: ProductsDetailsContent) : ProductsDetailsState()
}
