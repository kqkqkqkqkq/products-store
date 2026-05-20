package com.example.productsStore.feature.products.main.api.model

data class ProductsPageUio(
    val products: List<ProductShortUio>,
    val total: Int,
    val skip: Int,
    val limit: Int,
)
