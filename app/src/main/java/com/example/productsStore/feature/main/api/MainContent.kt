package com.example.productsStore.feature.main.api

import com.example.productsStore.feature.main.api.model.ProductShortUio

data class MainContent(
    val currentSkip: Int,
    val currentLimit: Int,
    val currentTotal: Int,
    val products: List<ProductShortUio>,
)
