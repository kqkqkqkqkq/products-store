package com.example.productsStore.core.database.products.cache

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.productsStore.core.database.products.cache.entity.PRODUCT_CACHE_TABLE_NAME
import com.example.productsStore.core.database.products.cache.entity.ProductDetailsCacheDbo

@Dao
interface ProductCacheDao {

    @Query("SELECT * FROM $PRODUCT_CACHE_TABLE_NAME")
    fun getProducts(): List<ProductDetailsCacheDbo>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertProduct(product: ProductDetailsCacheDbo): Long

    @Delete
    fun deleteProduct(product: ProductDetailsCacheDbo)

}
