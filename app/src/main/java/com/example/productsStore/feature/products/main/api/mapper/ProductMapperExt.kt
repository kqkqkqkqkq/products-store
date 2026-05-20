package com.example.productsStore.feature.products.main.api.mapper

import com.example.productsStore.domain.products.model.ProductDetails
import com.example.productsStore.domain.products.model.ProductShort
import com.example.productsStore.domain.products.model.ProductsPage
import com.example.productsStore.feature.products.details.api.model.ProductDetailsUio
import com.example.productsStore.feature.products.main.api.model.ProductShortUio
import com.example.productsStore.feature.products.main.api.model.ProductsPageUio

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

internal fun ProductShort.toProductShortUio() = ProductShortUio(
    id = requireNotNull(id),
    title = title.orEmpty(),
    price = price ?: 0.0,
    brand = brand.orEmpty(),
    images = images.orEmpty(),
    thumbnail = thumbnail.orEmpty(),
)

internal fun ProductsPage.toProductsPageUio() = ProductsPageUio(
    products = products.map { it.toProductShortUio() },
    total = total,
    skip = skip,
    limit = limit,
)