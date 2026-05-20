package com.example.productsStore.domain.products.model

data class ProductsPage(
    val products: List<ProductShort>,
    val total: Int,
    val skip: Int,
    val limit: Int,
)
