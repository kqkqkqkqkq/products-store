package com.example.productsStore.feature.products.main.api

import com.example.productsStore.feature.products.main.api.model.ProductShortUio

data class ProductsMainContent(
    val skip: Int,
    val limit: Int,
    val total: Int,
    val products: List<ProductShortUio>,
    val error: String?,
    val isRefreshing: Boolean,
)
