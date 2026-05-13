package com.example.productsStore.domain.model

data class ProductShort(
    val id: Long?,
    val title: String?,
    val price: Double?,
    val brand: String?,
    val images: List<String>?,
    val thumbnail: String?,
)
