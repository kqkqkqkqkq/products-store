package com.example.productsStore.core.database.cart.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

internal const val CART_PRODUCT_TABLE_NAME = "cart_products"

@Entity(tableName = CART_PRODUCT_TABLE_NAME)
data class CartProductDbo(
    @PrimaryKey @ColumnInfo(name = "id") val id: Long?,
    @ColumnInfo(name = "title") val title: String?,
    @ColumnInfo(name = "description") val description: String?,
    @ColumnInfo(name = "rating") val rating: Double?,
    @ColumnInfo(name = "price") val price: Double?,
    @ColumnInfo(name = "weight") val weight: Double?,
    @ColumnInfo(name = "availabilityStatus") val availabilityStatus: String?,
    @ColumnInfo(name = "warrantyInformation") val warrantyInformation: String?,
    @ColumnInfo(name = "cart_id") val cartId: Long,
    @ColumnInfo(name = "quantity") val quantity: Int,
)
