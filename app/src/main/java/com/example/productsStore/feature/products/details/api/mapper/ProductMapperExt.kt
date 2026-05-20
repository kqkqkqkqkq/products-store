package com.example.productsStore.feature.products.details.api.mapper

import com.example.productsStore.domain.products.model.ProductDetails
import com.example.productsStore.feature.products.details.api.model.ProductDetailsUio

internal fun ProductDetails.toProductDetailsUio() = ProductDetailsUio(
    id = requireNotNull(id),
    title = title.orEmpty(),
    description = description.orEmpty(),
    rating = rating ?: 0.0,
    price = price ?: 0.0,
    weight = weight ?: 0.0,
    availabilityStatus = availabilityStatus.orEmpty(),
    warrantyInformation = warrantyInformation.orEmpty(),
    images = images.orEmpty(),
)
