package com.example.productsStore.domain.products.model

data class ProductDetails(
    val id: Long?,
    val title: String?,
    val description: String?,
    val rating: Double?,
    val price: Double?,
    val weight: Double?,
    val availabilityStatus: String?,
    val warrantyInformation: String?,
    val images: List<String>?,
)
