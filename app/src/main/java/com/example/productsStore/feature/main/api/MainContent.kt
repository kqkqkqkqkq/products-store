package com.example.productsStore.feature.main.api

import com.example.productsStore.feature.main.api.model.ProductShortUio

data class MainContent(
    val skip: Int,
    val limit: Int,
    val total: Int,
    val products: List<ProductShortUio>,
    val error: String?,
    val isRefreshing: Boolean,
)
