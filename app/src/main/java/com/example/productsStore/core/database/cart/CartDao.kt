package com.example.productsStore.core.database.cart

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.productsStore.core.database.cart.entity.CART_TABLE_NAME
import com.example.productsStore.core.database.cart.entity.CartDbo
import com.example.productsStore.core.database.cart.entity.CartProductDbo
import com.example.productsStore.core.database.cart.entity.CartWithProductsDbo

@Dao
interface CartDao {

    @Transaction
    @Query("SELECT * FROM $CART_TABLE_NAME")
    suspend fun getCartWithProducts(): List<CartWithProductsDbo>

    @Transaction
    @Query("SELECT * FROM $CART_TABLE_NAME WHERE id = :id")
    suspend fun getCartWithProductsById(id: Long): CartWithProductsDbo?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProductToCart(products: List<CartProductDbo>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCart(cart: CartDbo): Long

    @Delete
    suspend fun deleteProductFromCart(product: CartProductDbo)

    @Delete
    suspend fun deleteCart(cart: CartDbo)
}
