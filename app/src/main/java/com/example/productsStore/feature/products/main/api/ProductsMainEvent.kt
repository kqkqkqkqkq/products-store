package com.example.productsStore.feature.products.main.api

sealed interface ProductsMainEvent {
    object LoadFirstPage : ProductsMainEvent
    object Refresh: ProductsMainEvent
    object LoadNextPage: ProductsMainEvent
}
