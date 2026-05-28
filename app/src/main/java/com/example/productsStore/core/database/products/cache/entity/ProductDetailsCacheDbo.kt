package com.example.productsStore.core.database.products.cache.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.datetime.LocalDateTime

internal const val PRODUCT_CACHE_TABLE_NAME = "products_cache"

@Entity(tableName = PRODUCT_CACHE_TABLE_NAME)
data class ProductDetailsCacheDbo(
    @PrimaryKey @ColumnInfo(name = "id") val id: Long?,
    @ColumnInfo(name = "title") val title: String?,
    @ColumnInfo(name = "description") val description: String?,
    @ColumnInfo(name = "rating") val rating: Double?,
    @ColumnInfo(name = "price") val price: Double?,
    @ColumnInfo(name = "weight") val weight: Double?,
    @ColumnInfo(name = "availabilityStatus") val availabilityStatus: String?,
    @ColumnInfo(name = "warrantyInformation") val warrantyInformation: String?,
    @ColumnInfo(name = "brand") val brand: String?,
    @ColumnInfo(name = "thumbnail") val thumbnail: String?,
    @ColumnInfo(name = "inserted_at") val insertedAt: LocalDateTime,
)
