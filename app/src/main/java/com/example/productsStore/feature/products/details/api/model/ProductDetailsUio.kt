package com.example.productsStore.feature.products.details.api.model

data class ProductDetailsUio(
    val id: Long,
    val title: String,
    val description: String,
    val rating: Double,
    val price: Double,
    val weight: Double,
    val availabilityStatus: String,
    val warrantyInformation: String,
    val images: List<String>,
)