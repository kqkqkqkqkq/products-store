package com.example.productsStore.core.api.products.schema

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductShortDto(
    @SerialName("id") val id: Long? = null,
    @SerialName("title") val title: String? = null,
    @SerialName("price") val price: Double? = null,
    @SerialName("brand") val brand: String? = null,
    @SerialName("images") val images: List<String>? = null,
    @SerialName("thumbnail") val thumbnail: String? = null,
)
