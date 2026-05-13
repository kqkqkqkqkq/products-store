package com.example.productsStore.domain.model

import kotlinx.serialization.SerialName

data class ProductShort(
    val id: Long?,
    val title: String?,
    val price: Double?,
    val brand: String?,
    val images: List<String>?,
)
