package com.example.productsStore.core.database.cart.entity

import androidx.room.Embedded
import androidx.room.Relation

data class CartWithProductsDbo(
    @Embedded val cart: CartDbo,
    @Relation(
        parentColumn = "id",
        entityColumn = "cart_id",
    )
    val products: List<CartProductDbo>,
)
