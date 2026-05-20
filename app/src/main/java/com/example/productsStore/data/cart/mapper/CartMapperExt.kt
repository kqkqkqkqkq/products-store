package com.example.productsStore.data.cart.mapper

import com.example.productsStore.core.database.cart.entity.CartDbo
import com.example.productsStore.core.database.cart.entity.CartProductDbo
import com.example.productsStore.core.database.cart.entity.CartWithProductsDbo
import com.example.productsStore.domain.cart.model.Cart
import com.example.productsStore.domain.cart.model.CartProduct

internal fun CartProductDbo.toCartProduct() = CartProduct(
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

internal fun CartWithProductsDbo.toCart() = Cart(
    id = cart.id,
    title = cart.title,
    products = products.map { it.toCartProduct() },
)

internal fun Cart.toCartDbo() = CartDbo(
    id = id,
    title = title,
)

internal fun CartProduct.toCartProductDbo(cartId: Long?) = CartProductDbo(
    id = id,
    title = title,
    description = description,
    rating = rating,
    price = price,
    weight = weight,
    availabilityStatus = availabilityStatus,
    warrantyInformation = warrantyInformation,
    quantity = quantity,
    cartId = cartId!!,
)
