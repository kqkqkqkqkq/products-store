package com.example.productsStore.core.database.cart.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

internal const val CART_TABLE_NAME = "cart"

@Entity(tableName = CART_TABLE_NAME)
data class CartDbo(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long?,
    @ColumnInfo(name = "title")
    val title: String?,
)
