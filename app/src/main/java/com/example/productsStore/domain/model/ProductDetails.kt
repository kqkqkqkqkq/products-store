package com.example.productsStore.domain.model

import kotlinx.serialization.SerialName

data class ProductDetails(
    val id: Long?,
    val description: String?,
    val rating: Double?,
    val price: Double?,
    val weight: Double?,
    val availabilityStatus: String?,
    val warrantyInformation: String?,
    val images: List<String>?,
)
