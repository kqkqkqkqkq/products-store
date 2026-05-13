package com.example.productsStore.feature.main.api.model

data class ProductUio(
    val id: Long? = null,
    val title: String? = null,
    val price: Double? = null,
    val brand: String? = null,
    val images: List<String>? = null,
)
