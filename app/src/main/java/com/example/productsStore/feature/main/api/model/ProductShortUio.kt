package com.example.productsStore.feature.main.api.model

data class ProductShortUio(
    val id: Long,
    val title: String,
    val price: Double,
    val brand: String,
    val images: List<String>,
    val thumbnail: String,
)
