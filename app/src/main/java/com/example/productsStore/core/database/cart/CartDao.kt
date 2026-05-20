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
    fun getCartWithProducts(): List<CartWithProductsDbo>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertProductToCart(product: CartProductDbo): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertCart(cart: CartDbo): Long

    @Delete
    fun deleteProductFromCart(product: CartProductDbo)
}
