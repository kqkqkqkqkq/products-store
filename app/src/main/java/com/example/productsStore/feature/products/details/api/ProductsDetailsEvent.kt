package com.example.productsStore.feature.products.details.api

sealed interface ProductsDetailsEvent {
    data class LoadProductById(val id: Long) : ProductsDetailsEvent
}
