package com.example.productsStore.core.api.products.schema

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductDetailsDto(
    @SerialName("id") val id: Long? = null,
    @SerialName("title") val title: String? = null,
    @SerialName("description") val description: String? = null,
    @SerialName("rating") val rating: Double? = null,
    @SerialName("price") val price: Double? = null,
    @SerialName("weight") val weight: Double? = null,
    @SerialName("availabilityStatus") val availabilityStatus: String? = null,
    @SerialName("warrantyInformation") val warrantyInformation: String? = null,
    @SerialName("images") val images: List<String>? = null,
)
