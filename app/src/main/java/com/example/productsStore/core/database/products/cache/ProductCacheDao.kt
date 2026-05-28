package com.example.productsStore.core.database.products.cache

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.productsStore.core.database.products.cache.entity.PRODUCT_CACHE_TABLE_NAME
import com.example.productsStore.core.database.products.cache.entity.ProductDetailsCacheDbo
import kotlinx.datetime.LocalDateTime

@Dao
interface ProductCacheDao {

    @Query("SELECT * FROM $PRODUCT_CACHE_TABLE_NAME")
    suspend fun getProducts(): List<ProductDetailsCacheDbo>

    @Query("SELECT * FROM $PRODUCT_CACHE_TABLE_NAME LIMIT :limit OFFSET :skip")
    suspend fun getProductsPage(skip: Int = 0, limit: Int = 30): List<ProductDetailsCacheDbo>

    @Query("SELECT COUNT(*) FROM $PRODUCT_CACHE_TABLE_NAME")
    suspend fun getTotal(): Int

    @Query("SELECT MIN(inserted_at) FROM $PRODUCT_CACHE_TABLE_NAME")
    suspend fun getCacheLifeTime(): LocalDateTime

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: ProductDetailsCacheDbo): Long

    @Delete
    suspend fun deleteProduct(product: ProductDetailsCacheDbo)

    @Query("DELETE FROM $PRODUCT_CACHE_TABLE_NAME")
    suspend fun clearCache()
}
