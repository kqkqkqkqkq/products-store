package com.example.productsStore.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.productsStore.core.database.cart.CartDao
import com.example.productsStore.core.database.cart.entity.CartDbo
import com.example.productsStore.core.database.products.cache.ProductCacheDao
import com.example.productsStore.core.database.products.cache.entity.ProductDetailsCacheDbo
import com.example.productsStore.core.database.cart.entity.CartProductDbo
import com.example.productsStore.core.database.products.cache.converter.DateTimeConverter

const val DATABASE_NAME = "product_store"

@Database(
    entities = [
        ProductDetailsCacheDbo::class,
        CartProductDbo::class,
        CartDbo::class,
    ],
    version = 1,
    exportSchema = true,
)
@TypeConverters(
    DateTimeConverter::class,
)
abstract class ProductStoreRoomDatabase : RoomDatabase() {
    abstract fun productCacheDao(): ProductCacheDao
    abstract fun cartDao(): CartDao
}
