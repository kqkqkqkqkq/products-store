package com.example.productsStore.feature.cart.main.api.mapper

import com.example.productsStore.domain.cart.model.Cart
import com.example.productsStore.domain.cart.model.CartProduct
import com.example.productsStore.feature.cart.main.api.model.CartProductUio
import com.example.productsStore.feature.cart.main.api.model.CartUio

internal fun Cart.toCartUio() = CartUio(
    id = id,
    title = title,
    products = products.map { it.toCartProductUio() }
)

internal fun CartProduct.toCartProductUio() = CartProductUio(
    id = id,
    title = title,
    description = description,
    rating = rating,
    price = price,
    weight = weight,
    availabilityStatus = availabilityStatus,
    warrantyInformation = warrantyInformation,
    quantity = quantity,
)

internal fun CartUio.toCart() = Cart(
    id = id,
    title = title,
    products = products.map { it.toCartProduct() }
)

internal fun CartProductUio.toCartProduct() = CartProduct(
    id = id,
    title = title,
    description = description,
    rating = rating,
    price = price,
    weight = weight,
    availabilityStatus = availabilityStatus,
    warrantyInformation = warrantyInformation,
    quantity = quantity,
)
