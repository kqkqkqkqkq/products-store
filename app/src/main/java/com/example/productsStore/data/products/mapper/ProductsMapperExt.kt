package com.example.productsStore.data.products.mapper

import com.example.productsStore.core.api.products.schema.ProductDetailsDto
import com.example.productsStore.core.api.products.schema.ProductShortDto
import com.example.productsStore.core.api.products.schema.ProductsPageDto
import com.example.productsStore.core.database.products.cache.entity.ProductDetailsCacheDbo
import com.example.productsStore.domain.products.model.ProductDetails
import com.example.productsStore.domain.products.model.ProductShort
import com.example.productsStore.domain.products.model.ProductsPage
import org.apache.commons.math3.stat.descriptive.summary.Product

internal fun ProductDetailsDto.toProductDetails() = ProductDetails(
    id = id,
    title = title,
    description = description,
    rating = rating,
    price = price,
    weight = weight,
    availabilityStatus = availabilityStatus,
    warrantyInformation = warrantyInformation,
    images = images,
)

internal fun ProductShortDto.toProductShort() = ProductShort(
    id = id,
    title = title,
    price = price,
    brand = brand,
    images = images,
    thumbnail = thumbnail,
)

internal fun ProductsPageDto.toProductsPage() = ProductsPage(
    products = products.map { it.toProductShort() },
    total = total,
    skip = skip,
    limit = limit,
)

internal fun List<ProductDetailsCacheDbo>.toPage(skip: Int, limit: Int, total: Int) = ProductsPage(
    products = this.map { it.toProduct() },
    total = total,
    skip = skip,
    limit = limit,
)

internal fun ProductDetailsCacheDbo.toProduct() = ProductShort(
    id = id,
    title = title,
    price = price,
    brand = brand,
    images = null,
    thumbnail = thumbnail,
)
